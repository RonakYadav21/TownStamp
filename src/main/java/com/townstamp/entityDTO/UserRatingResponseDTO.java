package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * DTO for returning rating details
 */

@Schema(name = "UserRatingResponseDTO", description = "DTO for returning rating details")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T18:10:10.312591100+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class UserRatingResponseDTO {

  private @Nullable Long id;

  private @Nullable Long ratedUserId;

  private @Nullable Integer rating;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private @Nullable LocalDateTime createdAt;

  public UserRatingResponseDTO id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */
  
  @Schema(name = "id", example = "10", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("id")
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public UserRatingResponseDTO ratedUserId(Long ratedUserId) {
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

  public UserRatingResponseDTO rating(Integer rating) {
    this.rating = rating;
    return this;
  }

  /**
   * Get rating
   * @return rating
   */
  
  @Schema(name = "rating", example = "4", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("rating")
  public Integer getRating() {
    return rating;
  }

  public void setRating(Integer rating) {
    this.rating = rating;
  }

  public UserRatingResponseDTO createdAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Get createdAt
   * @return createdAt
   */
  @Valid 
  @Schema(name = "createdAt", example = "2025-10-29T12:45Z", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("createdAt")
  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UserRatingResponseDTO userRatingResponseDTO = (UserRatingResponseDTO) o;
    return Objects.equals(this.id, userRatingResponseDTO.id) &&
        Objects.equals(this.ratedUserId, userRatingResponseDTO.ratedUserId) &&
        Objects.equals(this.rating, userRatingResponseDTO.rating) &&
        Objects.equals(this.createdAt, userRatingResponseDTO.createdAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, ratedUserId, rating, createdAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UserRatingResponseDTO {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    ratedUserId: ").append(toIndentedString(ratedUserId)).append("\n");
    sb.append("    rating: ").append(toIndentedString(rating)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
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

