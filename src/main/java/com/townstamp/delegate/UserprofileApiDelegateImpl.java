package com.townstamp.delegate;

import com.townstamp.APIs.UserProfile.UserprofileApiDelegate;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.UserProfileDto;
import com.townstamp.service.UserProfileService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserprofileApiDelegateImpl implements UserprofileApiDelegate {

    private final UserProfileService userProfileService;

    public UserprofileApiDelegateImpl(UserProfileService userProfileService) {
        this.userProfileService = userProfileService;
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> userprofileCreatePost(String xTenantID, UserProfileDto userProfileDto) {
        UserProfileDto created = userProfileService.createUser(userProfileDto);

        UnifiedApiResponse response = new UnifiedApiResponse()
                .data(created)
                .meta(new ErrorResponse()
                        .error("Success")
                        .responseCode(200)
                        .httpResponse("OK"));

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<Void> userprofileIdDelete(String xTenantID, Long id) {
        boolean deleted = userProfileService.deleteUser(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> userprofileIdGet(String xTenantID, Long id) {
        UserProfileDto dto = userProfileService.getUserById(id);

        UnifiedApiResponse response = new UnifiedApiResponse();

        if (dto != null) {
            response
                    .data(dto)
                    .meta(new ErrorResponse()
                            .error("Success")
                            .responseCode(200)
                            .httpResponse("OK"));
            return ResponseEntity.ok(response);
        } else {
            response
                    .data(null)
                    .meta(new ErrorResponse()
                            .error("User profile not found")
                            .responseCode(404)
                            .httpResponse("NOT_FOUND"));
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> userprofileIdPut(String xTenantID, Long id, UserProfileDto userProfileDto) {
        UserProfileDto updated = userProfileService.updateUser(id, userProfileDto);

        UnifiedApiResponse response = new UnifiedApiResponse();

        if (updated != null) {
            response
                    .data(updated)
                    .meta(new ErrorResponse()
                            .error("Success")
                            .responseCode(200)
                            .httpResponse("OK"));
            return ResponseEntity.ok(response);
        } else {
            response
                    .data(null)
                    .meta(new ErrorResponse()
                            .error("User profile not found")
                            .responseCode(404)
                            .httpResponse("NOT_FOUND"));
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    // Optional: Get all users
    public ResponseEntity<UnifiedApiResponse> getAllUsers(String xTenantID) {
        List<UserProfileDto> users = userProfileService.getAllUsers();

        UnifiedApiResponse response = new UnifiedApiResponse()
                .data(users)
                .meta(new ErrorResponse()
                        .error("Success")
                        .responseCode(200)
                        .httpResponse("OK"));

        return ResponseEntity.ok(response);
    }
}
