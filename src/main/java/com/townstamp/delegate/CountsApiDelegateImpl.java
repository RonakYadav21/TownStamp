package com.townstamp.delegate;


import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.FollowCountDTO;
import com.townstamp.APIs.follow.CountsApiDelegate;
import com.townstamp.entity.Signup;
import com.townstamp.repository.signupRepository;
import com.townstamp.repository.FollowRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CountsApiDelegateImpl implements CountsApiDelegate {

    private final signupRepository signupRepository;
    private final FollowRepository followRepository;

    @Override
    public ResponseEntity<UnifiedApiResponse> countsUserIdGet(Long userId, String xTenantID) {
        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse();

        try {
            // ✅ 1️⃣ Find user in tenant schema (TenantFilter already sets tenant context)
            Optional<Signup> userOpt = signupRepository.findById(userId);
            if (userOpt.isEmpty()) {
                meta
                    .error("User not found")
                    .responseCode(HttpStatus.NOT_FOUND.value())
                    .httpResponse(HttpStatus.NOT_FOUND);
                response.setMeta(meta);
                response.setData(null);
                return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
            }

            Signup user = userOpt.get();

            // ✅ 2️⃣ Count followers & following
            int followersCount = followRepository.countByFollowing(user);
            int followingCount = followRepository.countByFollower(user);

            // ✅ 3️⃣ Prepare response DTO
            FollowCountDTO countDTO = new FollowCountDTO();
            countDTO.setFollowersCount(followersCount);
            countDTO.setFollowingCount(followingCount);

            // ✅ 4️⃣ Build success meta
            meta
                .error("SUCCESS")
                .responseCode(HttpStatus.OK.value())
                .httpResponse(HttpStatus.OK);

            response.setMeta(meta);
            response.setData(countDTO);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            // ✅ 5️⃣ Handle unexpected server errors
            meta
                .error("Internal Server Error: " + e.getMessage())
                .responseCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .httpResponse(HttpStatus.INTERNAL_SERVER_ERROR);
            response.setMeta(meta);
            response.setData(null);

            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
