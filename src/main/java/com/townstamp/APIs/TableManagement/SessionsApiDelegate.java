package com.townstamp.APIs.TableManagement;

import com.townstamp.entityDTO.TableMessageDTO;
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
 * A delegate to be called by the {@link SessionsApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-27T10:32:52.605326600+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface SessionsApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * GET /sessions/{sessionId}/messages : Get messages in a session
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param sessionId  (required)
     * @return List of messages (status code 200)
     * @see SessionsApi#getSessionMessages
     */
    default ResponseEntity<UnifiedApiResponse> getSessionMessages(String xTenantID,
        Integer sessionId) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"invitedUserId\" : 12 }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * POST /sessions/{sessionId}/messages : Send a message in a session
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param sessionId  (required)
     * @param tableMessageDTO  (required)
     * @return Message sent (status code 200)
     * @see SessionsApi#sendSessionMessage
     */
    default ResponseEntity<UnifiedApiResponse> sendSessionMessage(String xTenantID,
        Integer sessionId,
        TableMessageDTO tableMessageDTO) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"invitedUserId\" : 12 }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
