package com.townstamp.repository;

import com.townstamp.entity.SubscriptionPlan;
import com.townstamp.entity.UserSubscription;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubscriptionPlanRepository extends JpaRepository<SubscriptionPlan, Long> {
    boolean existsByPlanName(String planName);

}

