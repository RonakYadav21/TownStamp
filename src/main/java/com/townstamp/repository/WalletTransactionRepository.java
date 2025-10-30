package com.townstamp.repository;

import com.townstamp.entity.WalletTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WalletTransactionRepository extends JpaRepository<WalletTransaction, Long> {
    boolean existsByReferenceId(String referenceId);
}

