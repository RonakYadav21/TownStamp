package com.townstamp.delegate;

import com.townstamp.APIs.Admin_StatusPending.AdminStatusApiDelegate;
import com.townstamp.entity.Admin;
import com.townstamp.entityDTO.AdminResponseDto;
import com.townstamp.entityDTO.AdminStatusUpdateRequest;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.UnifiedPendingAdminsResponse;
import com.townstamp.enums.AdminStatus;
import com.townstamp.repository.AdminRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminStatusApiDelegateImpl implements AdminStatusApiDelegate {

    private final AdminRepository adminRepository;
    private final ModelMapper modelMapper;

    /**
     * ✅ Fetch all admins with PENDING status
     */
    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UnifiedPendingAdminsResponse> adminStatusPendingGet() {
        try {
            List<Admin> pendingAdmins = adminRepository.findByStatus(AdminStatus.PENDING);

            // Map Admin entity → AdminResponseDto including ID
            List<AdminResponseDto> dtoList = pendingAdmins.stream()
                    .map(admin -> {
                        AdminResponseDto dto = modelMapper.map(admin, AdminResponseDto.class);
                        dto.setId(admin.getId());
                        return dto;
                    })
                    .collect(Collectors.toList());

            UnifiedPendingAdminsResponse response = new UnifiedPendingAdminsResponse();
            response.setResponseCode(HttpStatus.OK.value());
            response.setMessage("List of pending admins retrieved successfully");
            response.setData(dtoList);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            UnifiedPendingAdminsResponse response = new UnifiedPendingAdminsResponse();
            response.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
            response.setMessage("Internal server error: " + e.getMessage());
            response.setData(null);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * ✅ Update the status of a PENDING admin (PATCH)
     */
    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UnifiedApiResponse> adminStatusAdminIdStatusPatch(
            Long adminId, AdminStatusUpdateRequest request) {

        try {
            Optional<Admin> adminOpt = adminRepository.findById(adminId);

            if (adminOpt.isEmpty()) {
                ErrorResponse meta = new ErrorResponse();
                meta.setError("Admin not found");
                meta.setResponseCode(HttpStatus.NOT_FOUND.value());

                UnifiedApiResponse response = new UnifiedApiResponse();
                response.setMeta(meta);
                response.setData(null);

                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }

            Admin admin = adminOpt.get();

            // Validate the requested status
            if (request.getStatus() == null ||
                    (!request.getStatus().toString().equalsIgnoreCase("ACCEPTED") &&
                     !request.getStatus().toString().equalsIgnoreCase("REJECTED"))) {

                ErrorResponse meta = new ErrorResponse();
                meta.setError("Invalid status value. Must be ACCEPTED or REJECTED");
                meta.setResponseCode(HttpStatus.BAD_REQUEST.value());

                UnifiedApiResponse response = new UnifiedApiResponse();
                response.setMeta(meta);
                response.setData(null);

                return ResponseEntity.badRequest().body(response);
            }

            // ✅ Update the admin status
            admin.setStatus(AdminStatus.valueOf(request.getStatus().toString().toUpperCase()));
            adminRepository.save(admin);

            // Map entity to DTO including ID
            AdminResponseDto dto = modelMapper.map(admin, AdminResponseDto.class);
            dto.setId(admin.getId());

            ErrorResponse meta = new ErrorResponse();
            meta.setError("Admin status updated successfully");
            meta.setResponseCode(HttpStatus.OK.value());

            UnifiedApiResponse response = new UnifiedApiResponse();
            response.setMeta(meta);
            response.setData(dto);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            ErrorResponse meta = new ErrorResponse();
            meta.setError("Internal server error: " + e.getMessage());
            meta.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());

            UnifiedApiResponse response = new UnifiedApiResponse();
            response.setMeta(meta);
            response.setData(null);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
