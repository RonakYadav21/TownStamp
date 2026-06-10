package com.townstamp.APIs.userApproval;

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
 * A delegate to be called by the {@link UsersStatusApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-05-29T16:40:45.400114900+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface UsersStatusApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * PUT /usersStatus/{userId}/approve : Approve a user by their ID
     *
     * @param xTenantID Tenant identifier used to select the correct tenant schema. (required)
     * @param userId ID of the user to approve (required)
     * @return User approved successfully (status code 200)
     *         or User not found (status code 404)
     * @see UsersStatusApi#approveUser
     */
    default ResponseEntity<UnifiedApiResponse> approveUser(String xTenantID,
        Long userId) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : [ { \"mobileNumber\" : \"9876543210\", \"userId\" : 1, \"status\" : \"PENDING\" }, { \"mobileNumber\" : \"9876543210\", \"userId\" : 1, \"status\" : \"PENDING\" } ], \"meta\" : { \"error\" : \"User not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : [ { \"mobileNumber\" : \"9876543210\", \"userId\" : 1, \"status\" : \"PENDING\" }, { \"mobileNumber\" : \"9876543210\", \"userId\" : 1, \"status\" : \"PENDING\" } ], \"meta\" : { \"error\" : \"User not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /usersStatus/pending : Fetch users with pending verification status (tenant-wise)
     *
     * @param xTenantID Tenant identifier used to select the correct tenant schema. (required)
     * @return List of users with pending status retrieved successfully (status code 200)
     *         or No pending users found (status code 404)
     * @see UsersStatusApi#getPendingUsers
     */
    default ResponseEntity<UnifiedApiResponse> getPendingUsers(String xTenantID) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : [ { \"mobileNumber\" : \"9876543210\", \"userId\" : 1, \"status\" : \"PENDING\" }, { \"mobileNumber\" : \"9876543210\", \"userId\" : 1, \"status\" : \"PENDING\" } ], \"meta\" : { \"error\" : \"User not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : [ { \"mobileNumber\" : \"9876543210\", \"userId\" : 1, \"status\" : \"PENDING\" }, { \"mobileNumber\" : \"9876543210\", \"userId\" : 1, \"status\" : \"PENDING\" } ], \"meta\" : { \"error\" : \"User not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
