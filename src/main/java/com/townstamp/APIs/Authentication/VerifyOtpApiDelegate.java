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
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-14T14:28:46.172051200+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface VerifyOtpApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /verify-otp : Verify OTP and create user/admin
     * Verify OTP sent to mobile number. - If valid and &#x60;X-Tenant-ID&#x60; is present → create user in tenant schema. - If valid and header is omitted → create admin in &#x60;public.admin&#x60; table. 
     *
     * @param mobileNumber Mobile number for OTP verification. (required)
     * @param enteredOtp OTP entered by user/admin. (required)
     * @param xTenantID Tenant ID (for users only). (optional)
     * @return OTP verified successfully (status code 200)
     *         or Invalid or expired OTP (status code 400)
     * @see VerifyOtpApi#verifyOtp
     */
    default ResponseEntity<UnifiedApiResponse> verifyOtp(String mobileNumber,
        String enteredOtp,
        String xTenantID) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"message\" : \"OTP sent successfully to 9876543210\" }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"message\" : \"OTP sent successfully to 9876543210\" }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
