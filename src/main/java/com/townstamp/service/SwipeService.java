package com.townstamp.service;

import com.townstamp.entity.Signup;
import com.townstamp.entity.SubscriptionPlan;
import com.townstamp.entity.UserSubscription;
import com.townstamp.entity.UserSubscriptionUsage;
import com.townstamp.exception.custom.CustomException;
import com.townstamp.repository.UserSubscriptionRepository;
import com.townstamp.repository.UserSubscriptionUsageRepository;
import com.townstamp.repository.signupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
@Service
public class SwipeService {

    @Autowired
    UserSubscriptionRepository userSubscriptionRepository;

    @Autowired
    UserSubscriptionUsageRepository usageRepository;

    @Autowired
    signupRepository signupRepository;

    public void handleSwipe(Long userId, String direction) {
        UserSubscription activeSub = userSubscriptionRepository.findActiveByUserId(userId);
        if (activeSub == null) throw new CustomException("No active subscription found");

        SubscriptionPlan plan = activeSub.getPlan();
//        UserSubscriptionUsage usage = usageRepository.findByUserAndDate(userId, LocalDate.now())
//                .orElseGet(() -> createNewUsage(userId, plan));

        Signup user = signupRepository.findById(userId)
                .orElseThrow(() -> new CustomException("User not found"));

        UserSubscriptionUsage usage = usageRepository.findByUserAndDate(user, LocalDate.now())
                .orElseGet(() -> createNewUsage(user, plan));

        if (direction.equalsIgnoreCase("RIGHT")) {
            if (usage.getUsedRightSwipes() >= plan.getMaxRightSwipes())
                throw new CustomException("Daily right swipe limit reached");
            usage.setUsedRightSwipes(usage.getUsedRightSwipes() + 1);
        }
        else if (direction.equalsIgnoreCase("LEFT")) {
            if (!plan.getCanLeftSwipe())
                throw new CustomException("Left swipe not allowed in your plan");
            if (usage.getUsedLeftSwipes() >= plan.getMaxLeftSwipes())
                throw new CustomException("Daily left swipe limit reached");
            usage.setUsedLeftSwipes(usage.getUsedLeftSwipes() + 1);
        }
        else {
            throw new CustomException("Invalid swipe direction");
        }

        usageRepository.save(usage);
    }

    private UserSubscriptionUsage createNewUsage(Signup user, SubscriptionPlan plan) {
        UserSubscriptionUsage usage = new UserSubscriptionUsage();
        usage.setUser(user);
        usage.setPlan(plan);
        usage.setDate(LocalDate.now());
        usage.setUsedLeftSwipes(0);
        usage.setUsedRightSwipes(0);
        return usageRepository.save(usage);
    }

    public Map<String, Object> getUserSwipeUsage(Long userId) {
        Signup user = signupRepository.findById(userId)
                .orElseThrow(() -> new CustomException("User not found"));

        UserSubscription activeSub = userSubscriptionRepository.findActiveByUserId(userId);
        if (activeSub == null) throw new CustomException("No active subscription found");

        SubscriptionPlan plan = activeSub.getPlan();

        UserSubscriptionUsage usage = usageRepository.findByUserAndDate(user, LocalDate.now())
                .orElseGet(() -> createNewUsage(user, plan));

        Map<String, Object> data = new HashMap<>();
        data.put("date", usage.getDate());
        data.put("planName", plan.getPlanName());
        data.put("maxRightSwipes", plan.getMaxRightSwipes());
        data.put("maxLeftSwipes", plan.getMaxLeftSwipes());
        data.put("usedRightSwipes", usage.getUsedRightSwipes());
        data.put("usedLeftSwipes", usage.getUsedLeftSwipes());
        data.put("canLeftSwipe", plan.getCanLeftSwipe());
        data.put("remainingRightSwipes", plan.getMaxRightSwipes() - usage.getUsedRightSwipes());
        data.put("remainingLeftSwipes", plan.getCanLeftSwipe() ? plan.getMaxLeftSwipes() - usage.getUsedLeftSwipes() : 0);
        data.put("maxTableCreation", plan.getMaxTableCreation());

        return data;
    }

}
