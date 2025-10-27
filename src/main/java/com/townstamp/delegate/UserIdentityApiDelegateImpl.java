package com.townstamp.delegate;

import com.townstamp.APIs.UserIdentity.UserIdentityApiDelegate;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UserIdentityResponseDTO;
import com.townstamp.entityDTO.UserIdentityResponseWrapper;
import com.townstamp.service.UserIdentityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UserIdentityApiDelegateImpl implements UserIdentityApiDelegate {

    @Autowired
    private UserIdentityService userIdentityService;

//    private void validateFileSize(MultipartFile file, String fileName) {
//        long maxFileSize = 5 * 1024 * 1024; // 5 MB
//        if (file.getSize() > maxFileSize) {
//            throw new IllegalArgumentException(fileName + " exceeds maximum size of 5 MB");
//        }
//    }

    @Override
    public ResponseEntity<UserIdentityResponseWrapper> uploadUserIdentity(
            String xTenantID,
            Long userId,
            MultipartFile aadharFile,
            MultipartFile faceImageFile,
            MultipartFile voiceRecordingFile
    ) {
//        validateFileSize(aadharFile, "Aadhar File");
//        validateFileSize(faceImageFile, "Face Image File");
//        validateFileSize(voiceRecordingFile, "Voice File");

        UserIdentityResponseWrapper responseWrapper = new UserIdentityResponseWrapper();
        try {
            // Call service to upload & map to DTO
            UserIdentityResponseDTO dto = userIdentityService.uploadUserIdentityFiles(
                    userId,
                    aadharFile,
                    faceImageFile,
                    voiceRecordingFile
            );

            responseWrapper.setData(dto);

            ErrorResponse meta = new ErrorResponse();
            meta.setError("SUCCESS");
            meta.setResponseCode(HttpStatus.CREATED.value());
            meta.setHttpResponse(HttpStatus.CREATED.name());

            responseWrapper.setMeta(meta);

            return ResponseEntity.status(HttpStatus.CREATED).body(responseWrapper);

        } catch (IllegalArgumentException e) {
            ErrorResponse error = new ErrorResponse();
            error.setError(e.getMessage());
            error.setResponseCode(HttpStatus.BAD_REQUEST.value());
            error.setHttpResponse(HttpStatus.BAD_REQUEST.name());

            responseWrapper.setMeta(error);
            responseWrapper.setData(null);

            return ResponseEntity.badRequest().body(responseWrapper);

        } catch (Exception e) {
            ErrorResponse error = new ErrorResponse();
            error.setError("Internal server error: " + e.getMessage());
            error.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
            error.setHttpResponse(HttpStatus.INTERNAL_SERVER_ERROR.name());

            responseWrapper.setMeta(error);
            responseWrapper.setData(null);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(responseWrapper);
        }
    }
}
