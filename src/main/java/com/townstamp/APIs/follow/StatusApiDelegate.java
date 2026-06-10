package com.townstamp.APIs.follow;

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
 * A delegate to be called by the {@link StatusApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-05-29T16:40:44.519970100+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface StatusApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * GET /status/{userId} : Check if current user follows another user
     *
     * @param userId  (required)
     * @param xTenantID  (required)
     * @return Follow status (status code 200)
     * @see StatusApi#statusUserIdGet
     */
    default ResponseEntity<UnifiedApiResponse> statusUserIdGet(Long userId,
        String xTenantID) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"id\" : 1, \"followerId\" : 12, \"followingId\" : 45, \"createdAt\" : \"2025-10-29T10:45:00\" }, \"meta\" : { \"error\" : \"User not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
