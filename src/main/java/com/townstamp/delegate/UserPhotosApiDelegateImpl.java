package com.townstamp.delegate;

import com.townstamp.APIs.userPhoto.UserPhotosApiDelegate;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.service.UserPhotoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@Service
public class UserPhotosApiDelegateImpl implements UserPhotosApiDelegate {

    @Autowired
    private UserPhotoService userPhotoService;

    @Override
    public ResponseEntity<UnifiedApiResponse> uploadUserPhotos(
            Integer userId,
            List<MultipartFile> photos,
            String xTenantID) {

        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse();

        try {
            // ✅ Basic validation
            if (userId == null || photos == null || photos.isEmpty()) {
                meta.setError("User ID and photos are required");
                meta.setResponseCode(400);
                meta.setHttpResponse("BAD_REQUEST");

                response.setMeta(meta);
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }

            // ✅ Call service to upload to Cloudinary & save in DB
            List<String> uploadedUrls = userPhotoService.uploadAndSaveUserPhotos(userId, photos);

            // ✅ Success response
            meta.setError(null);
            meta.setResponseCode(200);
            meta.setHttpResponse("OK");

            response.setMeta(meta);
            response.setData(Map.of("uploadedPhotos", uploadedUrls));

            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            // e.g. "User not found"
            meta.setError(e.getMessage());
            meta.setResponseCode(404);
            meta.setHttpResponse("NOT_FOUND");

            response.setMeta(meta);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);

        } catch (Exception e) {
            // e.g. Cloudinary upload error
            meta.setError("Failed to upload photos: " + e.getMessage());
            meta.setResponseCode(500);
            meta.setHttpResponse("INTERNAL_SERVER_ERROR");

            response.setMeta(meta);
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
