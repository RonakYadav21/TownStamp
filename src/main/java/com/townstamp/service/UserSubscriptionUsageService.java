package com.townstamp.service;

import com.townstamp.entity.SubscriptionPlan;
import com.townstamp.entity.UserSubscriptionUsage;
import com.townstamp.repository.SubscriptionPlanRepository;
import com.townstamp.repository.SubscriptionRepository;
import com.townstamp.repository.UserSubscriptionUsageRepository;
import com.townstamp.repository.signupRepository;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;

public class UserSubscriptionUsageService {

    @Autowired
    private UserSubscriptionUsageRepository usageRepository;

    @Autowired
    private SubscriptionPlanRepository subscriptionPlanRepository;

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    @Autowired
    private signupRepository userRepository;

    public boolean canSwipe(Long userId, boolean isRightSwipe) throws BadRequestException {
        LocalDate today = LocalDate.now();

        // Get user’s active subscription plan
        SubscriptionPlan plan = subscriptionRepository.findActivePlanByUserId(userId);

        // Find or create today’s usage record
        UserSubscriptionUsage usage = usageRepository.findByUserIdAndDate(userId, today)
                .orElseGet(() -> {
                    UserSubscriptionUsage newUsage = new UserSubscriptionUsage();
                    newUsage.setUser(userRepository.findById(userId).get());
                    newUsage.setPlan(plan);
                    newUsage.setDate(today);
                    return usageRepository.save(newUsage);
                });

        // Check daily limits
        if (isRightSwipe && usage.getUsedRightSwipes() >= plan.getMaxRightSwipes()) {
            throw new BadRequestException("Daily right swipe limit reached");
        }

        if (!isRightSwipe && usage.getUsedLeftSwipes() >= plan.getMaxLeftSwipes()) {
            throw new BadRequestException("Daily left swipe limit reached");
        }

        // Increment usage
        if (isRightSwipe)
            usage.setUsedRightSwipes(usage.getUsedRightSwipes() + 1);
        else
            usage.setUsedLeftSwipes(usage.getUsedLeftSwipes() + 1);

        usageRepository.save(usage);
        return true;
    }

}
