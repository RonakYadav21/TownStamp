package com.townstamp.repository;

import com.townstamp.entity.Signup;
import com.townstamp.entity.UserPreference;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserPreferenceRepository extends JpaRepository<UserPreference, Long> {
    Optional<UserPreference> findByUser(Signup user);

	Optional<UserPreference> findByUserId(Long id);
}
