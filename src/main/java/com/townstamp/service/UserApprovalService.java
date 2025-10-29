package com.townstamp.service;

import com.townstamp.entity.Signup;
import com.townstamp.entityDTO.PendingUserDTO;
import com.townstamp.enums.UserVerificationStatus;
import com.townstamp.exception.custom.ConflictException;
import com.townstamp.exception.custom.NotFoundException;
import com.townstamp.mapper.SignupMapper;
import com.townstamp.repository.signupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserApprovalService {

    private final signupRepository signupRepository;
    private final SignupMapper signupMapper;

    /**
     * ✅ Fetch users with pending verification status
     * Tenant is automatically determined by TenantFilter → TenantContext
     */
    public List<PendingUserDTO> getPendingUsers() {
        List<Signup> pendingUsers =
                signupRepository.findByVerificationStatus(UserVerificationStatus.PENDING);

        if (pendingUsers.isEmpty()) {
            throw new NotFoundException("No pending users found for current tenant");
        }

        return pendingUsers.stream()
                .map(signupMapper::toPendingUserDto)
                .toList();
    }

    /**
     * ✅ Approve a user by ID (tenant-aware automatically)
     */
    public void approveUser(Long userId) {
        Signup user = signupRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found with ID: " + userId));

        if (user.getVerificationStatus() == UserVerificationStatus.APPROVED) {
            throw new ConflictException("User is already approved");
        }

        user.setVerificationStatus(UserVerificationStatus.APPROVED);
        signupRepository.save(user);
    }
}
