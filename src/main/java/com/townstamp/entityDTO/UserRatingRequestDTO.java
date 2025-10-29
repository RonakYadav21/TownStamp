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
 * DTO for creating a new user rating
 */

@Schema(name = "UserRatingRequestDTO", description = "DTO for creating a new user rating")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T18:10:10.312591100+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class UserRatingRequestDTO {

  private @Nullable Long ratedUserId;

  private @Nullable Integer rating;

  public UserRatingRequestDTO ratedUserId(Long ratedUserId) {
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

  public UserRatingRequestDTO rating(Integer rating) {
    this.rating = rating;
    return this;
  }

  /**
   * Get rating
   * minimum: 1
   * maximum: 5
   * @return rating
   */
  @Min(1) @Max(5) 
  @Schema(name = "rating", example = "4", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("rating")
  public Integer getRating() {
    return rating;
  }

  public void setRating(Integer rating) {
    this.rating = rating;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UserRatingRequestDTO userRatingRequestDTO = (UserRatingRequestDTO) o;
    return Objects.equals(this.ratedUserId, userRatingRequestDTO.ratedUserId) &&
        Objects.equals(this.rating, userRatingRequestDTO.rating);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ratedUserId, rating);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UserRatingRequestDTO {\n");
    sb.append("    ratedUserId: ").append(toIndentedString(ratedUserId)).append("\n");
    sb.append("    rating: ").append(toIndentedString(rating)).append("\n");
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

