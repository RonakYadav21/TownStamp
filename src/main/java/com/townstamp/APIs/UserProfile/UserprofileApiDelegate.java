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
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-13T15:30:56.702594900+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface UserprofileApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /userprofile/create : Create new user profile
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param userProfileDto  (required)
     * @return User profile created successfully (status code 200)
     *         or Invalid input (status code 400)
     * @see UserprofileApi#userprofileCreatePost
     */
    default ResponseEntity<UnifiedApiResponse> userprofileCreatePost(String xTenantID,
        UserProfileDto userProfileDto) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"fullName\" : \"John Doe\", \"gender\" : \"Male\", \"about\" : \"I love coding and traveling.\", \"dob\" : \"1990-05-15\" }, \"meta\" : { \"error\" : \"example of Error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"example of Error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * DELETE /userprofile/{id} : Delete user profile
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param id  (required)
     * @return User profile deleted successfully (status code 204)
     *         or User profile not found (status code 404)
     * @see UserprofileApi#userprofileIdDelete
     */
    default ResponseEntity<Void> userprofileIdDelete(String xTenantID,
        Long id) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"example of Error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /userprofile/{id} : Get user profile by ID
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param id  (required)
     * @return User profile retrieved successfully (status code 200)
     *         or User profile not found (status code 404)
     * @see UserprofileApi#userprofileIdGet
     */
    default ResponseEntity<UnifiedApiResponse> userprofileIdGet(String xTenantID,
        Long id) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"fullName\" : \"John Doe\", \"gender\" : \"Male\", \"about\" : \"I love coding and traveling.\", \"dob\" : \"1990-05-15\" }, \"meta\" : { \"error\" : \"example of Error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"example of Error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * PUT /userprofile/{id} : Update user profile
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param id  (required)
     * @param userProfileDto  (required)
     * @return User profile updated successfully (status code 200)
     *         or User profile not found (status code 404)
     * @see UserprofileApi#userprofileIdPut
     */
    default ResponseEntity<UnifiedApiResponse> userprofileIdPut(String xTenantID,
        Long id,
        UserProfileDto userProfileDto) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"fullName\" : \"John Doe\", \"gender\" : \"Male\", \"about\" : \"I love coding and traveling.\", \"dob\" : \"1990-05-15\" }, \"meta\" : { \"error\" : \"example of Error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"example of Error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
