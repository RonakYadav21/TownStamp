package com.townstamp.delegate;

import com.townstamp.APIs.Authentication.VerifyOtpApiDelegate;
import com.townstamp.entity.Signup;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.SigninData;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.repository.signupRepository;
import com.townstamp.security.JwtUtil;
import com.townstamp.service.OtpService;
import com.townstamp.entityDTO.VerifyOtpRequest;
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
    public ResponseEntity<UnifiedApiResponse> verifyOtp(String xTenantID, VerifyOtpRequest verifyOtpRequest) {
        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse();

        // Validate OTP
        boolean isValid = otpService.validateOtp(verifyOtpRequest.getMobileNumber(), verifyOtpRequest.getEnteredOtp());
        if (!isValid) {
            meta.setError("Invalid OTP. Try again!");
            meta.setHttpResponse("BAD_REQUEST");
            meta.setResponseCode(400);
            response.setMeta(meta);
            response.setData(null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        // Check if user already exists
        Optional<Signup> existingUserOpt = userRepository.findByMobileNumber(verifyOtpRequest.getMobileNumber());
        boolean isExistingUser = existingUserOpt.isPresent();

        // Create user if new
        Signup user = existingUserOpt.orElseGet(() -> {
            Signup newUser = new Signup();
            newUser.setMobileNumber(verifyOtpRequest.getMobileNumber());
            return userRepository.save(newUser);
        });

        // Generate JWT token
        String token = jwtUtil.generateToken(user.getMobileNumber());

        // Prepare response data
        SigninData data = new SigninData()
                .userId(Math.toIntExact(user.getId()))
                .token(token)
                .isExistingUser(isExistingUser);

        // Success response
        meta.setError("OTP verified successfully");
        meta.setHttpResponse("OK");
        meta.setResponseCode(200);

        response.setMeta(meta);
        response.setData(data);

        // Clear OTP after successful verification
        otpService.clearOtp(verifyOtpRequest.getMobileNumber());

        return ResponseEntity.ok(response);
    }

}
