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

    @Override
    public ResponseEntity<UnifiedApiResponse> userprofileCreatePost(String xTenantID,
                                                                    Long userId,
                                                                    UserProfileDto userProfileDto) {
        try {
            UserProfileDto created = userProfileService.createUser(userId, userProfileDto);

            if (created == null) {
                ErrorResponse error = new ErrorResponse();
                error.setError("UserId not found in signup table");
                error.setResponseCode(HttpStatus.BAD_REQUEST.value());
                error.setHttpResponse(HttpStatus.BAD_REQUEST.name());

                UnifiedApiResponse response = new UnifiedApiResponse();
                response.setMeta(error);
                response.setData(null);

                return ResponseEntity.badRequest().body(response);
            }
            ErrorResponse successMeta = new ErrorResponse(); // reuse ErrorResponse for meta info
            successMeta.setError(null); // no error
            successMeta.setResponseCode(HttpStatus.CREATED.value()); // 201
            successMeta.setHttpResponse(HttpStatus.CREATED.name());
            UnifiedApiResponse response = new UnifiedApiResponse();
            response.setMeta(successMeta);
            response.setData(created);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            ErrorResponse error = new ErrorResponse();
            error.setError("Internal server error: " + e.getMessage());
            error.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
            error.setHttpResponse(HttpStatus.INTERNAL_SERVER_ERROR.name());

            UnifiedApiResponse response = new UnifiedApiResponse();
            response.setMeta(error);
            response.setData(null);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> userprofileUserIdGet(String xTenantID,
                                                                   Long userId) {
        try {
            UserProfileDto dto = userProfileService.getUserByUserId(userId);

            if (dto == null) {
                ErrorResponse error = new ErrorResponse();
                error.setError("User profile not found");
                error.setResponseCode(HttpStatus.NOT_FOUND.value());
                error.setHttpResponse(HttpStatus.NOT_FOUND.name());

                UnifiedApiResponse response = new UnifiedApiResponse();
                response.setMeta(error);
                response.setData(null);

                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }

            UnifiedApiResponse response = new UnifiedApiResponse();
            response.setMeta(null);
            response.setData(dto);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            ErrorResponse error = new ErrorResponse();
            error.setError("Internal server error: " + e.getMessage());
            error.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
            error.setHttpResponse(HttpStatus.INTERNAL_SERVER_ERROR.name());

            UnifiedApiResponse response = new UnifiedApiResponse();
            response.setMeta(error);
            response.setData(null);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    @Override
    public ResponseEntity<UnifiedApiResponse> userprofileUserIdPut(String xTenantID,
                                                                   Long userId,
                                                                   UserProfileDto userProfileDto) {
        try {
            UserProfileDto updated = userProfileService.updateUser(userId, userProfileDto);

            if (updated == null) {
                ErrorResponse error = new ErrorResponse();
                error.setError("User profile not found");
                error.setResponseCode(HttpStatus.NOT_FOUND.value());
                error.setHttpResponse(HttpStatus.NOT_FOUND.name());

                UnifiedApiResponse response = new UnifiedApiResponse();
                response.setMeta(error);
                response.setData(null);

                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }

            UnifiedApiResponse response = new UnifiedApiResponse();
            response.setMeta(null);
            response.setData(updated);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            ErrorResponse error = new ErrorResponse();
            error.setError("Internal server error: " + e.getMessage());
            error.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
            error.setHttpResponse(HttpStatus.INTERNAL_SERVER_ERROR.name());

            UnifiedApiResponse response = new UnifiedApiResponse();
            response.setMeta(error);
            response.setData(null);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

//    @Override
//    public ResponseEntity<UnifiedApiResponse> userprofileUserIdDelete(String xTenantID,
//                                                                      Long userId) {
//        try {
//            boolean deleted = userProfileService.deleteUser(userId);
//
//            if (!deleted) {
//                ErrorResponse error = new ErrorResponse();
//                error.setError("User profile not found");
//                error.setResponseCode(HttpStatus.NOT_FOUND.value());
//                error.setHttpResponse(HttpStatus.NOT_FOUND.name());
//
//                UnifiedApiResponse response = new UnifiedApiResponse();
//                response.setMeta(error);
//                response.setData(null);
//
//                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
//            }
//
//            return ResponseEntity.noContent().build();
//
//        } catch (Exception e) {
//            ErrorResponse error = new ErrorResponse();
//            error.setError("Internal server error: " + e.getMessage());
//            error.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
//            error.setHttpResponse(HttpStatus.INTERNAL_SERVER_ERROR.name());
//
//            UnifiedApiResponse response = new UnifiedApiResponse();
//            response.setMeta(error);
//            response.setData(null);
//
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
//        }
//    }
}


