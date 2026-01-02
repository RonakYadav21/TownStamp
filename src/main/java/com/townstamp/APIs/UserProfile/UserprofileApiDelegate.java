package com.townstamp.APIs.UserProfile;

import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.UserProfileDto;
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
 * A delegate to be called by the {@link UserprofileApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-01T14:05:35.693611700+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface UserprofileApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /userprofile/create : Create new user profile
     * Create a new user profile. The userId must exist in the signup table.
     *
     * @param xTenantID Tenant identifier for multi-tenancy (required)
     * @param userId  (required)
     * @param userProfileDto  (required)
     * @return User profile created successfully (status code 201)
     *         or UserId not found in signup table or invalid input (status code 400)
     * @see UserprofileApi#userprofileCreatePost
     */
    default ResponseEntity<UnifiedApiResponse> userprofileCreatePost(String xTenantID,
        Long userId,
        UserProfileDto userProfileDto) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"createdAt\" : \"2000-01-23T04:56:07.000+00:00\", \"occupation\" : \"ENGINEER\", \"gender\" : \"Male\", \"dob\" : \"2004-04-10\", \"about\" : \"I love coding and traveling.\", \"fullName\" : \"Piyush Mahajan\", \"relationshipStatus\" : \"SINGLE\", \"weight\" : 70.2, \"userId\" : 1, \"religion\" : \"HINDU\", \"height\" : 175.5, \"updatedAt\" : \"2000-01-23T04:56:07.000+00:00\" }, \"meta\" : { \"error\" : \"Example of error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"Example of error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * DELETE /userprofile/{userId} : Delete user profile by User ID
     * Delete an existing user profile. Returns 404 if profile not found.
     *
     * @param xTenantID Tenant identifier for multi-tenancy (required)
     * @param userId  (required)
     * @return User profile deleted successfully (status code 204)
     *         or User profile not found (status code 404)
     * @see UserprofileApi#userprofileUserIdDelete
     */
    default ResponseEntity<Void> userprofileUserIdDelete(String xTenantID,
        Long userId) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"Example of error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /userprofile/{userId} : Get user profile by User ID
     *
     * @param xTenantID Tenant identifier for multi-tenancy (required)
     * @param userId  (required)
     * @return User profile retrieved successfully (status code 200)
     *         or User profile not found (status code 404)
     * @see UserprofileApi#userprofileUserIdGet
     */
    default ResponseEntity<UnifiedApiResponse> userprofileUserIdGet(String xTenantID,
        Long userId) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"createdAt\" : \"2000-01-23T04:56:07.000+00:00\", \"occupation\" : \"ENGINEER\", \"gender\" : \"Male\", \"dob\" : \"2004-04-10\", \"about\" : \"I love coding and traveling.\", \"fullName\" : \"Piyush Mahajan\", \"relationshipStatus\" : \"SINGLE\", \"weight\" : 70.2, \"userId\" : 1, \"religion\" : \"HINDU\", \"height\" : 175.5, \"updatedAt\" : \"2000-01-23T04:56:07.000+00:00\" }, \"meta\" : { \"error\" : \"Example of error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"Example of error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * POST /userprofile/{userId}/photos : Upload profile/background photos for a user
     *
     * @param xTenantID Tenant identifier for multi-tenancy (required)
     * @param userId  (required)
     * @param profilePhoto  (optional)
     * @param backgroundPhoto  (optional)
     * @return Uploaded and saved photo URLs (status code 200)
     *         or Bad request (status code 400)
     *         or User not found (status code 404)
     * @see UserprofileApi#userprofileUserIdPhotosPost
     */
    default ResponseEntity<UnifiedApiResponse> userprofileUserIdPhotosPost(String xTenantID,
        Integer userId,
        MultipartFile profilePhoto,
        MultipartFile backgroundPhoto) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"createdAt\" : \"2000-01-23T04:56:07.000+00:00\", \"occupation\" : \"ENGINEER\", \"gender\" : \"Male\", \"dob\" : \"2004-04-10\", \"about\" : \"I love coding and traveling.\", \"fullName\" : \"Piyush Mahajan\", \"relationshipStatus\" : \"SINGLE\", \"weight\" : 70.2, \"userId\" : 1, \"religion\" : \"HINDU\", \"height\" : 175.5, \"updatedAt\" : \"2000-01-23T04:56:07.000+00:00\" }, \"meta\" : { \"error\" : \"Example of error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * PUT /userprofile/{userId} : Update user profile by User ID
     * Update an existing user profile. Returns 404 if profile not found.
     *
     * @param xTenantID Tenant identifier for multi-tenancy (required)
     * @param userId  (required)
     * @param userProfileDto  (required)
     * @return User profile updated successfully (status code 200)
     *         or User profile not found (status code 404)
     * @see UserprofileApi#userprofileUserIdPut
     */
    default ResponseEntity<UnifiedApiResponse> userprofileUserIdPut(String xTenantID,
        Long userId,
        UserProfileDto userProfileDto) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"createdAt\" : \"2000-01-23T04:56:07.000+00:00\", \"occupation\" : \"ENGINEER\", \"gender\" : \"Male\", \"dob\" : \"2004-04-10\", \"about\" : \"I love coding and traveling.\", \"fullName\" : \"Piyush Mahajan\", \"relationshipStatus\" : \"SINGLE\", \"weight\" : 70.2, \"userId\" : 1, \"religion\" : \"HINDU\", \"height\" : 175.5, \"updatedAt\" : \"2000-01-23T04:56:07.000+00:00\" }, \"meta\" : { \"error\" : \"Example of error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"Example of error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
