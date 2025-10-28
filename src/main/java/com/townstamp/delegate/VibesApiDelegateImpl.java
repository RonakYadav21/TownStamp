package com.townstamp.delegate;

import com.townstamp.APIs.Vibes.VibesApiDelegate;
import com.townstamp.entity.Vibe;
import com.townstamp.entity.VenueType;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.exception.ResourceNotFoundException;
import com.townstamp.service.VibeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VibesApiDelegateImpl implements VibesApiDelegate {

    private final VibeService vibeService;

    /**
     * ✅ Get all vibes
     */
    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<UnifiedApiResponse> getAllVibes() {
        List<Vibe> vibes = vibeService.getAllVibes();

        if (vibes.isEmpty()) {
            throw new ResourceNotFoundException("No vibes found");
        }

        return ResponseEntity.ok(
                new UnifiedApiResponse()
                        .meta(new ErrorResponse()
                                .error(null)
                                .httpResponse(HttpStatus.OK.name())
                                .responseCode(HttpStatus.OK.value()))
                        .data(vibes)
        );
    }

    /**
     * ✅ Get all venue types for a specific vibe
     */
    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<UnifiedApiResponse> getVenueTypesByVibe(BigDecimal vibeId) {
        List<VenueType> venueTypes = vibeService.getVenueTypesByVibe(vibeId.longValue());

        if (venueTypes == null || venueTypes.isEmpty()) {
            throw new ResourceNotFoundException("No venue types found for the given vibe");
        }

        return ResponseEntity.ok(
                new UnifiedApiResponse()
                        .meta(new ErrorResponse()
                                .error(null)
                                .httpResponse(HttpStatus.OK.name())
                                .responseCode(HttpStatus.OK.value()))
                        .data(venueTypes)
        );
    }
}
