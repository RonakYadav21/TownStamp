//package com.townstamp.delegate;
//
//import com.townstamp.APIs.AdminRegistration.AdminApiDelegate;
//import com.townstamp.entity.Admin;
//import com.townstamp.entityDTO.AdminRegisterPostRequest;
//import com.townstamp.entityDTO.AdminVerifyOtpPostRequest;
//import com.townstamp.entityDTO.AdminResponseDto;
//import com.townstamp.entityDTO.AdminResponseDtoWithToken;
//import com.townstamp.entityDTO.ErrorResponse;
//import com.townstamp.entityDTO.UnifiedApiResponse;
//import com.townstamp.enums.AdminRole;
//import com.townstamp.enums.AdminStatus;
//import com.townstamp.repository.AdminRepository;
//import com.townstamp.security.JwtUtil;
//import com.townstamp.service.OtpService;
//import lombok.RequiredArgsConstructor;
//import org.modelmapper.ModelMapper;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class AdminApiDelegateImpl implements AdminApiDelegate {
//
//    private final AdminRepository adminRepository;
//    private final OtpService otpService;
//    private final ModelMapper modelMapper;
//    private final JwtUtil jwtUtil;
//
//    @Override
//    public ResponseEntity<UnifiedApiResponse> adminRegisterPost(AdminRegisterPostRequest request) {
//        // 1. Check if admin exists
//        Admin admin = adminRepository.findByPhoneNo(request.getPhoneNo()).orElse(null);
//
//        if (admin == null) {
//            // 2. Create new admin if not exists
//            AdminRole role = AdminRole.valueOf(request.getRole().name());
//            admin = Admin.builder()
//                    .name(request.getName())
//                    .phoneNo(request.getPhoneNo())
//                    .role(role)
//                    .status(AdminStatus.PENDING)
//                    .build();
//            adminRepository.save(admin);
//        }
//
//        // 3. Generate/resend OTP
//        otpService.generateOtp(admin.getPhoneNo());
//
//        // 4. Map entity to DTO
//        AdminResponseDto dto = modelMapper.map(admin, AdminResponseDto.class);
//
//        // 5. Build response
//        UnifiedApiResponse response = new UnifiedApiResponse()
//                .data(dto)
//                .meta(new ErrorResponse()
//                        .responseCode(201)
//                        .error("OTP sent successfully")
//                        .httpResponse("CREATED")
//                );
//
//        return ResponseEntity.status(HttpStatus.CREATED).body(response);
//    }
//
//    @Override
//    public ResponseEntity adminVerifyOtpPost(AdminVerifyOtpPostRequest request) {
//        // 1. Retrieve admin
//        Admin admin = adminRepository.findByPhoneNo(request.getPhoneNo()).orElse(null);
//
//        if (admin == null) {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                    .body(new UnifiedApiResponse()
//                            .meta(new ErrorResponse()
//                                    .responseCode(400)
//                                    .error("Admin not found")
//                                    .httpResponse("BAD_REQUEST")
//                            )
//                    );
//        }
//
//        // 2. Validate OTP
//        boolean validOtp = otpService.validateOtp(admin.getPhoneNo(), request.getOtp());
//        if (!validOtp) {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                    .body(new UnifiedApiResponse()
//                            .meta(new ErrorResponse()
//                                    .responseCode(400)
//                                    .error("Invalid OTP or OTP expired")
//                                    .httpResponse("BAD_REQUEST")
//                            )
//                    );
//        }
//
//        // 3. Generate JWT token regardless of PENDING status
//        String token = jwtUtil.generateToken(admin.getPhoneNo());
//
//        // 4. Map entity to DTO with token
//        AdminResponseDtoWithToken dto = modelMapper.map(admin, AdminResponseDtoWithToken.class);
//        dto.setJwtToken(token);
//
//        // 5. Clear OTP
//        otpService.clearOtp(admin.getPhoneNo());
//
//        // 6. Build success response
//        UnifiedApiResponse response = new UnifiedApiResponse()
//                .data(dto)
//                .meta(new ErrorResponse()
//                        .responseCode(200)
//                        .error("OTP verified successfully")
//                        .httpResponse("OK")
//                );
//
//        return ResponseEntity.ok(response);
//    }
//}
