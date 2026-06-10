package com.townstamp.APIs.UserSubscriptionUsage;

import com.townstamp.entityDTO.SwipeRequest;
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
 * A delegate to be called by the {@link SwipesApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-05-29T16:40:47.256647800+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface SwipesApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * GET /swipes/usage/{userId} : Get user&#39;s swipe usage for the current day
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param userId ID of the user (required)
     * @return Returns the swipe usage data for today (status code 200)
     *         or User not found or no active subscription (status code 404)
     * @see SwipesApi#getUserSwipeUsage
     */
    default ResponseEntity<UnifiedApiResponse> getUserSwipeUsage(String xTenantID,
        Integer userId) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"message\" : \"Swipe recorded successfully\", \"remainingRightSwipes\" : 8, \"remainingLeftSwipes\" : 4 }, \"meta\" : { \"error\" : \"Daily right swipe limit reached\", \"httpResponse\" : \"Bad Request\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * POST /swipes : Record a user swipe action
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param swipeRequest  (required)
     * @return Swipe recorded successfully (status code 200)
     *         or Invalid swipe request or limit reached (status code 400)
     * @see SwipesApi#handleSwipe
     */
    default ResponseEntity<UnifiedApiResponse> handleSwipe(String xTenantID,
        SwipeRequest swipeRequest) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"message\" : \"Swipe recorded successfully\", \"remainingRightSwipes\" : 8, \"remainingLeftSwipes\" : 4 }, \"meta\" : { \"error\" : \"Daily right swipe limit reached\", \"httpResponse\" : \"Bad Request\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"message\" : \"Swipe recorded successfully\", \"remainingRightSwipes\" : 8, \"remainingLeftSwipes\" : 4 }, \"meta\" : { \"error\" : \"Daily right swipe limit reached\", \"httpResponse\" : \"Bad Request\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
