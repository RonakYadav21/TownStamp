package com.townstamp.repository;

import com.townstamp.entity.Interest;
import com.townstamp.entity.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.nio.channels.FileChannel;
import java.util.Optional;

@Repository
public interface InterestRepository extends JpaRepository<Interest, Long> {
    Optional<Interest> findByUserId(Long userId);

    void deleteByUserId(Long userId);
}
