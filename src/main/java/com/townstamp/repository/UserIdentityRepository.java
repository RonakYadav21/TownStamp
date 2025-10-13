package com.townstamp.repository;


import com.townstamp.entity.UserIdentity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserIdentityRepository extends JpaRepository<UserIdentity, Long> {
    UserIdentity findByUserId(Long userId);
}

