package com.townstamp.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.townstamp.entity.UserPhoto;
import com.townstamp.entity.Signup;
import com.townstamp.repository.UserPhotoRepository;
import com.townstamp.repository.signupRepository;

@Service
public class UserPhotoService {

    @Autowired
    private Cloudinary cloudinary;

    @Autowired
    private UserPhotoRepository userPhotoRepository;

    @Autowired
    private signupRepository usersRepository;

    /**
     * Uploads user photos to Cloudinary and saves their URLs in the database.
     *
     * @param userId  The ID of the user uploading photos
     * @param photos  The photos to upload
     * @return List of uploaded Cloudinary URLs
     * @throws IOException if upload fails
     */
    public List<String> uploadAndSaveUserPhotos(Long userId, List<MultipartFile> photos) throws IOException {
        Signup user = usersRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<String> uploadedUrls = new ArrayList<>();

        for (MultipartFile file : photos) {
            if (file.isEmpty()) continue;

            // ✅ Upload to Cloudinary
            Map<?, ?> result = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
            String imageUrl = result.get("secure_url").toString();
            uploadedUrls.add(imageUrl);

            // ✅ Save photo record in DB
            UserPhoto userPhoto = new UserPhoto();
            userPhoto.setUser(user);
            userPhoto.setImageUrl(imageUrl);
            userPhotoRepository.save(userPhoto);
        }

        return uploadedUrls;
    }

    /**
     * Retrieves all stored photo URLs for a given user.
     *
     * @param userId The ID of the user
     * @return List of photo URLs
     */
    public List<String> getUserPhotoUrls(Long userId) {
        Signup user = usersRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // ✅ Fetch user's photos from DB
        List<UserPhoto> userPhotos = userPhotoRepository.findByUser(user);

        if (userPhotos == null || userPhotos.isEmpty()) {
            throw new RuntimeException("No photos found for user");
        }

        // ✅ Extract only the URLs
        List<String> photoUrls = new ArrayList<>();
        for (UserPhoto photo : userPhotos) {
            photoUrls.add(photo.getImageUrl());
        }

        return photoUrls;
    }
}
