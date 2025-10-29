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
 * DTO for returning average rating
 */

@Schema(name = "AverageRatingResponseDTO", description = "DTO for returning average rating")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T17:42:03.647225+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class AverageRatingResponseDTO {

  private @Nullable Long ratedUserId;

  private @Nullable Float averageRating;

  private @Nullable Integer totalRatings;

  public AverageRatingResponseDTO ratedUserId(Long ratedUserId) {
    this.ratedUserId = ratedUserId;
    return this;
  }

  /**
   * Get ratedUserId
   * @return ratedUserId
   */
  
  @Schema(name = "ratedUserId", example = "2", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("ratedUserId")
  public Long getRatedUserId() {
    return ratedUserId;
  }

  public void setRatedUserId(Long ratedUserId) {
    this.ratedUserId = ratedUserId;
  }

  public AverageRatingResponseDTO averageRating(Float averageRating) {
    this.averageRating = averageRating;
    return this;
  }

  /**
   * Get averageRating
   * @return averageRating
   */
  
  @Schema(name = "averageRating", example = "4.2", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("averageRating")
  public Float getAverageRating() {
    return averageRating;
  }

  public void setAverageRating(Float averageRating) {
    this.averageRating = averageRating;
  }

  public AverageRatingResponseDTO totalRatings(Integer totalRatings) {
    this.totalRatings = totalRatings;
    return this;
  }

  /**
   * Get totalRatings
   * @return totalRatings
   */
  
  @Schema(name = "totalRatings", example = "5", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("totalRatings")
  public Integer getTotalRatings() {
    return totalRatings;
  }

  public void setTotalRatings(Integer totalRatings) {
    this.totalRatings = totalRatings;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AverageRatingResponseDTO averageRatingResponseDTO = (AverageRatingResponseDTO) o;
    return Objects.equals(this.ratedUserId, averageRatingResponseDTO.ratedUserId) &&
        Objects.equals(this.averageRating, averageRatingResponseDTO.averageRating) &&
        Objects.equals(this.totalRatings, averageRatingResponseDTO.totalRatings);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ratedUserId, averageRating, totalRatings);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AverageRatingResponseDTO {\n");
    sb.append("    ratedUserId: ").append(toIndentedString(ratedUserId)).append("\n");
    sb.append("    averageRating: ").append(toIndentedString(averageRating)).append("\n");
    sb.append("    totalRatings: ").append(toIndentedString(totalRatings)).append("\n");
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

