package com.townstamp.delegate;

import com.townstamp.APIs.Wallet.WalletApiDelegate;
import com.townstamp.entity.PaymentOrder;
import com.townstamp.entity.Signup;
import com.townstamp.entity.Wallet;
import com.townstamp.entityDTO.CreateOrderRequest;
import com.townstamp.entityDTO.CreateWalletOrder200Response;
import com.townstamp.entityDTO.VerifyPaymentRequest;
import com.townstamp.entityDTO.VerifyWalletPayment200Response;
import com.townstamp.repository.signupRepository;
import com.townstamp.service.RazorpayService;
import com.townstamp.service.WalletService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
@Service
public class WalletApiDelegateImpl implements WalletApiDelegate {
    private final RazorpayService razorpayService;
    private final WalletService walletService;
    private final signupRepository signupRepository;

    public WalletApiDelegateImpl(RazorpayService razorpayService, WalletService walletService, signupRepository signupRepository) {
        this.razorpayService = razorpayService;
        this.walletService = walletService;
        this.signupRepository = signupRepository;
    }
    @Override
    public ResponseEntity<CreateWalletOrder200Response> createWalletOrder(CreateOrderRequest createOrderRequest) {
        Signup user = signupRepository.findById(createOrderRequest.getUserId()).orElseThrow();
//        PaymentOrder order = razorpayService.createPaymentOrder(user, BigDecimal.valueOf(createOrderRequest.getAmount()));
        PaymentOrder order = razorpayService.createPaymentOrder(
                user,
                BigDecimal.valueOf(createOrderRequest.getAmount())  // ✅ FIXED
        );
        CreateWalletOrder200Response response = new CreateWalletOrder200Response();
        response.setOrderId(order.getOrderId());
        response.setAmount(createOrderRequest.getAmount());
        response.setCurrency("INR");

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<VerifyWalletPayment200Response> verifyWalletPayment(VerifyPaymentRequest verifyPaymentRequest) {
        String orderId = verifyPaymentRequest.getOrderId();
        String paymentId = verifyPaymentRequest.getPaymentId();

        // mark Razorpay order as paid
        razorpayService.markOrderPaid(orderId);

        // credit wallet
        PaymentOrder order = razorpayService.getOrderByOrderId(orderId);
        Wallet wallet = walletService.getOrCreateWallet(order.getUser());
        walletService.creditWallet(wallet, order.getAmount(), paymentId, "Wallet Top-up");

        VerifyWalletPayment200Response response = new VerifyWalletPayment200Response();
        response.setMessage("Wallet credited successfully");

        return ResponseEntity.ok(response);
    }
}
