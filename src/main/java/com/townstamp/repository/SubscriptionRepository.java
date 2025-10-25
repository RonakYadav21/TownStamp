package com.townstamp.repository;

import com.townstamp.entity.Subscription;
import com.townstamp.entity.Signup;
import com.townstamp.entity.SubscriptionPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

    Optional<Subscription> findByUser(Signup user);
    boolean existsByUser(Signup user);

    SubscriptionPlan findActivePlanByUserId(Long userId);
}
