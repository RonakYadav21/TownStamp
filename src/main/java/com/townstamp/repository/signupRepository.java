package com.townstamp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.townstamp.entity.UserIdentity;
import com.townstamp.enums.UserVerificationStatus;
import com.townstamp.entity.Signup;
import org.springframework.stereotype.Repository;

@Repository
public interface signupRepository extends JpaRepository<Signup, Long> {

    Optional<Signup> findByMobileNumber(String mobileNumber);
    List<Signup> findByVerificationStatus(UserVerificationStatus status);
}
