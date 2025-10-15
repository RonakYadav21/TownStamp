package com.townstamp.service;

import com.townstamp.entity.UserProfile;
import com.townstamp.entityDTO.UserProfileDto;
import com.townstamp.repository.UserProfileRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserProfileService {

    private final UserProfileRepository repository;
    private final ModelMapper modelMapper;

    public UserProfileService(UserProfileRepository repository, ModelMapper modelMapper) {
        this.repository = repository;
        this.modelMapper = modelMapper;
    }

    @Transactional
    public UserProfileDto createUser(UserProfileDto dto) {
        UserProfile user = modelMapper.map(dto, UserProfile.class);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(null);
        UserProfile saved = repository.save(user);
        return modelMapper.map(saved, UserProfileDto.class);
    }

    public UserProfileDto getUserById(long id) {
        return repository.findById(id)
                .map(user -> modelMapper.map(user, UserProfileDto.class))
                .orElse(null);
    }

    @Transactional
    public UserProfileDto updateUser(long id, UserProfileDto dto) {
        return repository.findById(id).map(existing -> {
            modelMapper.map(dto, existing);
            existing.setUpdatedAt(LocalDateTime.now());
            UserProfile updated = repository.save(existing);
            return modelMapper.map(updated, UserProfileDto.class);
        }).orElse(null);
    }

    @Transactional
    public boolean deleteUser(long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<UserProfileDto> getAllUsers() {
        return repository.findAll().stream()
                .map(user -> modelMapper.map(user, UserProfileDto.class))
                .collect(Collectors.toList());
    }

}
