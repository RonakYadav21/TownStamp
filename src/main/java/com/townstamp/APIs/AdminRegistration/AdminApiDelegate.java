package com.townstamp.APIs.AdminRegistration;

import com.townstamp.entityDTO.AdminRegisterPostRequest;
import com.townstamp.entityDTO.AdminVerifyOtpPostRequest;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.UnifiedApiResponseWithToken;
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
 * A delegate to be called by the {@link AdminApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-26T21:57:56.281453400+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface AdminApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /admin/register : Register a new admin
     * Register an admin with name, phone number, and role. Status defaults to PENDING. Sends OTP to the provided phone number.
     *
     * @param adminRegisterPostRequest  (required)
     * @return OTP sent successfully (status code 201)
     *         or Invalid input (status code 400)
     *         or Server error (status code 500)
     * @see AdminApi#adminRegisterPost
     */
    default ResponseEntity<UnifiedApiResponse> adminRegisterPost(AdminRegisterPostRequest adminRegisterPostRequest) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"role\" : \"ADMIN\", \"name\" : \"John Doe\", \"id\" : 1, \"phoneNo\" : \"9876543210\", \"status\" : \"PENDING\" }, \"message\" : \"OTP sent successfully\", \"responseCode\" : 201 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"message\" : \"Invalid phone number or OTP\", \"responseCode\" : 400 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"message\" : \"Invalid phone number or OTP\", \"responseCode\" : 400 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * POST /admin/verify-otp : Verify OTP for admin registration
     * Verify the OTP sent to admin phone number. On successful verification, JWT token is returned. Status remains PENDING until SUPER_ADMIN approval.
     *
     * @param adminVerifyOtpPostRequest  (required)
     * @return OTP verified successfully (status code 200)
     *         or Invalid OTP or input (status code 400)
     *         or Server error (status code 500)
     * @see AdminApi#adminVerifyOtpPost
     */
    default ResponseEntity<UnifiedApiResponseWithToken> adminVerifyOtpPost(AdminVerifyOtpPostRequest adminVerifyOtpPostRequest) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"role\" : \"ADMIN\", \"name\" : \"John Doe\", \"jwtToken\" : \"eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...\", \"id\" : 1, \"phoneNo\" : \"9876543210\", \"status\" : \"PENDING\" }, \"message\" : \"OTP verified successfully\", \"responseCode\" : 200 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"message\" : \"Invalid phone number or OTP\", \"responseCode\" : 400 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"message\" : \"Invalid phone number or OTP\", \"responseCode\" : 400 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
