package com.townstamp.APIs.UserSubscription;

import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.UserSubscriptionDTO;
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
 * A delegate to be called by the {@link UserSubscriptionApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-05-29T16:40:45.701481600+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface UserSubscriptionApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /UserSubscription : Create a new user subscription
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param userSubscriptionDTO  (required)
     * @return Subscription created successfully (status code 201)
     * @see UserSubscriptionApi#createUserSubscription
     */
    default ResponseEntity<UnifiedApiResponse> createUserSubscription(String xTenantID,
        UserSubscriptionDTO userSubscriptionDTO) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"endDate\" : \"2025-11-20T00:00:00Z\", \"autoRenew\" : false, \"planId\" : 2, \"id\" : 1, \"isActive\" : true, \"userId\" : 10, \"startDate\" : \"2025-10-20T00:00:00Z\" }, \"meta\" : { \"error\" : \"example of Error message for API\", \"httpResponse\" : \"exampleCode\", \"responseCode\" : 0 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * DELETE /UserSubscription/{id} : Delete a user subscription
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param id  (required)
     * @return Subscription deleted successfully (status code 204)
     *         or Subscription not found (status code 404)
     * @see UserSubscriptionApi#deleteUserSubscription
     */
    default ResponseEntity<UnifiedApiResponse> deleteUserSubscription(String xTenantID,
        Integer id) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"endDate\" : \"2025-11-20T00:00:00Z\", \"autoRenew\" : false, \"planId\" : 2, \"id\" : 1, \"isActive\" : true, \"userId\" : 10, \"startDate\" : \"2025-10-20T00:00:00Z\" }, \"meta\" : { \"error\" : \"example of Error message for API\", \"httpResponse\" : \"exampleCode\", \"responseCode\" : 0 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /UserSubscription : Get all user subscriptions
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @return List of user subscriptions (status code 200)
     * @see UserSubscriptionApi#getAllUserSubscriptions
     */
    default ResponseEntity<UnifiedApiResponse> getAllUserSubscriptions(String xTenantID) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"endDate\" : \"2025-11-20T00:00:00Z\", \"autoRenew\" : false, \"planId\" : 2, \"id\" : 1, \"isActive\" : true, \"userId\" : 10, \"startDate\" : \"2025-10-20T00:00:00Z\" }, \"meta\" : { \"error\" : \"example of Error message for API\", \"httpResponse\" : \"exampleCode\", \"responseCode\" : 0 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /UserSubscription/{id} : Get a user subscription by ID
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param id ID of the user subscription (required)
     * @return Subscription found (status code 200)
     *         or Subscription not found (status code 404)
     * @see UserSubscriptionApi#getUserSubscriptionById
     */
    default ResponseEntity<UnifiedApiResponse> getUserSubscriptionById(String xTenantID,
        Integer id) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"endDate\" : \"2025-11-20T00:00:00Z\", \"autoRenew\" : false, \"planId\" : 2, \"id\" : 1, \"isActive\" : true, \"userId\" : 10, \"startDate\" : \"2025-10-20T00:00:00Z\" }, \"meta\" : { \"error\" : \"example of Error message for API\", \"httpResponse\" : \"exampleCode\", \"responseCode\" : 0 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * PUT /UserSubscription/{id} : Update a user subscription
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param id  (required)
     * @param userSubscriptionDTO  (required)
     * @return Subscription updated successfully (status code 200)
     *         or Subscription not found (status code 404)
     * @see UserSubscriptionApi#updateUserSubscription
     */
    default ResponseEntity<UnifiedApiResponse> updateUserSubscription(String xTenantID,
        Integer id,
        UserSubscriptionDTO userSubscriptionDTO) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"endDate\" : \"2025-11-20T00:00:00Z\", \"autoRenew\" : false, \"planId\" : 2, \"id\" : 1, \"isActive\" : true, \"userId\" : 10, \"startDate\" : \"2025-10-20T00:00:00Z\" }, \"meta\" : { \"error\" : \"example of Error message for API\", \"httpResponse\" : \"exampleCode\", \"responseCode\" : 0 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
