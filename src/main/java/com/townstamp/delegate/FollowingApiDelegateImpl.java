package com.townstamp.delegate;

import com.townstamp.APIs.follow.FollowingApiDelegate;
import com.townstamp.entity.Follow;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.service.FollowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FollowingApiDelegateImpl implements FollowingApiDelegate {

    private final FollowService followService;

    @Override
    public ResponseEntity<UnifiedApiResponse> followingUserIdGet(Long userId, String xTenantID) {
        try {
            // ✅ Fetch all follow relationships where this user is the follower
            List<Follow> followingList = followService.getFollowing(userId);

            // ✅ Build a success response
            UnifiedApiResponse response = new UnifiedApiResponse()
                    .meta(null)
                    .data(followingList);

            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException ex) {
            // ⚠️ User not found or invalid input
            ErrorResponse error = new ErrorResponse()
                    .error(ex.getMessage())
                    .httpResponse(HttpStatus.BAD_REQUEST.name())
                    .responseCode(HttpStatus.BAD_REQUEST.value());

            UnifiedApiResponse response = new UnifiedApiResponse()
                    .meta(error)
                    .data(null);

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

        } catch (Exception ex) {
            // ⚠️ Unexpected error
            ErrorResponse error = new ErrorResponse()
                    .error("Error fetching following users: " + ex.getMessage())
                    .httpResponse(HttpStatus.INTERNAL_SERVER_ERROR.name())
                    .responseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());

            UnifiedApiResponse response = new UnifiedApiResponse()
                    .meta(error)
                    .data(null);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
