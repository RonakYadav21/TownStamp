package com.townstamp.service;

import com.townstamp.entity.SubscriptionPlan;
import com.townstamp.repository.SubscriptionPlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SubscriptionPlanService {

    @Autowired
    private SubscriptionPlanRepository repository;

    // Create
    public SubscriptionPlan createPlan(SubscriptionPlan plan) {
        if (repository.existsByPlanName(plan.getPlanName())) {
            throw new RuntimeException("Plan with this name already exists");
        }
        return repository.save(plan);
    }

    // Read All
    public List<SubscriptionPlan> getAllPlans() {
        return repository.findAll();
    }

    // Read By ID
    public Optional<SubscriptionPlan> getPlanById(Long id) {
        return repository.findById(id);
    }

    // Update
    public SubscriptionPlan updatePlan(Long id, SubscriptionPlan updatedPlan) {
        SubscriptionPlan plan = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        plan.setPlanName(updatedPlan.getPlanName());
        plan.setPrice(updatedPlan.getPrice());
        plan.setDurationInDays(updatedPlan.getDurationInDays());
        plan.setMaxRightSwipes(updatedPlan.getMaxRightSwipes());
        plan.setMaxLeftSwipes(updatedPlan.getMaxLeftSwipes());
        plan.setMaxTableCreation(updatedPlan.getMaxTableCreation());
        plan.setCanLeftSwipe(updatedPlan.getCanLeftSwipe());
        plan.setCanSeeWhoFollowed(updatedPlan.getCanSeeWhoFollowed());
        plan.setFeatureUnlocks(updatedPlan.getFeatureUnlocks());
        plan.setIsActive(updatedPlan.getIsActive());

        return repository.save(plan);
    }

    // Delete
    public void deletePlan(Long id) {
        SubscriptionPlan plan = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plan not found"));
        repository.delete(plan);
    }
}

