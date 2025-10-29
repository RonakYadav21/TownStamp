package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.townstamp.entityDTO.AdminResponseDtoWithToken;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * UnifiedApiResponseWithToken
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T17:24:44.934479600+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class UnifiedApiResponseWithToken {

  private @Nullable Integer responseCode;

  private @Nullable String message;

  private @Nullable AdminResponseDtoWithToken data;

  public UnifiedApiResponseWithToken responseCode(Integer responseCode) {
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

  public UnifiedApiResponseWithToken message(String message) {
    this.message = message;
    return this;
  }

  /**
   * Get message
   * @return message
   */
  
  @Schema(name = "message", example = "OTP verified successfully", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("message")
  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public UnifiedApiResponseWithToken data(AdminResponseDtoWithToken data) {
    this.data = data;
    return this;
  }

  /**
   * Get data
   * @return data
   */
  @Valid 
  @Schema(name = "data", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("data")
  public AdminResponseDtoWithToken getData() {
    return data;
  }

  public void setData(AdminResponseDtoWithToken data) {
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
    UnifiedApiResponseWithToken unifiedApiResponseWithToken = (UnifiedApiResponseWithToken) o;
    return Objects.equals(this.responseCode, unifiedApiResponseWithToken.responseCode) &&
        Objects.equals(this.message, unifiedApiResponseWithToken.message) &&
        Objects.equals(this.data, unifiedApiResponseWithToken.data);
  }

  @Override
  public int hashCode() {
    return Objects.hash(responseCode, message, data);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UnifiedApiResponseWithToken {\n");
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

