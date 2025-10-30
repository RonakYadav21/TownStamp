package com.townstamp.service;

import com.townstamp.entity.*;
import com.townstamp.enums.*;
import com.townstamp.repository.*;
import com.townstamp.util.RazorpayUtil; // adjust package if different
import com.townstamp.exception.custom.CustomException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class PaymentWebhookService {

    private final PaymentOrderRepository paymentOrderRepo;
    private final WalletRepository walletRepo;
    private final WalletTransactionRepository txnRepo;
    private final RazorpayUtil razorpayUtil;

    public PaymentWebhookService(PaymentOrderRepository paymentOrderRepo,
                                 WalletRepository walletRepo,
                                 WalletTransactionRepository txnRepo,
                                 RazorpayUtil razorpayUtil) {
        this.paymentOrderRepo = paymentOrderRepo;
        this.walletRepo = walletRepo;
        this.txnRepo = txnRepo;
        this.razorpayUtil = razorpayUtil;
    }

    /**
     * Called when a payment is successful in the client (or via webhook).
     * This method is idempotent: multiple calls with same orderId/paymentId will not double-credit.
     *
     * @param razorOrderId  razorpay order id (order.orderId)
     * @param razorPaymentId razorpay payment id (payment.id)
     * @param signature     razorpay signature (for verification)
     */
    @Transactional
    public void processSuccessfulPayment(String razorOrderId, String razorPaymentId, String signature) {
        // 1. verify signature
        boolean ok = razorpayUtil.verifySignature(razorOrderId, razorPaymentId, signature);
        if (!ok) throw new CustomException("Invalid payment signature");

        // 2. load payment order
        PaymentOrder order = paymentOrderRepo.findOptionalByOrderId(razorOrderId)
                .orElseThrow(() -> new CustomException("Payment order not found: " + razorOrderId));

        // 3. idempotency: if already PAID, ignore
        if (order.getStatus() == PaymentStatus.PAID) {
            // already processed
            return;
        }

        // 4. mark order paid
        order.setStatus(PaymentStatus.PAID);
        order.setUpdatedAt(LocalDateTime.now());
        paymentOrderRepo.save(order);

        // 5. find or create wallet
        Signup user = order.getUser();
        Wallet wallet = walletRepo.findOptionalByUserId(user.getId()).orElseGet(() -> {
            Wallet w = new Wallet();
            w.setUser(user);
            w.setCurrentBalance(BigDecimal.ZERO);
            w.setCurrency("INR");
            w.setCreatedAt(LocalDateTime.now());
            w.setUpdatedAt(LocalDateTime.now());
            return walletRepo.save(w);
        });

        // 6. idempotency safety for transaction (optional but recommended)
        if (txnRepo.existsByReferenceId(razorPaymentId)) {
            // transaction already recorded for this payment - double-protection
            return;
        }

        // 7. create & save transaction
        WalletTransaction txn = new WalletTransaction();
        txn.setWallet(wallet);
        txn.setTransactionType(TransactionType.CREDIT);
        txn.setAmount(order.getAmount());
        txn.setTransactionMode(TransactionMode.RAZORPAY);
        txn.setTransactionStatus(TransactionStatus.SUCCESS);
        txn.setReferenceId(razorPaymentId);
        txn.setNarration("Wallet top-up via Razorpay - order " + razorOrderId);
        txn.setCreatedAt(LocalDateTime.now());
        txnRepo.save(txn);

        // 8. update wallet balance and save
        BigDecimal newBalance = (wallet.getCurrentBalance() == null ? BigDecimal.ZERO : wallet.getCurrentBalance())
                .add(order.getAmount());
        wallet.setCurrentBalance(newBalance);
        wallet.setUpdatedAt(LocalDateTime.now());
        walletRepo.save(wallet);

        // done - transaction logged and wallet credited
    }
}
