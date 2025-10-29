package com.townstamp.delegate;


import com.townstamp.APIs.userApproval.UsersStatusApiDelegate;
import com.townstamp.entityDTO.PendingUserDTO;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.UserIdentityResponseDTO;
import com.townstamp.service.UserApprovalService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsersStatusApiDelegateImpl implements UsersStatusApiDelegate {

    private final UserApprovalService userApprovalService;

    /**
     * ✅ GET /usersStatus/pending
     * Fetch all users with PENDING verification status
     * (tenant context automatically set by TenantFilter)
     */
    @Override
    public ResponseEntity<UnifiedApiResponse> getPendingUsers(String xTenantID) {
        List<PendingUserDTO> pendingUsers = userApprovalService.getPendingUsers();

        UnifiedApiResponse response = new UnifiedApiResponse()
                .meta(null)
                .data(pendingUsers);

        return ResponseEntity.ok(response);
    }

    /**
     * ✅ PUT /usersStatus/{userId}/approve
     * Approve a specific user within the current tenant
     */
    @Override
    public ResponseEntity<UnifiedApiResponse> approveUser(String xTenantID, Long userId) {
        userApprovalService.approveUser(userId);

        UnifiedApiResponse response = new UnifiedApiResponse()
                .meta(null)
                .data("User approved successfully");

        return ResponseEntity.ok(response);
    }
}
