package com.townstamp.service;


import com.townstamp.entity.*;
import com.townstamp.enums.*;
import com.townstamp.repository.WalletRepository;
import com.townstamp.repository.WalletTransactionRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class WalletService {

    private final WalletRepository walletRepo;
    private final WalletTransactionRepository transactionRepo;

    public WalletService(WalletRepository walletRepo, WalletTransactionRepository transactionRepo) {
        this.walletRepo = walletRepo;
        this.transactionRepo = transactionRepo;
    }

    public Wallet getOrCreateWallet(Signup user) {
        Wallet wallet = walletRepo.findByUserId(user.getId());
        if (wallet == null) {
            wallet = new Wallet();
            wallet.setUser(user);
            walletRepo.save(wallet);
        }
        return wallet;
    }

    public void creditWallet(Wallet wallet, BigDecimal amount, String refId, String narration) {
        wallet.setCurrentBalance(wallet.getCurrentBalance().add(amount));
        walletRepo.save(wallet);

        WalletTransaction txn = new WalletTransaction();
        txn.setWallet(wallet);
        txn.setTransactionType(TransactionType.CREDIT);
        txn.setAmount(amount);
        txn.setTransactionStatus(TransactionStatus.SUCCESS);
        txn.setTransactionMode(TransactionMode.RAZORPAY);
        txn.setReferenceId(refId);
        txn.setNarration(narration);
        transactionRepo.save(txn);
    }


}

