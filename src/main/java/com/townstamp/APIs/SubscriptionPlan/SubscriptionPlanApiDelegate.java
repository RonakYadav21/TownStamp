package com.townstamp.APIs.SubscriptionPlan;

import com.townstamp.entityDTO.SubscriptionPlanDTO;
import com.townstamp.entityDTO.UnifiedApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import jakarta.annotation.Generated;

/**
 * A delegate to be called by the {@link SubscriptionPlanApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-01T14:05:34.670388400+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface SubscriptionPlanApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /SubscriptionPlan : Create a new subscription plan
     *
     * @param xTenantID Tenant identifier for multi-tenancy. (required)
     * @param subscriptionPlanDTO  (required)
     * @return Plan created successfully (status code 200)
     * @see SubscriptionPlanApi#createPlan
     */
    default ResponseEntity<UnifiedApiResponse> createPlan(String xTenantID,
        SubscriptionPlanDTO subscriptionPlanDTO) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"durationInDays\" : 30, \"maxRightSwipes\" : 40, \"maxLeftSwipes\" : 10, \"price\" : 500, \"featureUnlocks\" : \"Extended visibility, premium badge, boost profile\", \"planName\" : \"Premium\", \"id\" : 1, \"canLeftSwipe\" : true, \"canSeeWhoFollowed\" : true, \"isActive\" : true, \"maxTableCreation\" : 6 }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * DELETE /SubscriptionPlan/{id} : Delete a subscription plan
     *
     * @param xTenantID Tenant identifier for multi-tenancy. (required)
     * @param id  (required)
     * @return Plan deleted successfully (status code 204)
     *         or Plan not found (status code 404)
     * @see SubscriptionPlanApi#deletePlan
     */
    default ResponseEntity<Void> deletePlan(String xTenantID,
        Integer id) {
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /SubscriptionPlan : Get all subscription plans
     *
     * @param xTenantID Tenant identifier for multi-tenancy. (required)
     * @return List of subscription plans (status code 200)
     * @see SubscriptionPlanApi#getAllPlans
     */
    default ResponseEntity<UnifiedApiResponse> getAllPlans(String xTenantID) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"durationInDays\" : 30, \"maxRightSwipes\" : 40, \"maxLeftSwipes\" : 10, \"price\" : 500, \"featureUnlocks\" : \"Extended visibility, premium badge, boost profile\", \"planName\" : \"Premium\", \"id\" : 1, \"canLeftSwipe\" : true, \"canSeeWhoFollowed\" : true, \"isActive\" : true, \"maxTableCreation\" : 6 }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /SubscriptionPlan/{id} : Get a subscription plan by ID
     *
     * @param xTenantID Tenant identifier for multi-tenancy. (required)
     * @param id ID of the subscription plan (required)
     * @return Subscription plan found (status code 200)
     *         or Plan not found (status code 404)
     * @see SubscriptionPlanApi#getPlanById
     */
    default ResponseEntity<UnifiedApiResponse> getPlanById(String xTenantID,
        Integer id) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"durationInDays\" : 30, \"maxRightSwipes\" : 40, \"maxLeftSwipes\" : 10, \"price\" : 500, \"featureUnlocks\" : \"Extended visibility, premium badge, boost profile\", \"planName\" : \"Premium\", \"id\" : 1, \"canLeftSwipe\" : true, \"canSeeWhoFollowed\" : true, \"isActive\" : true, \"maxTableCreation\" : 6 }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * PUT /SubscriptionPlan/{id} : Update a subscription plan
     *
     * @param xTenantID Tenant identifier for multi-tenancy. (required)
     * @param id  (required)
     * @param subscriptionPlanDTO  (required)
     * @return Plan updated successfully (status code 200)
     *         or Plan not found (status code 404)
     * @see SubscriptionPlanApi#updatePlan
     */
    default ResponseEntity<UnifiedApiResponse> updatePlan(String xTenantID,
        Integer id,
        SubscriptionPlanDTO subscriptionPlanDTO) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"durationInDays\" : 30, \"maxRightSwipes\" : 40, \"maxLeftSwipes\" : 10, \"price\" : 500, \"featureUnlocks\" : \"Extended visibility, premium badge, boost profile\", \"planName\" : \"Premium\", \"id\" : 1, \"canLeftSwipe\" : true, \"canSeeWhoFollowed\" : true, \"isActive\" : true, \"maxTableCreation\" : 6 }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
