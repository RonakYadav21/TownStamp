package com.townstamp.repository;

import com.townstamp.entity.UserSubscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserSubscriptionRepository extends JpaRepository<UserSubscription, Long> {
    Optional<UserSubscription> findFirstByUserIdAndIsActiveTrueOrderByEndDateDesc(Long userId);

    UserSubscription findActiveByUserId(Long userId);

    List<UserSubscription> findActiveSubscriptionsByUserId(Long userId);

	List<UserSubscription> findByUserIdAndIsActiveTrue(Long userId);}

