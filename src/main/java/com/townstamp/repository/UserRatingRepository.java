package com.townstamp.repository;

import com.townstamp.entity.UserRating;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRatingRepository extends JpaRepository<UserRating, Long> {
    List<UserRating> findByRatedUserId(Long ratedUserId);
    Optional<UserRating> findByRaterIdAndRatedUserId(Long raterId, Long ratedUserId);

}
