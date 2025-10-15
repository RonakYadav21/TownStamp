package com.townstamp.repository;

import com.townstamp.entity.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
    Optional<UserProfile> findByUserId(Long userId);

    // Check if user profile exists for a given userId
    boolean existsByUserId(Long userId);

    // Optional: Delete by userId directly
    void deleteByUserId(Long userId);
}
