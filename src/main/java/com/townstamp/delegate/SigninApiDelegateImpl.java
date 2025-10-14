package com.townstamp.delegate;

import com.townstamp.APIs.Authentication.SigninApiDelegate;
import com.townstamp.entity.signup;
import com.townstamp.entityDTO.SigninData;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.security.JwtUtil;
import com.townstamp.repository.signupRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SigninApiDelegateImpl implements SigninApiDelegate {

    private final signupRepository userRepository;
    private final JwtUtil jwtUtil;

    public SigninApiDelegateImpl(signupRepository userRepository, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> signin(String mobileNumber, String xTenantID) {

        Optional<signup> userOpt = userRepository.findByMobileNumber(mobileNumber);

        UnifiedApiResponse response = new UnifiedApiResponse();

        if (userOpt.isEmpty()) {
            // User not found
            ErrorResponse error = new ErrorResponse();
            error.setError("User not found!");
            error.setHttpResponse("BAD_REQUEST");
            error.setResponseCode(400);

            response.setMeta(error);
            response.setData(null);

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        signup user = userOpt.get();

        // Generate JWT token
        String token = jwtUtil.generateToken(user.getMobileNumber());

        // Create SigninData DTO
        SigninData signinData = new SigninData()
                .userId(user.getId().intValue())
                .token(token);

        // Wrap in UnifiedApiResponse
        ErrorResponse successMeta = new ErrorResponse();
        successMeta.setError("SUCCESS");
        successMeta.setHttpResponse("OK");
        successMeta.setResponseCode(200);

        response.setMeta(successMeta);
        response.setData(signinData);

        return ResponseEntity.ok(response);
    }
}
