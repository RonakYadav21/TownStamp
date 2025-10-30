package com.townstamp.repository;

import com.townstamp.entity.PaymentOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentOrderRepository extends JpaRepository<PaymentOrder, Long> {
    PaymentOrder findByOrderId(String orderId);
    Optional<PaymentOrder> findOptionalByOrderId(String orderId);
}
