package com.townstamp.service;

import com.townstamp.entity.Vibe;
import com.townstamp.entity.VenueType;
import com.townstamp.entityDTO.VibeDTO;
import com.townstamp.entityDTO.VenueTypeDTO;
import com.townstamp.exception.custom.ResourceNotFoundException;
import com.townstamp.mapper.VibeMapper;
import com.townstamp.repository.VibeRepository;
import com.townstamp.repository.VenueTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VibeService {

    private final VibeRepository vibeRepository;
    private final VenueTypeRepository venueTypeRepository;
    private final CloudinaryService cloudinaryService;
    private final VibeMapper vibeMapper; // ✅ Inject mapper

    /** ✅ Create new Vibe (with optional image upload) */
    @Transactional
    public Vibe createVibe(String name, MultipartFile imageFile) throws IOException {
        String imageUrl = null;

        if (imageFile != null && !imageFile.isEmpty()) {
            imageUrl = cloudinaryService.uploadFile(imageFile, "vibes");
        }

        Vibe vibe = Vibe.builder()
                .name(name)
                .imageUrl(imageUrl)
                .build();

        return vibeRepository.save(vibe);
    }

    /** ✅ Get all vibes as DTOs */
    @Transactional(readOnly = true)
    public List<VibeDTO> getAllVibes() {
        return vibeRepository.findAll()
                .stream()
                .map(vibeMapper::toDTO)
                .collect(Collectors.toList());
    }

    /** ✅ Update existing vibe (and replace image if provided) */
    @Transactional
    public Vibe updateVibe(long vibeId, String name, MultipartFile imageFile) throws IOException {
        Vibe vibe = vibeRepository.findById(vibeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vibe not found with ID: " + vibeId));

        vibe.setName(name);

        if (imageFile != null && !imageFile.isEmpty()) {
            String imageUrl = cloudinaryService.uploadFile(imageFile, "vibes");
            vibe.setImageUrl(imageUrl);
        }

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

    /** ✅ Get all venue types by vibe as DTOs */
    @Transactional(readOnly = true)
    public List<VenueTypeDTO> getVenueTypesByVibe(long vibeId) {
        if (!vibeRepository.existsById(vibeId)) {
            throw new ResourceNotFoundException("Vibe not found with ID: " + vibeId);
        }

        return venueTypeRepository.findByVibeId(vibeId)
                .stream()
                .map(vibeMapper::toVenueTypeDTO)
                .collect(Collectors.toList());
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
