package com.townstamp.service;

import com.townstamp.entity.Vibe;
import com.townstamp.entity.VenueType;
import com.townstamp.repository.VibeRepository;
import com.townstamp.repository.VenueTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VibeService {

    private final VibeRepository vibeRepository;
    private final VenueTypeRepository venueTypeRepository;

    // Get all vibes (for dropdown)
    public List<Vibe> getAllVibes() {
        return vibeRepository.findAll();
    }

    // Get all venue types for a specific vibe
    public List<VenueType> getVenueTypesByVibe(Long vibeId) {
        return venueTypeRepository.findByVibeId(vibeId);
    }
}
