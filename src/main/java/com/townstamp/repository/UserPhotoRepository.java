package com.townstamp.repository;

import com.townstamp.entity.Signup;
import com.townstamp.entity.UserPhoto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserPhotoRepository extends JpaRepository<UserPhoto, Long> {
    // You can add custom queries here if needed
    Optional<UserPhoto> findFirstByUserId(Long userId);

	List<UserPhoto> findByUser(Signup user);

}
