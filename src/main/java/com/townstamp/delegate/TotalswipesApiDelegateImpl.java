package com.townstamp.delegate;
import com.townstamp.APIs.totalswipes.TotalswipesApiDelegate;
import com.townstamp.entity.SubscriptionPlan;
import com.townstamp.entity.UserSubscription;
import com.townstamp.entity.UserSubscriptionUsage;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.SwipesUsageResponseDTO;
import com.townstamp.entityDTO.UnifiedApiResponseUserUsage;
import com.townstamp.repository.UserSubscriptionRepository;
import com.townstamp.repository.UserSubscriptionUsageRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TotalswipesApiDelegateImpl implements TotalswipesApiDelegate {

    private final UserSubscriptionRepository userSubscriptionRepository;
    private final UserSubscriptionUsageRepository userSubscriptionUsageRepository;

    public TotalswipesApiDelegateImpl(UserSubscriptionRepository userSubscriptionRepository,
                                      UserSubscriptionUsageRepository userSubscriptionUsageRepository) {
        this.userSubscriptionRepository = userSubscriptionRepository;
        this.userSubscriptionUsageRepository = userSubscriptionUsageRepository;
    }

    /**
     * GET /totalswipes/remaining/{userId}
     */
    @Override
    public ResponseEntity<UnifiedApiResponseUserUsage> getRemainingUsage(String xTenantID, Long userId) {
        try {
            List<UserSubscription> activeSubs = userSubscriptionRepository.findByUserIdAndIsActiveTrue(userId);
            if (activeSubs.isEmpty()) {
                return buildErrorResponse("No active subscriptions found for user " + userId, HttpStatus.NOT_FOUND);
            }

            int totalRight = 0;
            int totalLeft = 0;
            int totalTables = 0;

            for (UserSubscription sub : activeSubs) {
                SubscriptionPlan plan = sub.getPlan();
                if (plan != null && Boolean.TRUE.equals(plan.getIsActive())) {
                    totalRight += plan.getMaxRightSwipes() != null ? plan.getMaxRightSwipes() : 0;
                    totalLeft += plan.getMaxLeftSwipes() != null ? plan.getMaxLeftSwipes() : 0;
                    totalTables += plan.getMaxTableCreation() != null ? plan.getMaxTableCreation() : 0;
                }
            }

            // Fetch today's usage (if any)
            UserSubscriptionUsage usage = userSubscriptionUsageRepository
                    .findByUserIdAndDate(userId, LocalDate.now())
                    .orElse(new UserSubscriptionUsage());

            int usedRight = usage.getUsedRightSwipes() != null ? usage.getUsedRightSwipes() : 0;
            int usedLeft = usage.getUsedLeftSwipes() != null ? usage.getUsedLeftSwipes() : 0;

            // Remaining counts
            SwipesUsageResponseDTO dto = new SwipesUsageResponseDTO();
            dto.setRightSwipes(Math.max(totalRight - usedRight, 0));
            dto.setLeftSwipes(Math.max(totalLeft - usedLeft, 0));
            dto.setTableCreations(totalTables);

            // Build final response
            UnifiedApiResponseUserUsage response = new UnifiedApiResponseUserUsage()
                    .meta(new ErrorResponse()
                            .error(null)
                            .responseCode(HttpStatus.OK.value())
                            .httpResponse(HttpStatus.OK.getReasonPhrase()))
                    .data(dto);

            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(response);

        } catch (Exception ex) {
            return buildErrorResponse(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * GET /totalswipes/allowed/{userId}
     */
    @Override
    public ResponseEntity<UnifiedApiResponseUserUsage> getTotalAllowedUsage(String xTenantID, Long userId) {
        try {
            List<UserSubscription> activeSubs = userSubscriptionRepository.findByUserIdAndIsActiveTrue(userId);
            if (activeSubs.isEmpty()) {
                return buildErrorResponse("No active subscriptions found for user " + userId, HttpStatus.NOT_FOUND);
            }

            int totalRight = 0;
            int totalLeft = 0;
            int totalTables = 0;

            for (UserSubscription sub : activeSubs) {
                SubscriptionPlan plan = sub.getPlan();
                if (plan != null && Boolean.TRUE.equals(plan.getIsActive())) {
                    totalRight += plan.getMaxRightSwipes() != null ? plan.getMaxRightSwipes() : 0;
                    totalLeft += plan.getMaxLeftSwipes() != null ? plan.getMaxLeftSwipes() : 0;
                    totalTables += plan.getMaxTableCreation() != null ? plan.getMaxTableCreation() : 0;
                }
            }

            SwipesUsageResponseDTO dto = new SwipesUsageResponseDTO();
            dto.setRightSwipes(totalRight);
            dto.setLeftSwipes(totalLeft);
            dto.setTableCreations(totalTables);

            UnifiedApiResponseUserUsage response = new UnifiedApiResponseUserUsage()
                    .meta(new ErrorResponse()
                            .error(null)
                            .responseCode(HttpStatus.OK.value())
                            .httpResponse(HttpStatus.OK.getReasonPhrase()))
                    .data(dto);

            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(response);

        } catch (Exception ex) {
            return buildErrorResponse(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Helper method for error responses
     */
    private ResponseEntity<UnifiedApiResponseUserUsage> buildErrorResponse(String message, HttpStatus status) {
        UnifiedApiResponseUserUsage response = new UnifiedApiResponseUserUsage()
                .meta(new ErrorResponse()
                        .error(message)
                        .responseCode(status.value())
                        .httpResponse(status.getReasonPhrase()))
                .data(null);

        return ResponseEntity.status(status)
                .contentType(MediaType.APPLICATION_JSON)
                .body(response);
    }
}
