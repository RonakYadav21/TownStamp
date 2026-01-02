package com.townstamp.delegate;

import com.townstamp.APIs.userPhoto.UserPhotosApiDelegate;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.UnifiedApiResponseUserPhotos;
import com.townstamp.entityDTO.UserPhotoDTO;
import com.townstamp.service.UserPhotoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class UserPhotosApiDelegateImpl implements UserPhotosApiDelegate {

    @Autowired
    private UserPhotoService userPhotoService;

    /**
     * POST /user-photos/upload/{userId}
     * Upload multiple photos for a user and store URLs in DB
     */
    @Override
    public ResponseEntity<UnifiedApiResponse> uploadUserPhotos(
            Long userId,
            List<MultipartFile> photos,
            String xTenantID) {

        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse();

        try {
            if (userId == null || photos == null || photos.isEmpty()) {
                meta.setError("User ID and photos are required");
                meta.setResponseCode(400);
                meta.setHttpResponse("BAD_REQUEST");
                response.setMeta(meta);
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }

            // ✅ Upload to Cloudinary & save URLs in DB
            List<String> uploadedUrls = userPhotoService.uploadAndSaveUserPhotos(userId, photos);

            // ✅ Success response
            meta.setError(null);
            meta.setResponseCode(200);
            meta.setHttpResponse("OK");

            response.setMeta(meta);
            response.setData(Map.of("uploadedPhotos", uploadedUrls));

            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            meta.setError(e.getMessage());
            meta.setResponseCode(404);
            meta.setHttpResponse("NOT_FOUND");
            response.setMeta(meta);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);

        } catch (Exception e) {
            meta.setError("Failed to upload photos: " + e.getMessage());
            meta.setResponseCode(500);
            meta.setHttpResponse("INTERNAL_SERVER_ERROR");
            response.setMeta(meta);
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * GET /user-photos/{userId}
     * Retrieve all photo URLs for a specific user
     */
    @Override
    public ResponseEntity<UnifiedApiResponseUserPhotos> getUserPhotos(
            Long userId,
            String xTenantID) {

        UnifiedApiResponseUserPhotos response = new UnifiedApiResponseUserPhotos();
        ErrorResponse meta = new ErrorResponse();

        try {
            // ✅ Fetch stored photo URLs from DB
            List<String> photoUrls = userPhotoService.getUserPhotoUrls(userId);

            if (photoUrls == null || photoUrls.isEmpty()) {
                meta.setError("Photos not found for user");
                meta.setResponseCode(404);
                meta.setHttpResponse("NOT_FOUND");
                response.setMeta(meta);
                return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
            }

            // ✅ Convert List<String> → List<URI>
            List<URI> uriList = photoUrls.stream()
                    .map(url -> {
                        try {
                            return new URI(url);
                        } catch (URISyntaxException e) {
                            throw new RuntimeException("Invalid photo URL: " + url);
                        }
                    })
                    .collect(Collectors.toList());

            // ✅ Prepare DTO
            UserPhotoDTO data = new UserPhotoDTO();
            data.setUserId(userId);
            data.setPhotoUrls(uriList);

            // ✅ Success response
            meta.setError(null);
            meta.setResponseCode(200);
            meta.setHttpResponse("OK");
            response.setMeta(meta);
            response.setData(data);

            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            meta.setError(e.getMessage());
            meta.setResponseCode(404);
            meta.setHttpResponse("NOT_FOUND");
            response.setMeta(meta);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);

        } catch (Exception e) {
            meta.setError("Failed to fetch photos: " + e.getMessage());
            meta.setResponseCode(500);
            meta.setHttpResponse("INTERNAL_SERVER_ERROR");
            response.setMeta(meta);
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
