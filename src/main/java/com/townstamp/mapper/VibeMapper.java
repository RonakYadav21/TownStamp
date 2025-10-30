package com.townstamp.mapper;

import com.townstamp.entity.Vibe;
import com.townstamp.entity.VenueType;
import com.townstamp.entityDTO.VibeDTO;
import com.townstamp.entityDTO.VenueTypeDTO;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class VibeMapper {

    public VibeDTO toDTO(Vibe vibe) {
        if (vibe == null) return null;
        VibeDTO dto = new VibeDTO();
        dto.setId(BigDecimal.valueOf(vibe.getId()));
        dto.setName(vibe.getName());
        dto.setImageUrl(vibe.getImageUrl()); // ✅ include image URL
        return dto;
    }

    public VenueTypeDTO toVenueTypeDTO(VenueType venueType) {
        if (venueType == null) return null;
        VenueTypeDTO dto = new VenueTypeDTO();
        dto.setId(BigDecimal.valueOf(venueType.getId()));
        dto.setName(venueType.getName());
        dto.setVibeId(BigDecimal.valueOf(venueType.getVibe().getId()));
        return dto;
    }
}
