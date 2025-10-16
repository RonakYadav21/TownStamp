package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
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

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-16T13:42:46.472165900+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class InterestDTO {

  /**
   * Gets or Sets adventureTravels
   */
  public enum AdventureTravelsEnum {
    HIKING("HIKING"),
    
    ROAD_TRIPS("ROAD_TRIPS"),
    
    BEACH_DAYS("BEACH_DAYS"),
    
    CAMPING("CAMPING"),
    
    EXPLORING_NEW_CAFES("EXPLORING_NEW_CAFES"),
    
    STARGAZING("STARGAZING"),
    
    OTHER("OTHER");

    private String value;

    AdventureTravelsEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static AdventureTravelsEnum fromValue(String value) {
      for (AdventureTravelsEnum b : AdventureTravelsEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  @Valid
  private List<AdventureTravelsEnum> adventureTravels = new ArrayList<>();

  /**
   * Gets or Sets lifestylePersonalities
   */
  public enum LifestylePersonalitiesEnum {
    READING_JOURNALING("READING_JOURNALING"),
    
    COFFEE_DATES("COFFEE_DATES"),
    
    LATE_NIGHT_TALKS("LATE_NIGHT_TALKS"),
    
    SELF_CARE_SKINCARE("SELF_CARE_SKINCARE"),
    
    CREATIVE_FUN("CREATIVE_FUN"),
    
    FASHION_STYLING("FASHION_STYLING"),
    
    PHOTOGRAPHY("PHOTOGRAPHY"),
    
    MUSIC_PLAYLISTS("MUSIC_PLAYLISTS"),
    
    DANCING("DANCING"),
    
    WRITING("WRITING"),
    
    DIY_CRAFTS("DIY_CRAFTS"),
    
    SINGING("SINGING"),
    
    ACTING_THEATRE("ACTING_THEATRE"),
    
    OTHER("OTHER");

    private String value;

    LifestylePersonalitiesEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static LifestylePersonalitiesEnum fromValue(String value) {
      for (LifestylePersonalitiesEnum b : LifestylePersonalitiesEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  @Valid
  private List<LifestylePersonalitiesEnum> lifestylePersonalities = new ArrayList<>();

  /**
   * Gets or Sets sportsFitness
   */
  public enum SportsFitnessEnum {
    YOGA("YOGA"),
    
    RUNNING("RUNNING"),
    
    GYM_WORKOUTS("GYM_WORKOUTS"),
    
    SWIMMING("SWIMMING"),
    
    BADMINTON("BADMINTON"),
    
    CYCLING("CYCLING"),
    
    OTHER("OTHER");

    private String value;

    SportsFitnessEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static SportsFitnessEnum fromValue(String value) {
      for (SportsFitnessEnum b : SportsFitnessEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  @Valid
  private List<SportsFitnessEnum> sportsFitness = new ArrayList<>();

  public InterestDTO() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public InterestDTO(List<AdventureTravelsEnum> adventureTravels, List<LifestylePersonalitiesEnum> lifestylePersonalities, List<SportsFitnessEnum> sportsFitness) {
    this.adventureTravels = adventureTravels;
    this.lifestylePersonalities = lifestylePersonalities;
    this.sportsFitness = sportsFitness;
  }

  public InterestDTO adventureTravels(List<AdventureTravelsEnum> adventureTravels) {
    this.adventureTravels = adventureTravels;
    return this;
  }

  public InterestDTO addAdventureTravelsItem(AdventureTravelsEnum adventureTravelsItem) {
    if (this.adventureTravels == null) {
      this.adventureTravels = new ArrayList<>();
    }
    this.adventureTravels.add(adventureTravelsItem);
    return this;
  }

  /**
   * Get adventureTravels
   * @return adventureTravels
   */
  @NotNull 
  @Schema(name = "adventureTravels", example = "[\"HIKING\",\"STARGAZING\"]", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("adventureTravels")
  public List<AdventureTravelsEnum> getAdventureTravels() {
    return adventureTravels;
  }

  public void setAdventureTravels(List<AdventureTravelsEnum> adventureTravels) {
    this.adventureTravels = adventureTravels;
  }

  public InterestDTO lifestylePersonalities(List<LifestylePersonalitiesEnum> lifestylePersonalities) {
    this.lifestylePersonalities = lifestylePersonalities;
    return this;
  }

  public InterestDTO addLifestylePersonalitiesItem(LifestylePersonalitiesEnum lifestylePersonalitiesItem) {
    if (this.lifestylePersonalities == null) {
      this.lifestylePersonalities = new ArrayList<>();
    }
    this.lifestylePersonalities.add(lifestylePersonalitiesItem);
    return this;
  }

  /**
   * Get lifestylePersonalities
   * @return lifestylePersonalities
   */
  @NotNull 
  @Schema(name = "lifestylePersonalities", example = "[\"READING_JOURNALING\",\"PHOTOGRAPHY\"]", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("lifestylePersonalities")
  public List<LifestylePersonalitiesEnum> getLifestylePersonalities() {
    return lifestylePersonalities;
  }

  public void setLifestylePersonalities(List<LifestylePersonalitiesEnum> lifestylePersonalities) {
    this.lifestylePersonalities = lifestylePersonalities;
  }

  public InterestDTO sportsFitness(List<SportsFitnessEnum> sportsFitness) {
    this.sportsFitness = sportsFitness;
    return this;
  }

  public InterestDTO addSportsFitnessItem(SportsFitnessEnum sportsFitnessItem) {
    if (this.sportsFitness == null) {
      this.sportsFitness = new ArrayList<>();
    }
    this.sportsFitness.add(sportsFitnessItem);
    return this;
  }

  /**
   * Get sportsFitness
   * @return sportsFitness
   */
  @NotNull 
  @Schema(name = "sportsFitness", example = "[\"YOGA\",\"RUNNING\"]", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("sportsFitness")
  public List<SportsFitnessEnum> getSportsFitness() {
    return sportsFitness;
  }

  public void setSportsFitness(List<SportsFitnessEnum> sportsFitness) {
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

