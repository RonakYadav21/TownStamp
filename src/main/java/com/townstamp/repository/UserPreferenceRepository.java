package com.townstamp.repository;

import com.townstamp.entity.Signup;
import com.townstamp.entity.UserPreference;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserPreferenceRepository extends JpaRepository<UserPreference, Long> {
    Optional<UserPreference> findByUser(Signup user);

	Optional<UserPreference> findByUserId(Long id);
}
