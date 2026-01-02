package com.townstamp.APIs.PanicAlert;

import com.townstamp.entityDTO.PanicRequestDTO;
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
 * A delegate to be called by the {@link PanicApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-01T14:05:37.438476300+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface PanicApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /panic : Send panic alert to all trusted contacts of a user
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param panicRequestDTO  (required)
     * @return Panic alert sent successfully (status code 200)
     *         or No trusted contacts found for this user (status code 404)
     *         or Internal server error (status code 500)
     * @see PanicApi#sendPanicAlert
     */
    default ResponseEntity<UnifiedApiResponse> sendPanicAlert(String xTenantID,
        PanicRequestDTO panicRequestDTO) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"notifiedContacts\" : [ \"+919876543210\", \"+919812345678\", \"+919800012345\" ], \"latitude\" : 28.6139, \"message\" : \"Panic alert sent successfully to 3 contacts\", \"longitude\" : 77.209, \"timestamp\" : \"2025-10-29T14:20:00Z\" }, \"meta\" : { \"error\" : \"error\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
