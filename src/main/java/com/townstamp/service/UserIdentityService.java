package com.townstamp.service;

import com.townstamp.entity.UserIdentity;
import com.townstamp.entity.Signup;
import com.townstamp.entityDTO.UserIdentityResponseDTO;
import com.townstamp.mapper.UserIdentityMapper;
import com.townstamp.repository.UserIdentityRepository;
import com.townstamp.repository.signupRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class UserIdentityService {

    private final UserIdentityRepository userIdentityRepository;
    private final signupRepository signuprepo;
    private final CloudinaryService cloudinaryService;
    private final UserIdentityMapper userIdentityMapper; // Inject mapper

    @Transactional
    public UserIdentityResponseDTO uploadUserIdentityFiles(
            Long userId,
            MultipartFile aadharFile,
            MultipartFile faceFile,
            MultipartFile voiceFile
    ) throws IOException {

        // Validate user
        Signup user = signuprepo.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        // Upload files
        String aadharUrl = cloudinaryService.uploadFile(aadharFile, "aadhar");
        String faceUrl = cloudinaryService.uploadFile(faceFile, "face");
        String voiceUrl = cloudinaryService.uploadFile(voiceFile, "voice");

        // Save entity
        UserIdentity userIdentity = new UserIdentity();
        userIdentity.setUser(user);
        userIdentity.setAadharUrl(aadharUrl);
        userIdentity.setFaceImageUrl(faceUrl);
        userIdentity.setVoiceRecordingUrl(voiceUrl);
        userIdentity = userIdentityRepository.save(userIdentity);

        // Map to DTO
        return userIdentityMapper.toDto(userIdentity);
    }
}
