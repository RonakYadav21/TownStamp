package com.townstamp.APIs.userPhoto;

import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.UnifiedApiResponseUserPhotos;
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
 * A delegate to be called by the {@link UserPhotosApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-01T14:05:35.949094100+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface UserPhotosApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * GET /user-photos/{userId} : Get all photo URLs for a user
     * Retrieves all photo URLs uploaded by a specific user.
     *
     * @param userId ID of the user whose photos to retrieve (required)
     * @param xTenantID Optional tenant ID (optional)
     * @return Successfully retrieved user photos (status code 200)
     *         or User or photos not found (status code 404)
     *         or Internal server error (status code 500)
     * @see UserPhotosApi#getUserPhotos
     */
    default ResponseEntity<UnifiedApiResponseUserPhotos> getUserPhotos(Long userId,
        String xTenantID) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"photoUrls\" : [ \"https://res.cloudinary.com/demo/image/upload/v1696981234/photo1.jpg\", \"https://res.cloudinary.com/demo/image/upload/v1696981234/photo2.jpg\" ], \"userId\" : 101 }, \"meta\" : { \"error\" : \"Example of error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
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

    /**
     * POST /user-photos/upload/{userId} : Upload multiple photos for a user
     * Uploads multiple photos for a user and stores their URLs in the database.
     *
     * @param userId ID of the user uploading photos (required)
     * @param photos  (required)
     * @param xTenantID Optional tenant ID (optional)
     * @return Successfully uploaded photos (status code 200)
     *         or User not found (status code 404)
     *         or Internal server error (status code 500)
     * @see UserPhotosApi#uploadUserPhotos
     */
    default ResponseEntity<UnifiedApiResponse> uploadUserPhotos(Long userId,
        List<MultipartFile> photos,
        String xTenantID) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"uploadedPhotos\" : [ \"https://res.cloudinary.com/demo/image/upload/v1696981234/photo1.jpg\", \"https://res.cloudinary.com/demo/image/upload/v1696981234/photo2.jpg\" ] }, \"meta\" : { \"error\" : \"Example of error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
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
