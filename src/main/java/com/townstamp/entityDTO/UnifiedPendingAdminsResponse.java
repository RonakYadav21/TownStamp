package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.townstamp.entityDTO.AdminResponseDto;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * UnifiedPendingAdminsResponse
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T14:38:19.966333700+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class UnifiedPendingAdminsResponse {

  private @Nullable Integer responseCode;

  private @Nullable String message;

  @Valid
  private List<@Valid AdminResponseDto> data = new ArrayList<>();

  public UnifiedPendingAdminsResponse responseCode(Integer responseCode) {
    this.responseCode = responseCode;
    return this;
  }

  /**
   * Get responseCode
   * @return responseCode
   */
  
  @Schema(name = "responseCode", example = "200", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("responseCode")
  public Integer getResponseCode() {
    return responseCode;
  }

  public void setResponseCode(Integer responseCode) {
    this.responseCode = responseCode;
  }

  public UnifiedPendingAdminsResponse message(String message) {
    this.message = message;
    return this;
  }

  /**
   * Get message
   * @return message
   */
  
  @Schema(name = "message", example = "List of pending admins retrieved successfully", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("message")
  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public UnifiedPendingAdminsResponse data(List<@Valid AdminResponseDto> data) {
    this.data = data;
    return this;
  }

  public UnifiedPendingAdminsResponse addDataItem(AdminResponseDto dataItem) {
    if (this.data == null) {
      this.data = new ArrayList<>();
    }
    this.data.add(dataItem);
    return this;
  }

  /**
   * Get data
   * @return data
   */
  @Valid 
  @Schema(name = "data", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("data")
  public List<@Valid AdminResponseDto> getData() {
    return data;
  }

  public void setData(List<@Valid AdminResponseDto> data) {
    this.data = data;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UnifiedPendingAdminsResponse unifiedPendingAdminsResponse = (UnifiedPendingAdminsResponse) o;
    return Objects.equals(this.responseCode, unifiedPendingAdminsResponse.responseCode) &&
        Objects.equals(this.message, unifiedPendingAdminsResponse.message) &&
        Objects.equals(this.data, unifiedPendingAdminsResponse.data);
  }

  @Override
  public int hashCode() {
    return Objects.hash(responseCode, message, data);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UnifiedPendingAdminsResponse {\n");
    sb.append("    responseCode: ").append(toIndentedString(responseCode)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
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

