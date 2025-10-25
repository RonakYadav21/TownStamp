package com.townstamp.repository;


import com.townstamp.entity.UserIdentity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserIdentityRepository extends JpaRepository<UserIdentity, Long> {
    UserIdentity findByUserId(Long userId);
}

