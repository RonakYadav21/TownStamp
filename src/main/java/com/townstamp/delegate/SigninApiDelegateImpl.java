//package com.townstamp.delegate;
//
//import com.townstamp.APIs.Authentication.SigninApiDelegate;
//import com.townstamp.entity.Signup;
//import com.townstamp.entityDTO.SigninData;
//import com.townstamp.entityDTO.UnifiedApiResponse;
//import com.townstamp.entityDTO.ErrorResponse;
//import com.townstamp.security.JwtUtil;
//import com.townstamp.repository.signupRepository;
//
//import com.townstamp.service.OtpService;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//
//import java.util.Optional;
//
//@Service
//public class SigninApiDelegateImpl implements SigninApiDelegate {
//
//    private final signupRepository userRepository;
//    private final OtpService otpService;
//
//    public SigninApiDelegateImpl(signupRepository userRepository,OtpService otpService) {
//        this.userRepository = userRepository;
//        this.otpService = otpService;
//    }
//
//    @Override
//    public ResponseEntity<UnifiedApiResponse> signin(String mobileNumber, String xTenantID) {
//
//        Optional<Signup> userOpt = userRepository.findByMobileNumber(mobileNumber);
//
//        UnifiedApiResponse response = new UnifiedApiResponse();
//
//        if (userOpt.isEmpty()) {
//            // User not found
//            ErrorResponse error = new ErrorResponse();
//            error.setError("User not found!");
//            error.setHttpResponse("BAD_REQUEST");
//            error.setResponseCode(400);
//
//            response.setMeta(error);
//            response.setData(null);
//
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
//        }
//        String otpToken = otpService.generateOtp(mobileNumber);
//        Signup user = userOpt.get();
//        // Wrap OTP in SigninData DTO
//        SigninData signinData = new SigninData()
//                .userId(null)   // no user yet for signin OTP
//                .token(otpToken); // send OTP as token (you can also add a separate field)
//
//
//        // Wrap in UnifiedApiResponse
//        ErrorResponse successMeta = new ErrorResponse();
//        successMeta.setError("SUCCESS");
//        successMeta.setHttpResponse("OK");
//        successMeta.setResponseCode(200);
//
//        response.setMeta(successMeta);
//        response.setData(signinData);
//
//        return ResponseEntity.ok(response);
//    }
//}
