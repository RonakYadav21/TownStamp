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
