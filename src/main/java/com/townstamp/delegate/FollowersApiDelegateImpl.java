package com.townstamp.delegate;


import com.townstamp.APIs.follow.FollowersApiDelegate;
import com.townstamp.entity.Follow;
import com.townstamp.entity.Signup;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.UserFollowInfoDTO;
import com.townstamp.repository.FollowRepository;
import com.townstamp.repository.signupRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementation of FollowersApiDelegate
 * Handles fetching followers list for a specific user.
 */
@Service
public class FollowersApiDelegateImpl implements FollowersApiDelegate {

    private final FollowRepository followRepository;
    private final signupRepository signupRepository;

    public FollowersApiDelegateImpl(FollowRepository followRepository, signupRepository signupRepository) {
        this.followRepository = followRepository;
        this.signupRepository = signupRepository;
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> followersUserIdGet(Long userId, String xTenantID) {

        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse();

        try {
            // ✅ 1️⃣ Validate if the user exists
            Optional<Signup> optionalUser = signupRepository.findById(userId);
            if (optionalUser.isEmpty()) {
                meta.setError("User not found");
                meta.setHttpResponse(HttpStatus.NOT_FOUND);
                meta.setResponseCode(HttpStatus.NOT_FOUND.value());
                response.setMeta(meta);
                response.setData(null);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }

            Signup user = optionalUser.get();

            // ✅ 2️⃣ Get all followers for the user
            List<Follow> followers = followRepository.findByFollowing(user);

            // ✅ 3️⃣ Map to OpenAPI-generated UserFollowInfoDTO
            List<UserFollowInfoDTO> followerDTOs = followers.stream().map(f -> {
                Signup follower = f.getFollower();
                UserFollowInfoDTO dto = new UserFollowInfoDTO();
                dto.setUserId(follower.getId());
//                dto.setName(follower.getName());
//                dto.setProfileImage(follower.getProfileImage());
                dto.setIsFollowing(true); // since they are followers, they follow this user
                return dto;
            }).collect(Collectors.toList());

            // ✅ 4️⃣ Set successful response
            meta.setError(null);
            meta.setHttpResponse(HttpStatus.OK);
            meta.setResponseCode(HttpStatus.OK.value());
            response.setMeta(meta);
            response.setData(followerDTOs);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            // ✅ Global fallback error handling
            meta.setError("Internal Server Error: " + e.getMessage());
            meta.setHttpResponse(HttpStatus.INTERNAL_SERVER_ERROR);
            meta.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
            response.setMeta(meta);
            response.setData(null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
