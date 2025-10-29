package com.townstamp.entity;

import com.townstamp.enums.TransactionMode;
import com.townstamp.enums.TransactionStatus;
import com.townstamp.enums.TransactionType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "wallet_transaction")
@Getter
@Setter
@NoArgsConstructor
public class WalletTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wallet_id", nullable = false)
    private Wallet wallet;

    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_type", nullable = false, length = 10)
    private TransactionType transactionType; // CREDIT or DEBIT

    @Column(name = "amount", precision = 10, scale = 2, nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_mode", length = 30)
    private TransactionMode transactionMode;

    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_status", length = 10)
    private TransactionStatus transactionStatus = TransactionStatus.PENDING;

    @Column(name = "reference_id")
    private String referenceId; // Razorpay paymentId/orderId etc.

    @Column(name = "narration", length = 500)
    private String narration;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
