package com.townstamp.repository;

import com.townstamp.entity.UserPreference;
import com.townstamp.entity.signup;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserPreferenceRepository extends JpaRepository<UserPreference, Long> {
    Optional<UserPreference> findByUser(signup user);

	Optional<UserPreference> findByUserId(Long id);
}
