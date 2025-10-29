package com.townstamp.service;

import com.townstamp.entity.Vibe;
import com.townstamp.entity.VenueType;
import com.townstamp.entityDTO.VibeDTO;
import com.townstamp.exception.custom.ResourceNotFoundException;
import com.townstamp.entityDTO.VenueTypeDTO;
import com.townstamp.repository.VibeRepository;
import com.townstamp.repository.VenueTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VibeService {

    private final VibeRepository vibeRepository;
    private final VenueTypeRepository venueTypeRepository;

    /** ✅ Create new Vibe */
    @Transactional
    public Vibe createVibe(VibeDTO vibeDTO) {
        Vibe vibe = Vibe.builder()
                .name(vibeDTO.getName())
                .build();
        return vibeRepository.save(vibe);
    }

    /** ✅ Get all vibes */
    @Transactional(readOnly = true)
    public List<Vibe> getAllVibes() {
        return vibeRepository.findAll();
    }

    /** ✅ Update existing vibe */
    @Transactional
    public Vibe updateVibe(long vibeId, VibeDTO vibeDTO) {
        Vibe vibe = vibeRepository.findById(vibeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vibe not found with ID: " + vibeId));

        vibe.setName(vibeDTO.getName());
        return vibeRepository.save(vibe);
    }

    /** ✅ Delete vibe */
    @Transactional
    public void deleteVibe(long vibeId) {
        if (!vibeRepository.existsById(vibeId)) {
            throw new ResourceNotFoundException("Vibe not found with ID: " + vibeId);
        }
        vibeRepository.deleteById(vibeId);
    }

    /** ✅ Create venue type for a vibe */
    @Transactional
    public VenueType createVenueType(long vibeId, VenueTypeDTO venueTypeDTO) {
        Vibe vibe = vibeRepository.findById(vibeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vibe not found with ID: " + vibeId));

        VenueType venueType = VenueType.builder()
                .name(venueTypeDTO.getName())
                .vibe(vibe)
                .build();

        return venueTypeRepository.save(venueType);
    }

    /** ✅ Get all venue types by vibe */
    @Transactional(readOnly = true)
    public List<VenueType> getVenueTypesByVibe(long vibeId) {
        if (!vibeRepository.existsById(vibeId)) {
            throw new ResourceNotFoundException("Vibe not found with ID: " + vibeId);
        }
        return venueTypeRepository.findByVibeId(vibeId);
    }

    /** ✅ Update a venue type */
    @Transactional
    public VenueType updateVenueType(long vibeId, long venueTypeId, VenueTypeDTO venueTypeDTO) {
        Vibe vibe = vibeRepository.findById(vibeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vibe not found with ID: " + vibeId));

        VenueType venueType = venueTypeRepository.findById(venueTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("Venue type not found with ID: " + venueTypeId));

        if (!venueType.getVibe().getId().equals(vibe.getId())) {
            throw new ResourceNotFoundException("Venue type does not belong to the specified vibe");
        }

        venueType.setName(venueTypeDTO.getName());
        return venueTypeRepository.save(venueType);
    }

    /** ✅ Delete a venue type */
    @Transactional
    public void deleteVenueType(long vibeId, long venueTypeId) {
        Vibe vibe = vibeRepository.findById(vibeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vibe not found with ID: " + vibeId));

        VenueType venueType = venueTypeRepository.findById(venueTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("Venue type not found with ID: " + venueTypeId));

        if (!venueType.getVibe().getId().equals(vibe.getId())) {
            throw new ResourceNotFoundException("Venue type does not belong to this vibe");
        }

        venueTypeRepository.delete(venueType);
    }
}
