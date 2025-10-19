package com.townstamp.delegate;

import com.townstamp.APIs.Authentication.SignupApiDelegate;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entity.Signup;
import com.townstamp.entityDTO.SigninData;
import com.townstamp.repository.signupRepository;
import com.townstamp.service.OtpService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SignupApiDelegateImpl implements SignupApiDelegate {

    private final signupRepository userRepository;
    private final OtpService otpService;

    public SignupApiDelegateImpl(signupRepository userRepository, OtpService otpService) {
        this.userRepository = userRepository;
        this.otpService = otpService;
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> signup(String mobileNumber, String xTenantID) {

        // Check if user already exists
        Optional<Signup> userOpt = userRepository.findByMobileNumber(mobileNumber);
        if (userOpt.isPresent()) {
            UnifiedApiResponse response = new UnifiedApiResponse();
            ErrorResponse meta = new ErrorResponse();
            meta.setError("Mobile number already registered!");
            meta.setHttpResponse("BAD_REQUEST");
            meta.setResponseCode(400);

            response.setMeta(meta);
            response.setData(null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        // Generate OTP using OtpService
        String otpToken = otpService.generateOtp(mobileNumber);

        // Wrap in UnifiedApiResponse
        SigninData data = new SigninData()
                .userId(null) // no user yet
                .token(otpToken); // send OTP as token (or separate field if you want)

        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse();
        meta.setError("OTP sent successfully");
        meta.setHttpResponse("OK");
        meta.setResponseCode(200);

        response.setMeta(meta);
        response.setData(data);

        return ResponseEntity.ok(response);
    }
}
