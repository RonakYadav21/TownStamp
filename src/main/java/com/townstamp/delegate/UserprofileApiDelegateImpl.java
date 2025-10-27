package com.townstamp.delegate;

import com.townstamp.APIs.UserProfile.UserprofileApiDelegate;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.UserProfileDto;
import com.townstamp.service.UserProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Service
public class UserprofileApiDelegateImpl implements UserprofileApiDelegate {

    @Autowired
    private UserProfileService userProfileService;

    // Utility method to build meta info
    private ErrorResponse buildMeta(String error, HttpStatus status) {
        ErrorResponse meta = new ErrorResponse();
        meta.setError(error);
        meta.setResponseCode(status.value());
        meta.setHttpResponse(status.name());
        return meta;
    }

    // Utility method to build final response
    private ResponseEntity<UnifiedApiResponse> buildResponse(Object data, HttpStatus status, String message) {
        UnifiedApiResponse response = new UnifiedApiResponse();
        response.setMeta(buildMeta(message, status));
        response.setData(data);
        return ResponseEntity.status(status).body(response);
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> userprofileCreatePost(String xTenantID,
                                                                    Long userId,
                                                                    UserProfileDto userProfileDto) {

        UserProfileDto created = userProfileService.createUser(userId, userProfileDto);

        if (created == null) {
            return buildResponse(null, HttpStatus.BAD_REQUEST, "UserId not found in signup table");
        }

        // Always include meta info, even for successful response
        return buildResponse(created, HttpStatus.CREATED, "User profile created successfully");
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> userprofileUserIdGet(String xTenantID,
                                                                   Long userId) {

        UserProfileDto dto = userProfileService.getUserByUserId(userId);

        if (dto == null) {
            return buildResponse(null, HttpStatus.NOT_FOUND, "User profile not found");
        }

        return buildResponse(dto, HttpStatus.OK, "User profile retrieved successfully");
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> userprofileUserIdPut(String xTenantID,
                                                                   Long userId,
                                                                   UserProfileDto userProfileDto) {

        UserProfileDto updated = userProfileService.updateUser(userId, userProfileDto);

        if (updated == null) {
            return buildResponse(null, HttpStatus.NOT_FOUND, "User profile not found");
        }

        return buildResponse(updated, HttpStatus.OK, "User profile updated successfully");
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> userprofileUserIdPhotosPost(String xTenantID, Integer userId, MultipartFile profilePhoto, MultipartFile backgroundPhoto) {
        UnifiedApiResponse resp = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse();

        try {
            // (Optional) authorization: ensure logged in user equals userId or has rights
            // Long currentId = loggedInUserUtil.getCurrentUserId();
            // if (!currentId.equals(userId)) throw new AccessDeniedException(...);

            Map<String, String> saved = userProfileService.uploadAndSaveUserPhotos(userId, profilePhoto, backgroundPhoto);

            meta.setError(null);
            meta.setResponseCode(200);
            meta.setHttpResponse("OK");
            resp.setMeta(meta);
            resp.setData(saved);

            return ResponseEntity.ok(resp);
        } catch (RuntimeException e) {
            meta.setError(e.getMessage());
            meta.setResponseCode(404);
            meta.setHttpResponse("NOT_FOUND");
            resp.setMeta(meta);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resp);
        } catch (Exception e) {
            meta.setError("Failed to upload: " + e.getMessage());
            meta.setResponseCode(500);
            meta.setHttpResponse("INTERNAL_SERVER_ERROR");
            resp.setMeta(meta);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(resp);
        }
    }
//    @Override
//    public ResponseEntity<UnifiedApiResponse> userprofileUserIdDelete(String xTenantID,
//                                                                      Long userId) {
//
//        boolean deleted = userProfileService.deleteUser(userId);
//
//        if (!deleted) {
//            return buildResponse(null, HttpStatus.NOT_FOUND, "User profile not found");
//        }
//
//        return buildResponse(null, HttpStatus.NO_CONTENT, "User profile deleted successfully");
//    }
}
