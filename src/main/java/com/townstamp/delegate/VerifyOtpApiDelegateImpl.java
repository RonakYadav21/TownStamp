package com.townstamp.delegate;

import com.townstamp.APIs.Authentication.VerifyOtpApiDelegate;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.SigninData;
import com.townstamp.entity.signup;
import com.townstamp.repository.signupRepository;
import com.townstamp.security.JwtUtil;
import com.townstamp.service.OtpService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class VerifyOtpApiDelegateImpl implements VerifyOtpApiDelegate {

    private final signupRepository userRepository;
    private final OtpService otpService;
    private final JwtUtil jwtUtil;

    public VerifyOtpApiDelegateImpl(signupRepository userRepository, OtpService otpService, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.otpService = otpService;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> verifyOtp(String mobileNumber, String enteredOtp, String xTenantID) {

        // Validate OTP
        boolean isValid = otpService.validateOtp(mobileNumber, enteredOtp);
        if (!isValid) {
            UnifiedApiResponse response = new UnifiedApiResponse();
            ErrorResponse meta = new ErrorResponse();
            meta.setError("Invalid OTP. Try again!");
            meta.setHttpResponse("BAD_REQUEST");
            meta.setResponseCode(400);
            response.setMeta(meta);
            response.setData(null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        // Check if user already exists, else create
        signup user = userRepository.findByMobileNumber(mobileNumber).orElseGet(() -> {
            signup newUser = new signup();
            newUser.setMobileNumber(mobileNumber);
//            newUser.setCity(request.getCity());
            // You can set additional fields here, e.g., tenantId
            return userRepository.save(newUser);
        });

        // Generate JWT token
        String token = jwtUtil.generateToken(user.getMobileNumber());

        // Build response data
        SigninData data = new SigninData()
                .userId(user.getId().intValue())
                .token(token);

        // Build unified response
        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse();
        meta.setError("OTP verified successfully");
        meta.setHttpResponse("OK");
        meta.setResponseCode(200);

        response.setMeta(meta);
        response.setData(data);

        // Clear OTP after successful verification
        otpService.clearOtp(mobileNumber);

        return ResponseEntity.ok(response);
    }
}
