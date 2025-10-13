package com.townstamp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.townstamp.entity.UserIdentity;
import com.townstamp.entity.signup;

public interface signupRepository extends JpaRepository<signup, Long> {

    Optional<signup> findByMobileNumber(String mobileNumber);
 
}
