package com.townstamp.delegate;

import com.townstamp.APIs.follow.SuggestionsApiDelegate;
import com.townstamp.entity.Signup;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.repository.signupRepository;
import com.townstamp.service.FollowService;
import com.townstamp.util.LoggedInUserUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SuggestionsApiDelegateImpl implements SuggestionsApiDelegate {

    private final FollowService followService;
    private final signupRepository signupRepository;
    private final LoggedInUserUtil loggedInUserUtil;

    public SuggestionsApiDelegateImpl(FollowService followService,
                                      signupRepository signupRepository,
                                      LoggedInUserUtil loggedInUserUtil) {
        this.followService = followService;
        this.signupRepository = signupRepository;
        this.loggedInUserUtil = loggedInUserUtil;
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> suggestionsGet(String xTenantID) {
        UnifiedApiResponse unifiedResponse = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse();

        try {
            // ✅ 1️⃣ Get currently logged-in user
            Signup currentUser = loggedInUserUtil.getCurrentUser();
            if (currentUser == null) {
                meta.setError("Unauthorized: please log in first");
                meta.setHttpResponse(HttpStatus.UNAUTHORIZED.getReasonPhrase());
                meta.setResponseCode(HttpStatus.UNAUTHORIZED.value());

                unifiedResponse.setMeta(meta);
                unifiedResponse.setData(null);

                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(unifiedResponse);
            }

            // ✅ 2️⃣ Get all users current user is following
            List<Signup> followingUsers = followService.getFollowing(currentUser.getId())
                    .stream()
                    .map(f -> f.getFollowing())
                    .collect(Collectors.toList());

            // ✅ 3️⃣ Suggest users: exclude self + already-followed
            List<Signup> suggestedUsers = signupRepository.findAll().stream()
                    .filter(user -> !user.getId().equals(currentUser.getId()))
                    .filter(user -> !followingUsers.contains(user))
                    .limit(10)
                    .collect(Collectors.toList());

            // ✅ 4️⃣ Build success response
            meta.setError(null);
            meta.setHttpResponse("Suggested users fetched successfully");
            meta.setResponseCode(HttpStatus.OK.value());

            unifiedResponse.setMeta(meta);
            unifiedResponse.setData(suggestedUsers);

            return ResponseEntity.ok(unifiedResponse);

        } catch (Exception ex) {
            // ✅ 5️⃣ Handle unexpected errors gracefully
            meta.setError("Internal Server Error: " + ex.getMessage());
            meta.setHttpResponse(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
            meta.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());

            unifiedResponse.setMeta(meta);
            unifiedResponse.setData(null);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(unifiedResponse);
        }
    }
}
