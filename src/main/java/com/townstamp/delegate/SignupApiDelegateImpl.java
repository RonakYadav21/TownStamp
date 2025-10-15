package com.townstamp.delegate;

import com.townstamp.APIs.Authentication.SignupApiDelegate;
import com.townstamp.entity.Admin;
import com.townstamp.entity.signup;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.enums.Role;
import com.townstamp.enums.Status;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.SigninData;
import com.townstamp.repository.AdminRepository;
import com.townstamp.repository.signupRepository;
import com.townstamp.service.OtpService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SignupApiDelegateImpl implements SignupApiDelegate {

    private final signupRepository userRepository;
    private final AdminRepository adminRepository;
    private final OtpService otpService;

    public SignupApiDelegateImpl(signupRepository userRepository,
                                 AdminRepository adminRepository,
                                 OtpService otpService) {
        this.userRepository = userRepository;
        this.adminRepository = adminRepository;
        this.otpService = otpService;
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> signup(String mobileNumber, String xTenantID) {

        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse();

        // User signup (with X-Tenant-ID)
        if (xTenantID != null && !xTenantID.isBlank()) {
            Optional<signup> userOpt = userRepository.findByMobileNumber(mobileNumber);
            if (userOpt.isPresent()) {
                meta.setError("Mobile number already registered!");
                meta.setHttpResponse("BAD_REQUEST");
                meta.setResponseCode(400);
                response.setMeta(meta);
                response.setData(null);
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }

            // Generate OTP for user
            String otpToken = otpService.generateOtp(mobileNumber);
            SigninData data = new SigninData().userId(null).token(otpToken);

            meta.setError("OTP sent successfully");
            meta.setHttpResponse("OK");
            meta.setResponseCode(200);
            response.setMeta(meta);
            response.setData(data);
            return ResponseEntity.ok(response);
        }

        // Admin signup (without X-Tenant-ID)
        if (adminRepository.existsByPhoneNo(mobileNumber)) {
            meta.setError("Admin already registered!");
            meta.setHttpResponse("BAD_REQUEST");
            meta.setResponseCode(400);
            response.setMeta(meta);
            response.setData(null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        // Generate OTP for admin, do NOT save admin yet
        String otpToken = otpService.generateOtp(mobileNumber);
        SigninData data = new SigninData().userId(null).token(otpToken); // admin id will be assigned after OTP verification

        meta.setError("OTP sent successfully. Complete verification to register admin.");
        meta.setHttpResponse("OK");
        meta.setResponseCode(200);
        response.setMeta(meta);
        response.setData(data);
        return ResponseEntity.ok(response);
    }
}
