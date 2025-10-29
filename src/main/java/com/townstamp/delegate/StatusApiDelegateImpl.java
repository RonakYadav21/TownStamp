package com.townstamp.delegate;

import com.townstamp.APIs.follow.StatusApiDelegate;
import com.townstamp.entity.Signup;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.service.FollowService;
import com.townstamp.util.LoggedInUserUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class StatusApiDelegateImpl implements StatusApiDelegate {

    private final FollowService followService;
    private final LoggedInUserUtil loggedInUserUtil;

    @Override
    public ResponseEntity<UnifiedApiResponse> statusUserIdGet(Long userId, String xTenantID) {
        try {
            // ✅ 1. Get current logged-in user
            Signup currentUser = loggedInUserUtil.getCurrentUser();
            if (currentUser == null) {
                ErrorResponse error = new ErrorResponse()
                        .error("Unauthorized: No logged-in user found")
                        .responseCode(HttpStatus.UNAUTHORIZED.value())
                        .httpResponse(HttpStatus.UNAUTHORIZED);
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new UnifiedApiResponse().meta(error).data(null));
            }

            Long followerId = currentUser.getId();
            Long followingId = userId;

            // ✅ 2. Check follow status
            boolean isFollowing = followService.isFollowing(followerId, followingId);

            // ✅ 3. Build success response
            UnifiedApiResponse response = new UnifiedApiResponse()
                    .meta(new ErrorResponse()
                            .error(null)
                            .responseCode(HttpStatus.OK.value())
                            .httpResponse(HttpStatus.OK))
                    .data(Map.of(
                            "followerId", followerId,
                            "followingId", followingId,
                            "isFollowing", isFollowing
                    ));

            return ResponseEntity.ok(response);

        } catch (Exception ex) {
            // ❌ Handle unexpected exceptions
            ErrorResponse error = new ErrorResponse()
                    .error("Internal Server Error: " + ex.getMessage())
                    .responseCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
                    .httpResponse(HttpStatus.INTERNAL_SERVER_ERROR);

            UnifiedApiResponse response = new UnifiedApiResponse()
                    .meta(error)
                    .data(null);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
