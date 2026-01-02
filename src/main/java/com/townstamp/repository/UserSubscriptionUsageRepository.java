package com.townstamp.repository;

import com.townstamp.entity.Signup;
import com.townstamp.entity.UserSubscription;
import com.townstamp.entity.UserSubscriptionUsage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
@Repository
public interface UserSubscriptionUsageRepository extends JpaRepository<UserSubscriptionUsage,Long> {
    // Find usage for specific user & date
    Optional<UserSubscriptionUsage> findByUserIdAndDate(Long userId, LocalDate date);

    // Delete records older than cutoff (used by cleanup job)
    @Modifying
    @Query("DELETE FROM UserSubscriptionUsage u WHERE u.date < :cutoffDate")
    void deleteByDateBefore(LocalDate cutoffDate);

    Optional<UserSubscriptionUsage> findFirstByUserIdAndPlanIdOrderByDateDesc(Long userId, Long planId);
//    Optional<UserSubscriptionUsage> findByUserAndDate(Long userId, LocalDate date);

    Optional<UserSubscriptionUsage> findByUserAndDate(Signup user, LocalDate date);
    UserSubscriptionUsage findByUserId(Long userId);

}
