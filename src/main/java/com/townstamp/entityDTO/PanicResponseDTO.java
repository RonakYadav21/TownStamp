package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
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
 * DTO returned after panic alert is sent
 */

@Schema(name = "PanicResponseDTO", description = "DTO returned after panic alert is sent")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T15:16:17.679811400+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class PanicResponseDTO {

  private @Nullable String message;

  @Valid
  private List<String> notifiedContacts = new ArrayList<>();

  private @Nullable Double latitude;

  private @Nullable Double longitude;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private @Nullable LocalDateTime timestamp;

  public PanicResponseDTO message(String message) {
    this.message = message;
    return this;
  }

  /**
   * Get message
   * @return message
   */
  
  @Schema(name = "message", example = "Panic alert sent successfully to 3 contacts", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("message")
  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public PanicResponseDTO notifiedContacts(List<String> notifiedContacts) {
    this.notifiedContacts = notifiedContacts;
    return this;
  }

  public PanicResponseDTO addNotifiedContactsItem(String notifiedContactsItem) {
    if (this.notifiedContacts == null) {
      this.notifiedContacts = new ArrayList<>();
    }
    this.notifiedContacts.add(notifiedContactsItem);
    return this;
  }

  /**
   * Get notifiedContacts
   * @return notifiedContacts
   */
  
  @Schema(name = "notifiedContacts", example = "[\"+919876543210\",\"+919812345678\",\"+919800012345\"]", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("notifiedContacts")
  public List<String> getNotifiedContacts() {
    return notifiedContacts;
  }

  public void setNotifiedContacts(List<String> notifiedContacts) {
    this.notifiedContacts = notifiedContacts;
  }

  public PanicResponseDTO latitude(Double latitude) {
    this.latitude = latitude;
    return this;
  }

  /**
   * Get latitude
   * @return latitude
   */
  
  @Schema(name = "latitude", example = "28.6139", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("latitude")
  public Double getLatitude() {
    return latitude;
  }

  public void setLatitude(Double latitude) {
    this.latitude = latitude;
  }

  public PanicResponseDTO longitude(Double longitude) {
    this.longitude = longitude;
    return this;
  }

  /**
   * Get longitude
   * @return longitude
   */
  
  @Schema(name = "longitude", example = "77.209", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("longitude")
  public Double getLongitude() {
    return longitude;
  }

  public void setLongitude(Double longitude) {
    this.longitude = longitude;
  }

  public PanicResponseDTO timestamp(LocalDateTime timestamp) {
    this.timestamp = timestamp;
    return this;
  }

  /**
   * Get timestamp
   * @return timestamp
   */
  @Valid 
  @Schema(name = "timestamp", example = "2025-10-29T14:20Z", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("timestamp")
  public LocalDateTime getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(LocalDateTime timestamp) {
    this.timestamp = timestamp;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PanicResponseDTO panicResponseDTO = (PanicResponseDTO) o;
    return Objects.equals(this.message, panicResponseDTO.message) &&
        Objects.equals(this.notifiedContacts, panicResponseDTO.notifiedContacts) &&
        Objects.equals(this.latitude, panicResponseDTO.latitude) &&
        Objects.equals(this.longitude, panicResponseDTO.longitude) &&
        Objects.equals(this.timestamp, panicResponseDTO.timestamp);
  }

  @Override
  public int hashCode() {
    return Objects.hash(message, notifiedContacts, latitude, longitude, timestamp);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PanicResponseDTO {\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    notifiedContacts: ").append(toIndentedString(notifiedContacts)).append("\n");
    sb.append("    latitude: ").append(toIndentedString(latitude)).append("\n");
    sb.append("    longitude: ").append(toIndentedString(longitude)).append("\n");
    sb.append("    timestamp: ").append(toIndentedString(timestamp)).append("\n");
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

