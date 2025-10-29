package com.townstamp.delegate;


import com.townstamp.APIs.follow.FollowingIdApiDelegate;
import com.townstamp.entity.Signup;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.exception.custom.UnauthorizedException;
import com.townstamp.service.FollowService;
import com.townstamp.util.LoggedInUserUtil;

import lombok.RequiredArgsConstructor;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FollowingIdApiDelegateImpl implements FollowingIdApiDelegate {

    private final FollowService followService;
    private final LoggedInUserUtil loggedInUserUtil;

    @Override
    public ResponseEntity<UnifiedApiResponse> followingIdPost(Long followingId, String xTenantID) {
        Signup currentUser = loggedInUserUtil.getCurrentUser();

        if (currentUser == null) {
            throw new UnauthorizedException("User not logged in");
        }

        String message = followService.followUser(currentUser.getId(), followingId);

        UnifiedApiResponse response = new UnifiedApiResponse()
                .meta(null)
                .data(Map.of("message", message));

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> followingIdDelete(Long followingId, String xTenantID) {
        Signup currentUser = loggedInUserUtil.getCurrentUser();

        if (currentUser == null) {
            throw new UnauthorizedException("User not logged in");
        }

        String message = followService.unfollowUser(currentUser.getId(), followingId);

        UnifiedApiResponse response = new UnifiedApiResponse()
                .meta(null)
                .data(Map.of("message", message));

        return ResponseEntity.ok(response);
    }
}
