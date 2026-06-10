package com.townstamp.APIs.tablefilter;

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
 * A delegate to be called by the {@link TablesfilterApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-05-29T16:40:44.276619700+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface TablesfilterApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * GET /tablesfilter : Filter tables by creator
     * Returns tables based on whether they were created by the current user. - **showMine &#x3D; true** → Tables created by the logged-in user   - **showMine &#x3D; false** → Tables created by other users within the same tenant 
     *
     * @param showMine Whether to include only tables created by the logged-in user (&#x60;true&#x60;) or exclude them (&#x60;false&#x60;).  (required)
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param page  (optional, default to 0)
     * @param size  (optional, default to 10)
     * @return Filtered tables fetched successfully (status code 200)
     *         or Invalid request parameters (status code 400)
     *         or Access denied (status code 403)
     *         or Internal server error (status code 500)
     * @see TablesfilterApi#filterTablesByCreator
     */
    default ResponseEntity<UnifiedApiResponse> filterTablesByCreator(Boolean showMine,
        String xTenantID,
        Integer page,
        Integer size) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"invitedUserId\" : 12 }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"invitedUserId\" : 12 }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"invitedUserId\" : 12 }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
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
