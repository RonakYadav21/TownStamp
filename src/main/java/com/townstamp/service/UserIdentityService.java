package com.townstamp.service;

import com.townstamp.entity.UserIdentity;
import com.townstamp.entity.signup;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.repository.UserIdentityRepository;
import com.townstamp.repository.UserRepository;
import com.townstamp.repository.signupRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class UserIdentityService {

    private final UserIdentityRepository userIdentityRepository;
    private final signupRepository signuprepo;
    private final CloudinaryService cloudinaryService;

    /**
     * Upload user identity documents and return a unified API response.
     */
    @Transactional
    public UnifiedApiResponse uploadUserIdentityFiles(
            String tenantId,
            Long userId,
            MultipartFile aadharFile,
            MultipartFile faceFile,
            MultipartFile voiceFile
    ) throws IOException {

        // ✅ Validate files
        if (aadharFile == null || faceFile == null || voiceFile == null) {
            throw new IllegalArgumentException("Please upload all 3 files: Aadhar, Face Image, and Voice Recording");
        }

        // ✅ Validate user
        signup user = signuprepo.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        // ✅ Upload files to Cloudinary
        String aadharUrl = cloudinaryService.uploadFile(aadharFile, "aadhar");
        String faceUrl = cloudinaryService.uploadFile(faceFile, "face");
        String voiceUrl = cloudinaryService.uploadFile(voiceFile, "voice");

        // ✅ Save details in DB
        UserIdentity userIdentity = new UserIdentity();
        userIdentity.setUser(user);
        userIdentity.setAadharUrl(aadharUrl);
        userIdentity.setFaceImageUrl(faceUrl);
        userIdentity.setVoiceRecordingUrl(voiceUrl);
        userIdentity = userIdentityRepository.save(userIdentity);

        // ✅ Build success meta info
        ErrorResponse meta = new ErrorResponse();
        meta.setError("SUCCESS");
        meta.setResponseCode(HttpStatus.OK.value());
        meta.setHttpResponse(HttpStatus.OK.name());

        // ✅ Wrap everything inside UnifiedApiResponse
        UnifiedApiResponse response = new UnifiedApiResponse();
        response.setMeta(meta);
        response.setData(userIdentity); // 👈 You can also send a DTO if needed

        return response;
    }
}

