package com.townstamp.APIs.totalswipes;

import com.townstamp.entityDTO.UnifiedApiResponseError;
import com.townstamp.entityDTO.UnifiedApiResponseUserUsage;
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
 * A delegate to be called by the {@link TotalswipesApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-01T14:00:44.444938600+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface TotalswipesApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * GET /totalswipes/remaining/{userId} : Get remaining swipes and table creations for a user
     * Returns how many right/left swipes and table creations the user can still use based on active subscriptions and usage history.
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param userId ID of the user whose remaining usage will be fetched (required)
     * @return Successfully fetched remaining usage counts (status code 200)
     *         or Invalid request or missing parameters (status code 400)
     *         or Internal server error (status code 500)
     * @see TotalswipesApi#getRemainingUsage
     */
    default ResponseEntity<UnifiedApiResponseUserUsage> getRemainingUsage(String xTenantID,
        Long userId) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"leftSwipes\" : 150, \"rightSwipes\" : 200, \"tableCreations\" : 5 }, \"meta\" : { \"error\" : \"error\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : \"\", \"meta\" : { \"error\" : \"error\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : \"\", \"meta\" : { \"error\" : \"error\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /totalswipes/allowed/{userId} : Get total allowed swipes and table creations for a user
     * Returns the total allowed right swipes, left swipes, and table creations for all active plans of a user.
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param userId ID of the user whose subscription usage will be fetched (required)
     * @return Successfully fetched total allowed usage counts (status code 200)
     *         or Invalid request or missing parameters (status code 400)
     *         or Internal server error (status code 500)
     * @see TotalswipesApi#getTotalAllowedUsage
     */
    default ResponseEntity<UnifiedApiResponseUserUsage> getTotalAllowedUsage(String xTenantID,
        Long userId) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"leftSwipes\" : 150, \"rightSwipes\" : 200, \"tableCreations\" : 5 }, \"meta\" : { \"error\" : \"error\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : \"\", \"meta\" : { \"error\" : \"error\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : \"\", \"meta\" : { \"error\" : \"error\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
