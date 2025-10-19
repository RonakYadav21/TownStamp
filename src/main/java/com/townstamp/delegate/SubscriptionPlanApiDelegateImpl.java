package com.townstamp.delegate;

import com.townstamp.APIs.SubscriptionPlan.SubscriptionPlanApiDelegate;
import com.townstamp.entity.SubscriptionPlan;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.SubscriptionPlanDTO;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.mapper.SubscriptionPlanMapper;
import com.townstamp.service.SubscriptionPlanService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SubscriptionPlanApiDelegateImpl implements SubscriptionPlanApiDelegate {
    private final SubscriptionPlanService service;
    private final SubscriptionPlanMapper mapper;


    @Override
    public ResponseEntity<UnifiedApiResponse> createPlan(SubscriptionPlanDTO subscriptionPlanDTO) {
        log.info("Creating subscription plan: {}", subscriptionPlanDTO.getPlanName());

        if (subscriptionPlanDTO.getPlanName() == null || subscriptionPlanDTO.getPlanName().trim().length() < 3) {
            throw new IllegalArgumentException("Plan name must have at least 3 characters.");
        }

        SubscriptionPlan plan = mapper.toEntity(subscriptionPlanDTO);
        SubscriptionPlan created = service.createPlan(plan);
        SubscriptionPlanDTO createdDto = mapper.toDto(created);

        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse error = new ErrorResponse();
        error.setResponseCode(HttpStatus.CREATED.value());
        response.setMeta(error);
        response.setData(createdDto);

        log.info("Subscription plan created with ID: {}", created.getId());
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> getAllPlans() {
        log.info("Fetching all subscription plans");
        List<SubscriptionPlan> plans = service.getAllPlans();
        List<SubscriptionPlanDTO> dtoList = mapper.toDto(plans);

        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse error = new ErrorResponse();
        error.setResponseCode(HttpStatus.OK.value());
        response.setMeta(error);
        response.setData(dtoList);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

//    @Override
//    public ResponseEntity<UnifiedApiResponse> getPlanById(Long id) {
//        log.info("Fetching subscription plan by ID: {}", id);
//
//        SubscriptionPlan plan = service.getPlanById(id)
//                .orElseThrow(() -> new IllegalArgumentException("Plan not found with ID: " + id));
//        SubscriptionPlanDTO dto = mapper.toDto(plan);
//
//        UnifiedApiResponse response = new UnifiedApiResponse();
//        ErrorResponse error = new ErrorResponse();
//        error.setResponseCode(HttpStatus.OK.value());
//        response.setMeta(error);
//        response.setData(dto);
//

    @Override
    public ResponseEntity<Void> deletePlan(Integer id) {
        return SubscriptionPlanApiDelegate.super.deletePlan(id);
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> getPlanById(Integer id) {
        return SubscriptionPlanApiDelegate.super.getPlanById(id);
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> updatePlan(Integer id, SubscriptionPlanDTO subscriptionPlanDTO) {
        return SubscriptionPlanApiDelegate.super.updatePlan(id, subscriptionPlanDTO);
    }
//        return new ResponseEntity<>(response, HttpStatus.OK);
//    }

//    @Override
//    public ResponseEntity<UnifiedApiResponse> updatePlan(Long id, SubscriptionPlanDTO subscriptionPlanDTO) {
//        log.info("Updating subscription plan ID: {}", id);
//
//        SubscriptionPlan plan = mapper.toEntity(subscriptionPlanDTO);
//        SubscriptionPlan updated = service.updatePlan(id, plan);
//        SubscriptionPlanDTO updatedDto = mapper.toDto(updated);
//
//        UnifiedApiResponse response = new UnifiedApiResponse();
//        ErrorResponse error = new ErrorResponse();
//        error.setResponseCode(HttpStatus.OK.value());
//        response.setMeta(error);
//        response.setData(updatedDto);
//
//        log.info("Subscription plan updated successfully: {}", updated.getId());
//        return new ResponseEntity<>(response, HttpStatus.OK);
//    }

//    @Override
//    public ResponseEntity<Void> deletePlan(Long id) {
//        log.info("Deleting subscription plan ID: {}", id);
//        service.deletePlan(id);
//        return ResponseEntity.noContent().build();
//    }
}
