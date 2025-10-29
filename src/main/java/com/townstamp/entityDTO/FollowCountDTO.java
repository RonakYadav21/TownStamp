package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import org.springframework.lang.Nullable;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * FollowCountDTO
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T16:52:46.958324900+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class FollowCountDTO implements UnifiedApiResponseData {

  private @Nullable Integer followersCount;

  private @Nullable Integer followingCount;

  public FollowCountDTO followersCount(Integer followersCount) {
    this.followersCount = followersCount;
    return this;
  }

  /**
   * Get followersCount
   * @return followersCount
   */
  
  @Schema(name = "followersCount", example = "120", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("followersCount")
  public Integer getFollowersCount() {
    return followersCount;
  }

  public void setFollowersCount(Integer followersCount) {
    this.followersCount = followersCount;
  }

  public FollowCountDTO followingCount(Integer followingCount) {
    this.followingCount = followingCount;
    return this;
  }

  /**
   * Get followingCount
   * @return followingCount
   */
  
  @Schema(name = "followingCount", example = "200", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("followingCount")
  public Integer getFollowingCount() {
    return followingCount;
  }

  public void setFollowingCount(Integer followingCount) {
    this.followingCount = followingCount;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FollowCountDTO followCountDTO = (FollowCountDTO) o;
    return Objects.equals(this.followersCount, followCountDTO.followersCount) &&
        Objects.equals(this.followingCount, followCountDTO.followingCount);
  }

  @Override
  public int hashCode() {
    return Objects.hash(followersCount, followingCount);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FollowCountDTO {\n");
    sb.append("    followersCount: ").append(toIndentedString(followersCount)).append("\n");
    sb.append("    followingCount: ").append(toIndentedString(followingCount)).append("\n");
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

