package com.townstamp.service;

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

    public List<String> uploadAndSaveUserPhotos(Integer userId, List<MultipartFile> photos) throws java.io.IOException {
        Signup user = usersRepository.findById(Long.valueOf(userId))
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<String> uploadedUrls = new ArrayList<>();
        for (MultipartFile file : photos) {
            if (file.isEmpty()) continue;

            Map<?, ?> result = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
            String imageUrl = result.get("secure_url").toString();
            uploadedUrls.add(imageUrl);

            UserPhoto userPhoto = new UserPhoto();
            userPhoto.setUser(user);
            userPhoto.setImageUrl(imageUrl);
            userPhotoRepository.save(userPhoto);
        }
        return uploadedUrls;
    }
}

