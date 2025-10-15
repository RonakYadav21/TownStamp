package com.townstamp.delegate;

import com.townstamp.APIs.UserIdentity.UserIdentityApiDelegate;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.service.UserIdentityService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UserIdentityApiDelegateImpl implements UserIdentityApiDelegate {
      @Autowired
    private  UserIdentityService userIdentityService ;

    @Override
    public ResponseEntity<UnifiedApiResponse> uploadUserIdentity(
            String xTenantID,
            Long userId,
            MultipartFile aadharFile,
            MultipartFile faceImageFile,
            MultipartFile voiceRecordingFile) {

        try {
            // ✅ Call your service layer to handle upload logic (e.g., Cloudinary or S3)
            UnifiedApiResponse response = userIdentityService.uploadUserIdentityFiles(
                    xTenantID,
                    userId,
                    aadharFile,
                    faceImageFile,
                    voiceRecordingFile
            );

            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException e) {
            // 🟥 Bad request handling
            ErrorResponse error = new ErrorResponse();
            error.setError(e.getMessage());
            error.setResponseCode(HttpStatus.BAD_REQUEST.value());
            error.setHttpResponse(HttpStatus.BAD_REQUEST.name());

            UnifiedApiResponse response = new UnifiedApiResponse();
            response.setMeta(error);
            response.setData(null);

            return ResponseEntity.badRequest().body(response);

        } catch (Exception e) {
            // 🟥 Internal server error handling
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
}
