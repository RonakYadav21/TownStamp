//package com.townstamp.delegate;
//
//import com.townstamp.APIs.Admin_StatusPending.AdminStatusApiDelegate;
//import com.townstamp.entity.Admin;
//import com.townstamp.entityDTO.AdminResponseDto;
//import com.townstamp.entityDTO.AdminStatusUpdateRequest;
//import com.townstamp.entityDTO.ErrorResponse;
//import com.townstamp.entityDTO.UnifiedApiResponse;
//import com.townstamp.entityDTO.UnifiedPendingAdminsResponse;
//import com.townstamp.enums.AdminStatus;
//import com.townstamp.repository.AdminRepository;
//import lombok.RequiredArgsConstructor;
//import org.modelmapper.ModelMapper;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//import java.util.stream.Collectors;
//
//@Service
//@RequiredArgsConstructor
//public class AdminStatusApiDelegateImpl implements AdminStatusApiDelegate {
//
//    private final AdminRepository adminRepository;
//    private final ModelMapper modelMapper;
//
//    /**
//     * Fetch all admins with PENDING status
//     */
//    @Override
//    public ResponseEntity<UnifiedPendingAdminsResponse> adminStatusPendingGet() {
//        try {
//            List<Admin> pendingAdmins = adminRepository.findByStatus(AdminStatus.PENDING);
//
//            // Map Admin entity -> AdminResponseDto including id
//            List<AdminResponseDto> dtoList = pendingAdmins.stream()
//                    .map(admin -> {
//                        AdminResponseDto dto = modelMapper.map(admin, AdminResponseDto.class);
//                        dto.setId(admin.getId()); // ensure id is mapped
//                        return dto;
//                    })
//                    .collect(Collectors.toList());
//
//            UnifiedPendingAdminsResponse response = new UnifiedPendingAdminsResponse();
//            response.setData(dtoList);
//            response.setMessage("List of pending admins retrieved successfully");
//            response.setResponseCode(200);
//
//            return ResponseEntity.ok(response);
//
//        } catch (Exception e) {
//            UnifiedPendingAdminsResponse response = new UnifiedPendingAdminsResponse();
//            response.setData(null);
//            response.setMessage("Internal server error");
//            response.setResponseCode(500);
//
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
//        }
//    }
//
//    /**
//     * Update the status of a PENDING admin
//     */
//    @Override
//    public ResponseEntity<UnifiedApiResponse> adminStatusAdminIdStatusPut(Long adminId,
//                                                                         AdminStatusUpdateRequest request) {
//        try {
//            Optional<Admin> adminOpt = adminRepository.findById(adminId);
//
//            if (adminOpt.isEmpty()) {
//                ErrorResponse error = new ErrorResponse();
//                error.setError("Admin not found");
//                error.setResponseCode(404);
//
//                UnifiedApiResponse response = new UnifiedApiResponse();
//                response.setMeta(error);
//
//                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
//            }
//
//            Admin admin = adminOpt.get();
//
//            // Validate status
//            if (request.getStatus() == null ||
//                (!request.getStatus().toString().equals("ACCEPTED") && !request.getStatus().toString().equals("REJECTED"))) {
//                ErrorResponse error = new ErrorResponse();
//                error.setError("Invalid status value. Must be ACCEPTED or REJECTED");
//                error.setResponseCode(400);
//
//                UnifiedApiResponse response = new UnifiedApiResponse();
//                response.setMeta(error);
//
//                return ResponseEntity.badRequest().body(response);
//            }
//
//            // Update admin status
//            admin.setStatus(AdminStatus.valueOf(request.getStatus().toString()));
//            adminRepository.save(admin);
//
//            // Map entity to DTO including id
//            AdminResponseDto dto = modelMapper.map(admin, AdminResponseDto.class);
//            dto.setId(admin.getId()); // ensure id is included
//
//            UnifiedApiResponse response = new UnifiedApiResponse();
//            response.setData(dto);
//
//            return ResponseEntity.ok(response);
//
//        } catch (Exception e) {
//            ErrorResponse error = new ErrorResponse();
//            error.setError("Internal server error");
//            error.setResponseCode(500);
//
//            UnifiedApiResponse response = new UnifiedApiResponse();
//            response.setMeta(error);
//
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
//        }
//    }
//}
