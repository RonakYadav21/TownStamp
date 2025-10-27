package com.townstamp.service;

import com.townstamp.entity.Interest;
import com.townstamp.entity.Signup;
import com.townstamp.entityDTO.InterestDTO;
import com.townstamp.repository.InterestRepository;
import com.townstamp.repository.signupRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class InterestService {

    private final InterestRepository interestRepository;
    private final ModelMapper modelMapper;
    private final signupRepository signupRepository;

    @Autowired
    public InterestService(InterestRepository interestRepository, ModelMapper modelMapper, signupRepository signupRepository) {
        this.interestRepository = interestRepository;
        this.modelMapper = modelMapper;
        this.signupRepository = signupRepository;
    }

    // CREATE Interest
    public InterestDTO createInterest(Long userId, InterestDTO dto) {

        Signup user = signupRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Interest interest = modelMapper.map(dto, Interest.class);
        interest.setUser(user);

        Interest saved = interestRepository.save(interest);
        return modelMapper.map(saved, InterestDTO.class);
    }

    // GET Interest by userId
    public Optional<InterestDTO> getInterest(Long userId) {
        return interestRepository.findByUserId(userId)
                .map(interest -> modelMapper.map(interest, InterestDTO.class));
    }

    // UPDATE Interest
    public InterestDTO updateInterest(Long userId, InterestDTO dto) {
        Interest updated = interestRepository.findByUserId(userId)
                .map(existing -> {
                    modelMapper.map(dto, existing); // updates existing entity
                    return interestRepository.save(existing);
                })
                .orElse(null);

        if (updated == null) return null;

        return modelMapper.map(updated, InterestDTO.class);
    }

    // DELETE Interest
    public boolean deleteInterest(Long userId) {
        Optional<Interest> existingOpt = interestRepository.findByUserId(userId);

        if (existingOpt.isEmpty()) {
            return false;
        }

        interestRepository.delete(existingOpt.get());
        return true;
    }


}
