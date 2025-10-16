package com.townstamp.entityDTO;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "User Preference DTO")
public class UserPreferenceDTO {

    @Schema(description = "Minimum age preference", example = "25")
    private Integer minAge;

    @Schema(description = "Maximum age preference", example = "35")
    private Integer maxAge;

    @Schema(description = "Minimum distance in Km", example = "5")
    private Integer minDistanceKm;

    @Schema(description = "Maximum distance in Km", example = "50")
    private Integer maxDistanceKm;

    @Schema(description = "Interest match priority", example = "false")
    private Boolean interestMatchPriority = false;

    @Schema(description = "Preferred venues", example = "[\"cafe\", \"club\"]")
    private List<String> preferredVenues;
}
