package com.townstamp.APIs.UserIdentity;

import com.townstamp.entityDTO.ErrorResponse;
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
 * A delegate to be called by the {@link UserIdentityApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-15T15:20:26.840713300+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface UserIdentityApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /user-identity/upload : Upload user identity documents
     *
     * @param xTenantID Tenant identifier for multi-tenancy. (required)
     * @param userId ID of the user (required)
     * @param aadharFile Aadhar document file (required)
     * @param faceImageFile Face image file (required)
     * @param voiceRecordingFile Voice recording file (required)
     * @return User identity uploaded successfully (status code 200)
     *         or Bad request - missing or invalid data (status code 400)
     *         or Internal server error (status code 500)
     * @see UserIdentityApi#uploadUserIdentity
     */
    default ResponseEntity<UnifiedApiResponse> uploadUserIdentity(String xTenantID,
        Long userId,
        MultipartFile aadharFile,
        MultipartFile faceImageFile,
        MultipartFile voiceRecordingFile) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"faceImageFileUrl\" : \"faceImageFileUrl\", \"createdAt\" : \"2000-01-23T04:56:07.000+00:00\", \"voiceRecordingFileUrl\" : \"voiceRecordingFileUrl\", \"aadharFileUrl\" : \"aadharFileUrl\", \"id\" : 0, \"userId\" : 6, \"updatedAt\" : \"2000-01-23T04:56:07.000+00:00\" }, \"meta\" : { \"error\" : \"Example of error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"Example of error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 }";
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
