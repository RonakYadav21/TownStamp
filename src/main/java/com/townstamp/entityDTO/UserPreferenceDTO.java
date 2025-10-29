package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.lang.Nullable;
import com.fasterxml.jackson.annotation.JsonTypeName;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * UserPreferenceDTO
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T17:24:43.952986200+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class UserPreferenceDTO implements UnifiedApiResponseData {

  private @Nullable Integer minAge;

  private @Nullable Integer maxAge;

  private @Nullable Integer minDistanceKm;

  private @Nullable Integer maxDistanceKm;

  private @Nullable Boolean interestMatchPriority;

  @Valid
  private List<String> preferredVenues = new ArrayList<>();

  public UserPreferenceDTO minAge(Integer minAge) {
    this.minAge = minAge;
    return this;
  }

  /**
   * Get minAge
   * @return minAge
   */
  
  @Schema(name = "minAge", example = "25", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("minAge")
  public Integer getMinAge() {
    return minAge;
  }

  public void setMinAge(Integer minAge) {
    this.minAge = minAge;
  }

  public UserPreferenceDTO maxAge(Integer maxAge) {
    this.maxAge = maxAge;
    return this;
  }

  /**
   * Get maxAge
   * @return maxAge
   */
  
  @Schema(name = "maxAge", example = "35", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("maxAge")
  public Integer getMaxAge() {
    return maxAge;
  }

  public void setMaxAge(Integer maxAge) {
    this.maxAge = maxAge;
  }

  public UserPreferenceDTO minDistanceKm(Integer minDistanceKm) {
    this.minDistanceKm = minDistanceKm;
    return this;
  }

  /**
   * Get minDistanceKm
   * @return minDistanceKm
   */
  
  @Schema(name = "minDistanceKm", example = "5", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("minDistanceKm")
  public Integer getMinDistanceKm() {
    return minDistanceKm;
  }

  public void setMinDistanceKm(Integer minDistanceKm) {
    this.minDistanceKm = minDistanceKm;
  }

  public UserPreferenceDTO maxDistanceKm(Integer maxDistanceKm) {
    this.maxDistanceKm = maxDistanceKm;
    return this;
  }

  /**
   * Get maxDistanceKm
   * @return maxDistanceKm
   */
  
  @Schema(name = "maxDistanceKm", example = "50", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("maxDistanceKm")
  public Integer getMaxDistanceKm() {
    return maxDistanceKm;
  }

  public void setMaxDistanceKm(Integer maxDistanceKm) {
    this.maxDistanceKm = maxDistanceKm;
  }

  public UserPreferenceDTO interestMatchPriority(Boolean interestMatchPriority) {
    this.interestMatchPriority = interestMatchPriority;
    return this;
  }

  /**
   * Get interestMatchPriority
   * @return interestMatchPriority
   */
  
  @Schema(name = "interestMatchPriority", example = "false", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("interestMatchPriority")
  public Boolean getInterestMatchPriority() {
    return interestMatchPriority;
  }

  public void setInterestMatchPriority(Boolean interestMatchPriority) {
    this.interestMatchPriority = interestMatchPriority;
  }

  public UserPreferenceDTO preferredVenues(List<String> preferredVenues) {
    this.preferredVenues = preferredVenues;
    return this;
  }

  public UserPreferenceDTO addPreferredVenuesItem(String preferredVenuesItem) {
    if (this.preferredVenues == null) {
      this.preferredVenues = new ArrayList<>();
    }
    this.preferredVenues.add(preferredVenuesItem);
    return this;
  }

  /**
   * Get preferredVenues
   * @return preferredVenues
   */
  
  @Schema(name = "preferredVenues", example = "[\"Cafe\",\"Club\"]", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("preferredVenues")
  public List<String> getPreferredVenues() {
    return preferredVenues;
  }

  public void setPreferredVenues(List<String> preferredVenues) {
    this.preferredVenues = preferredVenues;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UserPreferenceDTO userPreferenceDTO = (UserPreferenceDTO) o;
    return Objects.equals(this.minAge, userPreferenceDTO.minAge) &&
        Objects.equals(this.maxAge, userPreferenceDTO.maxAge) &&
        Objects.equals(this.minDistanceKm, userPreferenceDTO.minDistanceKm) &&
        Objects.equals(this.maxDistanceKm, userPreferenceDTO.maxDistanceKm) &&
        Objects.equals(this.interestMatchPriority, userPreferenceDTO.interestMatchPriority) &&
        Objects.equals(this.preferredVenues, userPreferenceDTO.preferredVenues);
  }

  @Override
  public int hashCode() {
    return Objects.hash(minAge, maxAge, minDistanceKm, maxDistanceKm, interestMatchPriority, preferredVenues);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UserPreferenceDTO {\n");
    sb.append("    minAge: ").append(toIndentedString(minAge)).append("\n");
    sb.append("    maxAge: ").append(toIndentedString(maxAge)).append("\n");
    sb.append("    minDistanceKm: ").append(toIndentedString(minDistanceKm)).append("\n");
    sb.append("    maxDistanceKm: ").append(toIndentedString(maxDistanceKm)).append("\n");
    sb.append("    interestMatchPriority: ").append(toIndentedString(interestMatchPriority)).append("\n");
    sb.append("    preferredVenues: ").append(toIndentedString(preferredVenues)).append("\n");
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

