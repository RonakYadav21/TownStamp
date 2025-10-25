package com.townstamp.service;

import com.townstamp.entity.UserSubscription;
import com.townstamp.entity.Signup;
import com.townstamp.entity.SubscriptionPlan;
import com.townstamp.repository.UserRepository;
import com.townstamp.repository.SubscriptionPlanRepository;
import com.townstamp.repository.UserSubscriptionRepository;
import com.townstamp.repository.signupRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class UserSubscriptionService {

    private final UserSubscriptionRepository userSubscriptionRepository;
    private final signupRepository signupRepository;
    private final SubscriptionPlanRepository subscriptionPlanRepository;

    public UserSubscriptionService(UserSubscriptionRepository userSubscriptionRepository,
                                   signupRepository signupRepository,
                                   SubscriptionPlanRepository subscriptionPlanRepository) {
        this.userSubscriptionRepository = userSubscriptionRepository;
        this.signupRepository = signupRepository;
        this.subscriptionPlanRepository = subscriptionPlanRepository;
    }

    public List<UserSubscription> getAllUserSubscriptions() {
        return userSubscriptionRepository.findAll();
    }

    public Optional<UserSubscription> getUserSubscriptionById(Long id) {
        return userSubscriptionRepository.findById(id);
    }

    public UserSubscription createUserSubscription(Long userId, Long planId, Boolean autoRenew) {
        Signup user = signupRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        SubscriptionPlan plan = subscriptionPlanRepository.findById(planId)
                .orElseThrow(() -> new RuntimeException("Plan not found with id: " + planId));

        LocalDateTime startDate = LocalDateTime.now();
        LocalDateTime endDate = startDate.plusDays(plan.getDurationInDays());

        UserSubscription userSubscription = new UserSubscription();
        userSubscription.setUser(user);
        userSubscription.setPlan(plan);
        userSubscription.setStartDate(startDate);
        userSubscription.setEndDate(endDate);
        userSubscription.setAutoRenew(autoRenew != null && autoRenew);
        userSubscription.setIsActive(true);

        return userSubscriptionRepository.save(userSubscription);
    }

    public UserSubscription updateUserSubscription(Long id, UserSubscription updated) {
        return userSubscriptionRepository.findById(id)
                .map(existing -> {
                    if (updated.getAutoRenew() != null)
                        existing.setAutoRenew(updated.getAutoRenew());
                    if (updated.getIsActive() != null)
                        existing.setIsActive(updated.getIsActive());
                    if (updated.getEndDate() != null)
                        existing.setEndDate(updated.getEndDate());
                    return userSubscriptionRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("User subscription not found with id: " + id));
    }

    public void deleteUserSubscription(Long id) {
        if (!userSubscriptionRepository.existsById(id)) {
            throw new RuntimeException("User subscription not found with id: " + id);
        }
        userSubscriptionRepository.deleteById(id);
    }
}

