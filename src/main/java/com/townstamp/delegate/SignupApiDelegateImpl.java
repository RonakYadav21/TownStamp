package com.townstamp.delegate;

import com.townstamp.APIs.Authentication.SignupApiDelegate;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entity.Signup;
import com.townstamp.repository.signupRepository;
import com.townstamp.service.OtpService;
import com.townstamp.entityDTO.SigninData;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.townstamp.entityDTO.AuthenticateRequest;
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
    public ResponseEntity<UnifiedApiResponse> signup(String xTenantID, AuthenticateRequest authenticateRequest) {
        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse();

        Optional<Signup> userOpt = userRepository.findByMobileNumber(authenticateRequest.getMobileNumber());

        // Generate OTP using OtpService
        String otpToken = otpService.generateOtp(authenticateRequest.getMobileNumber());

        SigninData data;

        if (userOpt.isPresent()) {
            // Existing user → Signin flow
            meta.setError("Existing user. OTP sent for login.");
            meta.setHttpResponse("OK");
            meta.setResponseCode(200);

            Signup user = userOpt.get();

            data = new SigninData()
                    .userId(Math.toIntExact(user.getId()))
                    .token(otpToken)
                    .isExistingUser(Boolean.TRUE);

        } else {
            // New user → Signup flow
            meta.setError("New user. OTP sent for registration.");
            meta.setHttpResponse("OK");
            meta.setResponseCode(200);

            data = new SigninData()
                    .userId(null)
                    .token(otpToken)
                    .isExistingUser(Boolean.FALSE);
        }

        response.setMeta(meta);
        response.setData(data);

        return ResponseEntity.ok(response);
    }

}
