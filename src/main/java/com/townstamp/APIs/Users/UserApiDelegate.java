package com.townstamp.APIs.Users;

import com.townstamp.entityDTO.CreateUserRequest;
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
 * A delegate to be called by the {@link UserApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-01T14:05:35.504797100+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface UserApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /user/create : Create new user
     * Creates a new user for the specified tenant.
     *
     * @param xTenantID Tenant identifier for multi-tenancy. (required)
     * @param createUserRequest  (required)
     * @return User created successfully (status code 201)
     *         or Invalid input (status code 400)
     *         or Server error (status code 500)
     * @see UserApi#createUser
     */
    default ResponseEntity<UnifiedApiResponse> createUser(String xTenantID,
        CreateUserRequest createUserRequest) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"sampleField\" : \"sample data value\", \"description\" : \"This is an example of the data section.\" }, \"meta\" : { \"error\" : \"example of Error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"example of Error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 }";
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
