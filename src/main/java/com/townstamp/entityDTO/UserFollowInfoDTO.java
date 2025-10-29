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
 * UserFollowInfoDTO
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T16:52:46.958324900+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class UserFollowInfoDTO {

  private @Nullable Long userId;

  private @Nullable String name;

  private @Nullable String profileImage;

  private @Nullable Boolean isFollowing;

  public UserFollowInfoDTO userId(Long userId) {
    this.userId = userId;
    return this;
  }

  /**
   * Get userId
   * @return userId
   */
  
  @Schema(name = "userId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("userId")
  public Long getUserId() {
    return userId;
  }

  public void setUserId(Long userId) {
    this.userId = userId;
  }

  public UserFollowInfoDTO name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
   */
  
  @Schema(name = "name", example = "John Doe", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public UserFollowInfoDTO profileImage(String profileImage) {
    this.profileImage = profileImage;
    return this;
  }

  /**
   * Get profileImage
   * @return profileImage
   */
  
  @Schema(name = "profileImage", example = "https://cdn.example.com/john.jpg", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("profileImage")
  public String getProfileImage() {
    return profileImage;
  }

  public void setProfileImage(String profileImage) {
    this.profileImage = profileImage;
  }

  public UserFollowInfoDTO isFollowing(Boolean isFollowing) {
    this.isFollowing = isFollowing;
    return this;
  }

  /**
   * Get isFollowing
   * @return isFollowing
   */
  
  @Schema(name = "isFollowing", example = "true", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("isFollowing")
  public Boolean getIsFollowing() {
    return isFollowing;
  }

  public void setIsFollowing(Boolean isFollowing) {
    this.isFollowing = isFollowing;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UserFollowInfoDTO userFollowInfoDTO = (UserFollowInfoDTO) o;
    return Objects.equals(this.userId, userFollowInfoDTO.userId) &&
        Objects.equals(this.name, userFollowInfoDTO.name) &&
        Objects.equals(this.profileImage, userFollowInfoDTO.profileImage) &&
        Objects.equals(this.isFollowing, userFollowInfoDTO.isFollowing);
  }

  @Override
  public int hashCode() {
    return Objects.hash(userId, name, profileImage, isFollowing);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UserFollowInfoDTO {\n");
    sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    profileImage: ").append(toIndentedString(profileImage)).append("\n");
    sb.append("    isFollowing: ").append(toIndentedString(isFollowing)).append("\n");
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

