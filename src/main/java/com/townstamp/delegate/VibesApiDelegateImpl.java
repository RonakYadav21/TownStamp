package com.townstamp.delegate;

import com.townstamp.APIs.Vibes.VibesApiDelegate;
import com.townstamp.entity.Vibe;
import com.townstamp.entity.VenueType;
import com.townstamp.entityDTO.*;
import com.townstamp.exception.custom.ResourceNotFoundException;
import com.townstamp.mapper.VibeMapper;
import com.townstamp.service.VibeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VibesApiDelegateImpl implements VibesApiDelegate {

    private final VibeService vibeService;
    private final VibeMapper vibeMapper; // ✅ Use mapper instead of service mapping

    // ✅ Create new vibe (with optional image)
    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UnifiedApiResponse> createVibe(String name, MultipartFile image) {
        try {
            Vibe createdVibe = vibeService.createVibe(name, image);

            UnifiedApiResponse response = new UnifiedApiResponse()
                    .meta(new ErrorResponse()
                            .error(null)
                            .responseCode(HttpStatus.CREATED.value())
                            .httpResponse(HttpStatus.CREATED.name()))
                    .data(vibeMapper.toDTO(createdVibe)); // ✅ use mapper

            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (IOException e) {
            throw new RuntimeException("Failed to upload vibe image", e);
        }
    }

    // ✅ Get all vibes
    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<UnifiedApiResponse> getAllVibes() {
        List<VibeDTO> vibes = vibeService.getAllVibes();

        if (vibes.isEmpty()) {
            throw new ResourceNotFoundException("No vibes found");
        }

        UnifiedApiResponse response = new UnifiedApiResponse()
                .meta(new ErrorResponse()
                        .error(null)
                        .responseCode(HttpStatus.OK.value())
                        .httpResponse(HttpStatus.OK.name()))
                .data(vibes);

        return ResponseEntity.ok(response);
    }

    // ✅ Update vibe (name + optional new image)
    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UnifiedApiResponse> updateVibe(BigDecimal vibeId, String name, MultipartFile image) {
        try {
            Vibe updatedVibe = vibeService.updateVibe(vibeId.longValue(), name, image);

            UnifiedApiResponse response = new UnifiedApiResponse()
                    .meta(new ErrorResponse()
                            .error(null)
                            .responseCode(HttpStatus.OK.value())
                            .httpResponse(HttpStatus.OK.name()))
                    .data(vibeMapper.toDTO(updatedVibe)); // ✅ use mapper

            return ResponseEntity.ok(response);

        } catch (IOException e) {
            throw new RuntimeException("Failed to upload new vibe image", e);
        }
    }

    // ✅ Delete vibe
    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteVibe(BigDecimal vibeId) {
        vibeService.deleteVibe(vibeId.longValue());
        return ResponseEntity.noContent().build();
    }

    // ✅ Create venue type under specific vibe
    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UnifiedApiResponse> createVenueType(BigDecimal vibeId, VenueTypeDTO venueTypeDTO) {
        VenueType createdVenueType = vibeService.createVenueType(vibeId.longValue(), venueTypeDTO);

        UnifiedApiResponse response = new UnifiedApiResponse()
                .meta(new ErrorResponse()
                        .error(null)
                        .responseCode(HttpStatus.CREATED.value())
                        .httpResponse(HttpStatus.CREATED.name()))
                .data(vibeMapper.toVenueTypeDTO(createdVenueType)); // ✅ use mapper

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ✅ Get venue types by vibe ID
    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<UnifiedApiResponse> getVenueTypesByVibe(BigDecimal vibeId) {
        List<VenueTypeDTO> venueTypes = vibeService.getVenueTypesByVibe(vibeId.longValue());

        if (venueTypes.isEmpty()) {
            throw new ResourceNotFoundException("No venue types found for vibe ID: " + vibeId);
        }

        UnifiedApiResponse response = new UnifiedApiResponse()
                .meta(new ErrorResponse()
                        .error(null)
                        .responseCode(HttpStatus.OK.value())
                        .httpResponse(HttpStatus.OK.name()))
                .data(venueTypes);

        return ResponseEntity.ok(response);
    }

    // ✅ Update venue type
    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UnifiedApiResponse> updateVenueType(BigDecimal vibeId, BigDecimal venueTypeId, VenueTypeDTO venueTypeDTO) {
        VenueType updatedVenueType = vibeService.updateVenueType(vibeId.longValue(), venueTypeId.longValue(), venueTypeDTO);

        UnifiedApiResponse response = new UnifiedApiResponse()
                .meta(new ErrorResponse()
                        .error(null)
                        .responseCode(HttpStatus.OK.value())
                        .httpResponse(HttpStatus.OK.name()))
                .data(vibeMapper.toVenueTypeDTO(updatedVenueType)); // ✅ use mapper

        return ResponseEntity.ok(response);
    }

    // ✅ Delete venue type
    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteVenueType(BigDecimal vibeId, BigDecimal venueTypeId) {
        vibeService.deleteVenueType(vibeId.longValue(), venueTypeId.longValue());
        return ResponseEntity.noContent().build();
    }
}
