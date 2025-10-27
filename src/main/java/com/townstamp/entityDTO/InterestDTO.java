package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * InterestDTO
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-25T16:19:14.525202700+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class InterestDTO {

  private String adventureTravels;

  private String lifestylePersonalities;

  private String sportsFitness;

  public InterestDTO() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public InterestDTO(String adventureTravels, String lifestylePersonalities, String sportsFitness) {
    this.adventureTravels = adventureTravels;
    this.lifestylePersonalities = lifestylePersonalities;
    this.sportsFitness = sportsFitness;
  }

  public InterestDTO adventureTravels(String adventureTravels) {
    this.adventureTravels = adventureTravels;
    return this;
  }

  /**
   * Comma-separated list of adventure travel interests (e.g. \"HIKING,STARGAZING\")
   * @return adventureTravels
   */
  @NotNull 
  @Schema(name = "adventureTravels", example = "HIKING,STARGAZING", description = "Comma-separated list of adventure travel interests (e.g. \"HIKING,STARGAZING\")", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("adventureTravels")
  public String getAdventureTravels() {
    return adventureTravels;
  }

  public void setAdventureTravels(String adventureTravels) {
    this.adventureTravels = adventureTravels;
  }

  public InterestDTO lifestylePersonalities(String lifestylePersonalities) {
    this.lifestylePersonalities = lifestylePersonalities;
    return this;
  }

  /**
   * Comma-separated list of lifestyle personalities (e.g. \"READING_JOURNALING,PHOTOGRAPHY\")
   * @return lifestylePersonalities
   */
  @NotNull 
  @Schema(name = "lifestylePersonalities", example = "READING_JOURNALING,PHOTOGRAPHY", description = "Comma-separated list of lifestyle personalities (e.g. \"READING_JOURNALING,PHOTOGRAPHY\")", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("lifestylePersonalities")
  public String getLifestylePersonalities() {
    return lifestylePersonalities;
  }

  public void setLifestylePersonalities(String lifestylePersonalities) {
    this.lifestylePersonalities = lifestylePersonalities;
  }

  public InterestDTO sportsFitness(String sportsFitness) {
    this.sportsFitness = sportsFitness;
    return this;
  }

  /**
   * Comma-separated list of sports & fitness interests (e.g. \"YOGA,RUNNING\")
   * @return sportsFitness
   */
  @NotNull 
  @Schema(name = "sportsFitness", example = "YOGA,RUNNING", description = "Comma-separated list of sports & fitness interests (e.g. \"YOGA,RUNNING\")", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("sportsFitness")
  public String getSportsFitness() {
    return sportsFitness;
  }

  public void setSportsFitness(String sportsFitness) {
    this.sportsFitness = sportsFitness;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    InterestDTO interestDTO = (InterestDTO) o;
    return Objects.equals(this.adventureTravels, interestDTO.adventureTravels) &&
        Objects.equals(this.lifestylePersonalities, interestDTO.lifestylePersonalities) &&
        Objects.equals(this.sportsFitness, interestDTO.sportsFitness);
  }

  @Override
  public int hashCode() {
    return Objects.hash(adventureTravels, lifestylePersonalities, sportsFitness);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InterestDTO {\n");
    sb.append("    adventureTravels: ").append(toIndentedString(adventureTravels)).append("\n");
    sb.append("    lifestylePersonalities: ").append(toIndentedString(lifestylePersonalities)).append("\n");
    sb.append("    sportsFitness: ").append(toIndentedString(sportsFitness)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

