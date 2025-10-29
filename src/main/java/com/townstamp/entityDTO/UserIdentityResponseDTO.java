package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * DTO containing only required user identity data
 */

@Schema(name = "UserIdentityResponseDTO", description = "DTO containing only required user identity data")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T14:38:18.573497500+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class UserIdentityResponseDTO {

  private @Nullable Long userId;

  private @Nullable String aadharUrl;

  private @Nullable String faceImageUrl;

  private @Nullable String voiceRecordingUrl;

  /**
   * User verification status
   */
  public enum VerifiedEnum {
    PENDING("PENDING"),
    
    APPROVED("APPROVED"),
    
    REJECTED("REJECTED");

    private String value;

    VerifiedEnum(String value) {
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
    public static VerifiedEnum fromValue(String value) {
      for (VerifiedEnum b : VerifiedEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private @Nullable VerifiedEnum verified;

  public UserIdentityResponseDTO userId(Long userId) {
    this.userId = userId;
    return this;
  }

  /**
   * ID of the user
   * @return userId
   */
  
  @Schema(name = "userId", example = "3", description = "ID of the user", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("userId")
  public Long getUserId() {
    return userId;
  }

  public void setUserId(Long userId) {
    this.userId = userId;
  }

  public UserIdentityResponseDTO aadharUrl(String aadharUrl) {
    this.aadharUrl = aadharUrl;
    return this;
  }

  /**
   * URL of the user's Aadhaar card image
   * @return aadharUrl
   */
  
  @Schema(name = "aadharUrl", example = "https://res.cloudinary.com/demo/image/upload/v1234/aadhar/example.jpg", description = "URL of the user's Aadhaar card image", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("aadharUrl")
  public String getAadharUrl() {
    return aadharUrl;
  }

  public void setAadharUrl(String aadharUrl) {
    this.aadharUrl = aadharUrl;
  }

  public UserIdentityResponseDTO faceImageUrl(String faceImageUrl) {
    this.faceImageUrl = faceImageUrl;
    return this;
  }

  /**
   * URL of the user's face image
   * @return faceImageUrl
   */
  
  @Schema(name = "faceImageUrl", example = "https://res.cloudinary.com/demo/image/upload/v1234/face/example.jpg", description = "URL of the user's face image", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("faceImageUrl")
  public String getFaceImageUrl() {
    return faceImageUrl;
  }

  public void setFaceImageUrl(String faceImageUrl) {
    this.faceImageUrl = faceImageUrl;
  }

  public UserIdentityResponseDTO voiceRecordingUrl(String voiceRecordingUrl) {
    this.voiceRecordingUrl = voiceRecordingUrl;
    return this;
  }

  /**
   * URL of the user's voice recording
   * @return voiceRecordingUrl
   */
  
  @Schema(name = "voiceRecordingUrl", example = "https://res.cloudinary.com/demo/video/upload/v1234/voice/example.mp3", description = "URL of the user's voice recording", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("voiceRecordingUrl")
  public String getVoiceRecordingUrl() {
    return voiceRecordingUrl;
  }

  public void setVoiceRecordingUrl(String voiceRecordingUrl) {
    this.voiceRecordingUrl = voiceRecordingUrl;
  }

  public UserIdentityResponseDTO verified(VerifiedEnum verified) {
    this.verified = verified;
    return this;
  }

  /**
   * User verification status
   * @return verified
   */
  
  @Schema(name = "verified", example = "PENDING", description = "User verification status", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("verified")
  public VerifiedEnum getVerified() {
    return verified;
  }

  public void setVerified(VerifiedEnum verified) {
    this.verified = verified;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UserIdentityResponseDTO userIdentityResponseDTO = (UserIdentityResponseDTO) o;
    return Objects.equals(this.userId, userIdentityResponseDTO.userId) &&
        Objects.equals(this.aadharUrl, userIdentityResponseDTO.aadharUrl) &&
        Objects.equals(this.faceImageUrl, userIdentityResponseDTO.faceImageUrl) &&
        Objects.equals(this.voiceRecordingUrl, userIdentityResponseDTO.voiceRecordingUrl) &&
        Objects.equals(this.verified, userIdentityResponseDTO.verified);
  }

  @Override
  public int hashCode() {
    return Objects.hash(userId, aadharUrl, faceImageUrl, voiceRecordingUrl, verified);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UserIdentityResponseDTO {\n");
    sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
    sb.append("    aadharUrl: ").append(toIndentedString(aadharUrl)).append("\n");
    sb.append("    faceImageUrl: ").append(toIndentedString(faceImageUrl)).append("\n");
    sb.append("    voiceRecordingUrl: ").append(toIndentedString(voiceRecordingUrl)).append("\n");
    sb.append("    verified: ").append(toIndentedString(verified)).append("\n");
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

