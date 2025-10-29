package com.townstamp.APIs.UserRating;

import com.townstamp.entityDTO.AverageRatingResponseDTO;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.UserRatingRequestDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.context.request.NativeWebRequest;

import java.util.Optional;
import jakarta.annotation.Generated;

/**
 * A delegate to be called by the {@link UserRatingsApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T17:04:14.366118500+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface UserRatingsApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /UserRatings : Give a new rating to another user
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param userRatingRequestDTO  (required)
     * @return Rating created successfully (status code 201)
     *         or Invalid input or duplicate rating (status code 400)
     * @see UserRatingsApi#createUserRating
     */
    default ResponseEntity<UnifiedApiResponse> createUserRating(String xTenantID,
        UserRatingRequestDTO userRatingRequestDTO) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"createdAt\" : \"2025-10-29T12:45:00Z\", \"raterId\" : 1, \"rating\" : 4, \"ratedUserId\" : 2, \"id\" : 10 }, \"meta\" : { \"error\" : \"Validation failed\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * DELETE /UserRatings/{id} : Delete a rating by ID
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param id ID of the rating to delete (required)
     * @return Rating deleted successfully (status code 204)
     *         or Rating not found (status code 404)
     * @see UserRatingsApi#deleteUserRating
     */
    default ResponseEntity<Void> deleteUserRating(String xTenantID,
        Long id) {
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /UserRatings : Get all user ratings
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @return List of all user ratings (status code 200)
     * @see UserRatingsApi#getAllUserRatings
     */
    default ResponseEntity<UnifiedApiResponse> getAllUserRatings(String xTenantID) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"createdAt\" : \"2025-10-29T12:45:00Z\", \"raterId\" : 1, \"rating\" : 4, \"ratedUserId\" : 2, \"id\" : 10 }, \"meta\" : { \"error\" : \"Validation failed\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /UserRatings/{ratedUserId}/average : Get average rating of a user
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param ratedUserId ID of the user whose average rating to fetch (required)
     * @return Average rating fetched successfully (status code 200)
     *         or User not found (status code 404)
     * @see UserRatingsApi#getAverageRating
     */
    default ResponseEntity<AverageRatingResponseDTO> getAverageRating(String xTenantID,
                                                                      Long ratedUserId) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"averageRating\" : 4.2, \"totalRatings\" : 5, \"ratedUserId\" : 2 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /UserRatings/{id} : Get a specific rating by ID
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param id Rating ID (required)
     * @return Rating found successfully (status code 200)
     *         or Rating not found (status code 404)
     * @see UserRatingsApi#getUserRatingById
     */
    default ResponseEntity<UnifiedApiResponse> getUserRatingById(String xTenantID,
        Long id) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"createdAt\" : \"2025-10-29T12:45:00Z\", \"raterId\" : 1, \"rating\" : 4, \"ratedUserId\" : 2, \"id\" : 10 }, \"meta\" : { \"error\" : \"Validation failed\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
