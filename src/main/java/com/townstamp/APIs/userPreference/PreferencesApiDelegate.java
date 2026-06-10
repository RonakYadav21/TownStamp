package com.townstamp.APIs.userPreference;

import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.UserPreferenceDTO;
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
 * A delegate to be called by the {@link PreferencesApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-05-29T16:40:45.991192300+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface PreferencesApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * GET /preferences/{userId} : Get user preferences
     * Retrieve preferences for a tenant user. Requires &#x60;X-Tenant-ID&#x60; header and &#x60;userId&#x60; path parameter. Returns 404 if user or preference not found.
     *
     * @param xTenantID  (required)
     * @param userId  (required)
     * @return Preferences retrieved successfully (status code 200)
     *         or User or preferences not found (status code 404)
     *         or Internal server error (status code 500)
     * @see PreferencesApi#getUserPreferences
     */
    default ResponseEntity<UnifiedApiResponse> getUserPreferences(String xTenantID,
        Integer userId) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"minDistanceKm\" : 5, \"interestMatchPriority\" : false, \"maxAge\" : 35, \"maxDistanceKm\" : 50, \"minAge\" : 25, \"preferredVenues\" : [ \"Cafe\", \"Club\" ] }, \"meta\" : { \"error\" : \"User not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"minDistanceKm\" : 5, \"interestMatchPriority\" : false, \"maxAge\" : 35, \"maxDistanceKm\" : 50, \"minAge\" : 25, \"preferredVenues\" : [ \"Cafe\", \"Club\" ] }, \"meta\" : { \"error\" : \"User not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"minDistanceKm\" : 5, \"interestMatchPriority\" : false, \"maxAge\" : 35, \"maxDistanceKm\" : 50, \"minAge\" : 25, \"preferredVenues\" : [ \"Cafe\", \"Club\" ] }, \"meta\" : { \"error\" : \"User not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * POST /preferences/{userId} : Create or update user preferences
     * Create or update preferences for a tenant user. &#x60;userId&#x60; must exist in signup table. Tenant ID must be passed in header.
     *
     * @param xTenantID Tenant identifier for multi-tenancy (required)
     * @param userId User ID from signup table (foreign key) (required)
     * @param userPreferenceDTO  (required)
     * @return Preferences saved successfully (status code 201)
     *         or Bad request (status code 400)
     *         or User not found (status code 404)
     *         or Internal server error (status code 500)
     * @see PreferencesApi#saveUserPreferences
     */
    default ResponseEntity<UnifiedApiResponse> saveUserPreferences(String xTenantID,
        Integer userId,
        UserPreferenceDTO userPreferenceDTO) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"minDistanceKm\" : 5, \"interestMatchPriority\" : false, \"maxAge\" : 35, \"maxDistanceKm\" : 50, \"minAge\" : 25, \"preferredVenues\" : [ \"Cafe\", \"Club\" ] }, \"meta\" : { \"error\" : \"User not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"minDistanceKm\" : 5, \"interestMatchPriority\" : false, \"maxAge\" : 35, \"maxDistanceKm\" : 50, \"minAge\" : 25, \"preferredVenues\" : [ \"Cafe\", \"Club\" ] }, \"meta\" : { \"error\" : \"User not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"minDistanceKm\" : 5, \"interestMatchPriority\" : false, \"maxAge\" : 35, \"maxDistanceKm\" : 50, \"minAge\" : 25, \"preferredVenues\" : [ \"Cafe\", \"Club\" ] }, \"meta\" : { \"error\" : \"User not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"minDistanceKm\" : 5, \"interestMatchPriority\" : false, \"maxAge\" : 35, \"maxDistanceKm\" : 50, \"minAge\" : 25, \"preferredVenues\" : [ \"Cafe\", \"Club\" ] }, \"meta\" : { \"error\" : \"User not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
