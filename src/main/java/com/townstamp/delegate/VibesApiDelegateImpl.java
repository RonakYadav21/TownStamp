package com.townstamp.delegate;
import com.townstamp.APIs.Vibes.VibesApiDelegate;
import com.townstamp.entity.VenueType;
import com.townstamp.entity.Vibe;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.exception.custom.ResourceNotFoundException;
//import com.townstamp.exception.ResourceNotFoundException;
import com.townstamp.service.VibeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VibesApiDelegateImpl implements VibesApiDelegate {

    private final VibeService vibeService;

    /** ✅ Create a new Vibe */
    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UnifiedApiResponse> createVibe(com.townstamp.entityDTO.VibeDTO vibeDTO) {
        Vibe createdVibe = vibeService.createVibe(vibeDTO);

        UnifiedApiResponse response = new UnifiedApiResponse()
                .meta(new ErrorResponse()
                        .error(null)
                        .httpResponse(HttpStatus.CREATED.name())
                        .responseCode(HttpStatus.CREATED.value()))
                .data(createdVibe);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /** ✅ Get all Vibes */
    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<UnifiedApiResponse> getAllVibes() {
        List<Vibe> vibes = vibeService.getAllVibes();

        if (vibes.isEmpty()) {
            throw new ResourceNotFoundException("No vibes found");
        }

        UnifiedApiResponse response = new UnifiedApiResponse()
                .meta(new ErrorResponse()
                        .error(null)
                        .httpResponse(HttpStatus.OK.name())
                        .responseCode(HttpStatus.OK.value()))
                .data(vibes);

        return ResponseEntity.ok(response);
    }

    /** ✅ Update an existing Vibe */
    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UnifiedApiResponse> updateVibe(BigDecimal vibeId, com.townstamp.entityDTO.VibeDTO vibeDTO) {
        Vibe updatedVibe = vibeService.updateVibe(vibeId.longValue(), vibeDTO);

        UnifiedApiResponse response = new UnifiedApiResponse()
                .meta(new ErrorResponse()
                        .error(null)
                        .httpResponse(HttpStatus.OK.name())
                        .responseCode(HttpStatus.OK.value()))
                .data(updatedVibe);

        return ResponseEntity.ok(response);
    }

    /** ✅ Delete a Vibe */
    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteVibe(BigDecimal vibeId) {
        vibeService.deleteVibe(vibeId.longValue());
        return ResponseEntity.noContent().build();
    }

    /** ✅ Create Venue Type for a specific Vibe */
    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UnifiedApiResponse> createVenueType(BigDecimal vibeId, com.townstamp.entityDTO.VenueTypeDTO venueTypeDTO) {
        VenueType createdVenueType = vibeService.createVenueType(vibeId.longValue(), venueTypeDTO);

        UnifiedApiResponse response = new UnifiedApiResponse()
                .meta(new ErrorResponse()
                        .error(null)
                        .httpResponse(HttpStatus.CREATED.name())
                        .responseCode(HttpStatus.CREATED.value()))
                .data(createdVenueType);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /** ✅ Get Venue Types for a specific Vibe */
    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<UnifiedApiResponse> getVenueTypesByVibe(BigDecimal vibeId) {
        List<VenueType> venueTypes = vibeService.getVenueTypesByVibe(vibeId.longValue());

        if (venueTypes == null || venueTypes.isEmpty()) {
            throw new ResourceNotFoundException("No venue types found for the given vibe");
        }

        UnifiedApiResponse response = new UnifiedApiResponse()
                .meta(new ErrorResponse()
                        .error(null)
                        .httpResponse(HttpStatus.OK.name())
                        .responseCode(HttpStatus.OK.value()))
                .data(venueTypes);

        return ResponseEntity.ok(response);
    }

    /** ✅ Update a Venue Type */
    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UnifiedApiResponse> updateVenueType(BigDecimal vibeId, BigDecimal venueTypeId, com.townstamp.entityDTO.VenueTypeDTO venueTypeDTO) {
        VenueType updatedVenueType = vibeService.updateVenueType(vibeId.longValue(), venueTypeId.longValue(), venueTypeDTO);

        UnifiedApiResponse response = new UnifiedApiResponse()
                .meta(new ErrorResponse()
                        .error(null)
                        .httpResponse(HttpStatus.OK.name())
                        .responseCode(HttpStatus.OK.value()))
                .data(updatedVenueType);
        return ResponseEntity.ok(response);
    }

    /** ✅ Delete a Venue Type */
    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteVenueType(BigDecimal vibeId, BigDecimal venueTypeId) {
        vibeService.deleteVenueType(vibeId.longValue(), venueTypeId.longValue());
        return ResponseEntity.noContent().build();
    }
}
