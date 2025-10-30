package com.townstamp.repository;

import com.townstamp.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
    Wallet findByUserId(Long userId);
    Optional<Wallet> findOptionalByUserId(Long userId);
}
