package com.townstamp.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.townstamp.entity.UserProfile;
import com.townstamp.entity.Signup;
import com.townstamp.entityDTO.UserProfileDto;
import com.townstamp.enums.Occupation;
import com.townstamp.enums.RelationshipStatus;
import com.townstamp.enums.Religion;
import com.townstamp.repository.UserProfileRepository;
import com.townstamp.repository.signupRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserProfileService {

    private final UserProfileRepository userProfileRepository;
    private final signupRepository signupRepository;
    private final ModelMapper modelMapper;
    @Autowired
    private Cloudinary cloudinary;
    public UserProfileService(UserProfileRepository userProfileRepository,
                              signupRepository signupRepository,
                              ModelMapper modelMapper) {
        this.userProfileRepository = userProfileRepository;
        this.signupRepository = signupRepository;
        this.modelMapper = modelMapper;
    }

    /** Check if user exists in signup table */
    public Optional<Signup> getSignupById(Long userId) {
        return signupRepository.findById(userId);
    }

    /** Create a new UserProfile */
    public UserProfileDto createUser(Long userId, UserProfileDto dto) {
        if (userProfileRepository.findByUserId(userId).isPresent()) {
            throw new IllegalStateException("User profile already exists for this userId.");
        }
        Optional<Signup> signupOpt = getSignupById(userId);
        if (signupOpt.isEmpty()) {
            return null; // UserId not found
        }

        UserProfile user = modelMapper.map(dto, UserProfile.class);
        user.setUser(signupOpt.get());
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(null);

        UserProfile saved = userProfileRepository.save(user);
        return modelMapper.map(saved, UserProfileDto.class);
    }

    /** Get user profile by userId */
    public UserProfileDto getUserByUserId(Long userId) {
        Optional<UserProfile> optional = userProfileRepository.findByUserId(userId);
        return optional.map(user -> modelMapper.map(user, UserProfileDto.class)).orElse(null);
    }

    /** Update user profile by userId */
    public UserProfileDto updateUser(Long userId, UserProfileDto dto) {
        return userProfileRepository.findByUserId(userId)
                .map(existing -> {
                    existing.setFullName(dto.getFullName());
                    existing.setGender(dto.getGender());
                    existing.setAbout(dto.getAbout());
                    existing.setDob(dto.getDob());
                    if (dto.getReligion() != null) {
                        existing.setReligion(Religion.valueOf(dto.getReligion().name()));
                    }
                    if (dto.getOccupation() != null) {
                        existing.setOccupation(Occupation.valueOf(dto.getOccupation().name()));
                    }
                    if (dto.getRelationshipStatus() != null) {
                        existing.setRelationshipStatus(RelationshipStatus.valueOf(dto.getRelationshipStatus().name()));
                    }

                    existing.setHeight(dto.getHeight() != null ? dto.getHeight() : 0);
                    existing.setWeight(dto.getWeight() != null ? dto.getWeight() : 0);

                    existing.setUpdatedAt(LocalDateTime.now());

                    UserProfile updated = userProfileRepository.save(existing);
                    return modelMapper.map(updated, UserProfileDto.class);
                }).orElse(null);
    }

    /** Delete user profile by userId */
    @Transactional
    public boolean deleteUser(Long userId) {
        return userProfileRepository.findByUserId(userId)
                .map(user -> {
                    userProfileRepository.delete(user);
                    return true;
                }).orElse(false);
    }

    /** Get all user profiles */
    public List<UserProfileDto> getAllUsers() {
        return userProfileRepository.findAll().stream()
                .map(user -> modelMapper.map(user, UserProfileDto.class))
                .collect(Collectors.toList());
    }

    public Map<String, String> uploadAndSaveUserPhotos(Integer userId,
                                                       MultipartFile profilePhoto,
                                                       MultipartFile backgroundPhoto) throws IOException {
        Signup user = signupRepository.findById(Long.valueOf(userId))
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserProfile profile = userProfileRepository.findByUserId(Long.valueOf(userId))
                .orElseThrow(() -> new RuntimeException("User profile not found"));;

        Map<String, String> uploadedUrls = new HashMap<>();

        if (profilePhoto != null && !profilePhoto.isEmpty()) {
            Map<?, ?> result = cloudinary.uploader().upload(profilePhoto.getBytes(), ObjectUtils.asMap(
                    "folder", "user_profiles/" + userId
            ));
            String url = result.get("secure_url").toString();
            profile.setProfilePhoto(url);
            uploadedUrls.put("profilePhoto", url);
        }

        if (backgroundPhoto != null && !backgroundPhoto.isEmpty()) {
            Map<?, ?> result = cloudinary.uploader().upload(backgroundPhoto.getBytes(), ObjectUtils.asMap(
                    "folder", "user_profiles/" + userId
            ));
            String url = result.get("secure_url").toString();
            profile.setBackgroundPhoto(url);
            uploadedUrls.put("backgroundPhoto", url);
        }

        profile.setUpdatedAt(LocalDateTime.now());
        userProfileRepository.save(profile);
        return uploadedUrls;
    }
}
