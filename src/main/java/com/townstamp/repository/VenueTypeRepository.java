package com.townstamp.repository;

import com.townstamp.entity.VenueType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface VenueTypeRepository extends JpaRepository<VenueType, Long> {
    List<VenueType> findByVibeId(Long vibeId);
}
