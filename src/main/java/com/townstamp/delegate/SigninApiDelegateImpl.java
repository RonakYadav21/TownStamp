package com.townstamp.delegate;

import com.townstamp.APIs.Authentication.SigninApiDelegate;
import com.townstamp.config.multitenancy.TenantContext;
import com.townstamp.entity.Admin;
import com.townstamp.entity.signup;
import com.townstamp.entityDTO.SigninData;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.enums.Status;
import com.townstamp.repository.AdminRepository;
import com.townstamp.repository.signupRepository;
import com.townstamp.security.JwtUtil;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SigninApiDelegateImpl implements SigninApiDelegate {

    private final signupRepository userRepository;
    private final AdminRepository adminRepository;
    private final JwtUtil jwtUtil;

    public SigninApiDelegateImpl(signupRepository userRepository,
                                 AdminRepository adminRepository,
                                 JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.adminRepository = adminRepository;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> signin(String mobileNumber, String xTenantID) {

        UnifiedApiResponse response = new UnifiedApiResponse();
        SigninData signinData = new SigninData();

        if (xTenantID == null || xTenantID.isBlank()) {
            // Admin login from public schema
            Optional<Admin> adminOpt = adminRepository.findByPhoneNo(mobileNumber);

            if (adminOpt.isEmpty()) {
                ErrorResponse error = new ErrorResponse();
                error.setError("Admin not found!");
                error.setHttpResponse("BAD_REQUEST");
                error.setResponseCode(400);

                response.setMeta(error);
                response.setData(null);
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }

            Admin admin = adminOpt.get();

            // Check if admin is approved
            if (admin.getStatus() != Status.ACCEPTED) {
                ErrorResponse error = new ErrorResponse();
                error.setError("Admin not approved yet!");
                error.setHttpResponse("FORBIDDEN");
                error.setResponseCode(403);

                response.setMeta(error);
                response.setData(null);
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
            }

            // Generate JWT token
            String token = jwtUtil.generateToken(admin.getPhoneNo());
            signinData.setUserId(admin.getId().intValue());
            signinData.setToken(token);

        } else {
            // User login with tenant
            TenantContext.setTenant("schema_" + xTenantID.toLowerCase());

            Optional<signup> userOpt = userRepository.findByMobileNumber(mobileNumber);

            if (userOpt.isEmpty()) {
                ErrorResponse error = new ErrorResponse();
                error.setError("User not found!");
                error.setHttpResponse("BAD_REQUEST");
                error.setResponseCode(400);

                response.setMeta(error);
                response.setData(null);
                TenantContext.clear();
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }

            signup user = userOpt.get();
            String token = jwtUtil.generateToken(user.getMobileNumber());

            signinData.setUserId(user.getId().intValue());
            signinData.setToken(token);

            TenantContext.clear();
        }

        // Success response
        ErrorResponse successMeta = new ErrorResponse();
        successMeta.setError("SUCCESS");
        successMeta.setHttpResponse("OK");
        successMeta.setResponseCode(200);

        response.setMeta(successMeta);
        response.setData(signinData);

        return ResponseEntity.ok(response);
    }
}
