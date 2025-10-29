package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.lang.Nullable;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.List;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * FollowDTO
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T16:52:46.958324900+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class FollowDTO implements UnifiedApiResponseData {

  private @Nullable Long id;

  private @Nullable Long followerId;

  private @Nullable Long followingId;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private @Nullable LocalDateTime createdAt;

  public FollowDTO id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */
  
  @Schema(name = "id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("id")
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public FollowDTO followerId(Long followerId) {
    this.followerId = followerId;
    return this;
  }

  /**
   * Get followerId
   * @return followerId
   */
  
  @Schema(name = "followerId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("followerId")
  public Long getFollowerId() {
    return followerId;
  }

  public void setFollowerId(Long followerId) {
    this.followerId = followerId;
  }

  public FollowDTO followingId(Long followingId) {
    this.followingId = followingId;
    return this;
  }

  /**
   * Get followingId
   * @return followingId
   */
  
  @Schema(name = "followingId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("followingId")
  public Long getFollowingId() {
    return followingId;
  }

  public void setFollowingId(Long followingId) {
    this.followingId = followingId;
  }

  public FollowDTO createdAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Get createdAt
   * @return createdAt
   */
  @Valid 
  @Schema(name = "createdAt", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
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
    FollowDTO followDTO = (FollowDTO) o;
    return Objects.equals(this.id, followDTO.id) &&
        Objects.equals(this.followerId, followDTO.followerId) &&
        Objects.equals(this.followingId, followDTO.followingId) &&
        Objects.equals(this.createdAt, followDTO.createdAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, followerId, followingId, createdAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FollowDTO {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    followerId: ").append(toIndentedString(followerId)).append("\n");
    sb.append("    followingId: ").append(toIndentedString(followingId)).append("\n");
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

