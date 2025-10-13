package com.townstamp.APIs.Authentication;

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
 * A delegate to be called by the {@link VerifyOtpApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-13T17:11:54.415718900+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface VerifyOtpApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /verify-otp : Verify OTP and create user/admin
     * Verify OTP sent to mobile number. If successful, create user/admin and return JWT.
     *
     * @param mobileNumber Mobile number for OTP verification (required)
     * @param enteredOtp OTP entered by user (required)
     * @param xTenantID Optional tenant ID (optional)
     * @return OTP verified successfully (status code 200)
     *         or Invalid OTP (status code 400)
     * @see VerifyOtpApi#verifyOtp
     */
    default ResponseEntity<UnifiedApiResponse> verifyOtp(String mobileNumber,
        String enteredOtp,
        String xTenantID) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"userId\" : 1, \"token\" : \"eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...\" }, \"meta\" : { \"error\" : \"Invalid OTP. Try again!\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"userId\" : 1, \"token\" : \"eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...\" }, \"meta\" : { \"error\" : \"Invalid OTP. Try again!\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
