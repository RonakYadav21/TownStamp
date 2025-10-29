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
 * UserIdentity
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T14:38:18.573497500+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class UserIdentity {

  private @Nullable Long id;

  private @Nullable Long userId;

  private @Nullable String aadharFileUrl;

  private @Nullable String faceImageFileUrl;

  private @Nullable String voiceRecordingFileUrl;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private @Nullable LocalDateTime createdAt;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private @Nullable LocalDateTime updatedAt;

  public UserIdentity id(Long id) {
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

  public UserIdentity userId(Long userId) {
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

  public UserIdentity aadharFileUrl(String aadharFileUrl) {
    this.aadharFileUrl = aadharFileUrl;
    return this;
  }

  /**
   * Get aadharFileUrl
   * @return aadharFileUrl
   */
  
  @Schema(name = "aadharFileUrl", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("aadharFileUrl")
  public String getAadharFileUrl() {
    return aadharFileUrl;
  }

  public void setAadharFileUrl(String aadharFileUrl) {
    this.aadharFileUrl = aadharFileUrl;
  }

  public UserIdentity faceImageFileUrl(String faceImageFileUrl) {
    this.faceImageFileUrl = faceImageFileUrl;
    return this;
  }

  /**
   * Get faceImageFileUrl
   * @return faceImageFileUrl
   */
  
  @Schema(name = "faceImageFileUrl", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("faceImageFileUrl")
  public String getFaceImageFileUrl() {
    return faceImageFileUrl;
  }

  public void setFaceImageFileUrl(String faceImageFileUrl) {
    this.faceImageFileUrl = faceImageFileUrl;
  }

  public UserIdentity voiceRecordingFileUrl(String voiceRecordingFileUrl) {
    this.voiceRecordingFileUrl = voiceRecordingFileUrl;
    return this;
  }

  /**
   * Get voiceRecordingFileUrl
   * @return voiceRecordingFileUrl
   */
  
  @Schema(name = "voiceRecordingFileUrl", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("voiceRecordingFileUrl")
  public String getVoiceRecordingFileUrl() {
    return voiceRecordingFileUrl;
  }

  public void setVoiceRecordingFileUrl(String voiceRecordingFileUrl) {
    this.voiceRecordingFileUrl = voiceRecordingFileUrl;
  }

  public UserIdentity createdAt(LocalDateTime createdAt) {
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

  public UserIdentity updatedAt(LocalDateTime updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * Get updatedAt
   * @return updatedAt
   */
  @Valid 
  @Schema(name = "updatedAt", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("updatedAt")
  public LocalDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(LocalDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UserIdentity userIdentity = (UserIdentity) o;
    return Objects.equals(this.id, userIdentity.id) &&
        Objects.equals(this.userId, userIdentity.userId) &&
        Objects.equals(this.aadharFileUrl, userIdentity.aadharFileUrl) &&
        Objects.equals(this.faceImageFileUrl, userIdentity.faceImageFileUrl) &&
        Objects.equals(this.voiceRecordingFileUrl, userIdentity.voiceRecordingFileUrl) &&
        Objects.equals(this.createdAt, userIdentity.createdAt) &&
        Objects.equals(this.updatedAt, userIdentity.updatedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, userId, aadharFileUrl, faceImageFileUrl, voiceRecordingFileUrl, createdAt, updatedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UserIdentity {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
    sb.append("    aadharFileUrl: ").append(toIndentedString(aadharFileUrl)).append("\n");
    sb.append("    faceImageFileUrl: ").append(toIndentedString(faceImageFileUrl)).append("\n");
    sb.append("    voiceRecordingFileUrl: ").append(toIndentedString(voiceRecordingFileUrl)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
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

