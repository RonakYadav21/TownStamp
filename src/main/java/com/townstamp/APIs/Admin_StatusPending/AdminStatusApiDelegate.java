package com.townstamp.APIs.Admin_StatusPending;

import com.townstamp.entityDTO.AdminStatusUpdateRequest;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.UnifiedPendingAdminsResponse;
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
 * A delegate to be called by the {@link AdminStatusApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-27T23:35:16.474235300+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface AdminStatusApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * PATCH /AdminStatus/{adminId}/status : Update admin status
     * Super Admin updates the status of a PENDING admin to either ACCEPTED or REJECTED.
     *
     * @param adminId Unique ID of the admin to update (required)
     * @param adminStatusUpdateRequest  (required)
     * @return Admin status updated successfully (status code 200)
     *         or Invalid input (e.g., invalid status) (status code 400)
     *         or Admin not found (status code 404)
     *         or Internal server error (status code 500)
     * @see AdminStatusApi#adminStatusAdminIdStatusPatch
     */
    default ResponseEntity<UnifiedApiResponse> adminStatusAdminIdStatusPatch(Long adminId,
        AdminStatusUpdateRequest adminStatusUpdateRequest) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"role\" : \"ADMIN\", \"name\" : \"John Doe\", \"id\" : 1, \"phoneNo\" : \"9876543210\", \"status\" : \"PENDING\" }, \"message\" : \"Admin status updated successfully\", \"responseCode\" : 200 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"message\" : \"Internal server error\", \"responseCode\" : 500 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"message\" : \"Internal server error\", \"responseCode\" : 500 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"message\" : \"Internal server error\", \"responseCode\" : 500 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /AdminStatus/pending : Get all admins with status PENDING
     * Returns a list of all admins whose status is PENDING. No tenant ID required.
     *
     * @return List of pending admins (status code 200)
     *         or Internal server error (status code 500)
     * @see AdminStatusApi#adminStatusPendingGet
     */
    default ResponseEntity<UnifiedPendingAdminsResponse> adminStatusPendingGet() {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : [ { \"role\" : \"ADMIN\", \"name\" : \"John Doe\", \"id\" : 1, \"phoneNo\" : \"9876543210\", \"status\" : \"PENDING\" }, { \"role\" : \"ADMIN\", \"name\" : \"John Doe\", \"id\" : 1, \"phoneNo\" : \"9876543210\", \"status\" : \"PENDING\" } ], \"message\" : \"List of pending admins retrieved successfully\", \"responseCode\" : 200 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"message\" : \"Internal server error\", \"responseCode\" : 500 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
