package com.townstamp.APIs.Authentication;

import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.VerifyOtpRequest;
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
 * A delegate to be called by the {@link VerifyOtpApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-27T10:13:03.512884900+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface VerifyOtpApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /verify-otp : Verify OTP and create user/admin
     * Verify OTP sent to mobile number. If successful, create user/admin and return JWT.
     *
     * @param xTenantID Tenant identifier for multi-tenancy. (required)
     * @param verifyOtpRequest  (required)
     * @return OTP verified successfully (status code 200)
     *         or Invalid OTP (status code 400)
     * @see VerifyOtpApi#verifyOtp
     */
    default ResponseEntity<UnifiedApiResponse> verifyOtp(String xTenantID,
        VerifyOtpRequest verifyOtpRequest) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"sampleField\" : \"sample data value\", \"description\" : \"This is an example of the data section.\" }, \"meta\" : { \"error\" : \"example of Error message for API\", \"httpResponse\" : \"exampleCode\", \"responseCode\" : 0 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"sampleField\" : \"sample data value\", \"description\" : \"This is an example of the data section.\" }, \"meta\" : { \"error\" : \"example of Error message for API\", \"httpResponse\" : \"exampleCode\", \"responseCode\" : 0 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
