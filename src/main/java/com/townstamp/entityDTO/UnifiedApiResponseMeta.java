package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * UnifiedApiResponseMeta
 */

@JsonTypeName("UnifiedApiResponse_meta")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T17:24:41.728558800+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class UnifiedApiResponseMeta {

  private @Nullable String error;

  private @Nullable String httpResponse;

  private @Nullable Integer responseCode;

  public UnifiedApiResponseMeta error(String error) {
    this.error = error;
    return this;
  }

  /**
   * Get error
   * @return error
   */
  
  @Schema(name = "error", example = "SUCCESS", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("error")
  public String getError() {
    return error;
  }

  public void setError(String error) {
    this.error = error;
  }

  public UnifiedApiResponseMeta httpResponse(String httpResponse) {
    this.httpResponse = httpResponse;
    return this;
  }

  /**
   * Get httpResponse
   * @return httpResponse
   */
  
  @Schema(name = "httpResponse", example = "OK", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("httpResponse")
  public String getHttpResponse() {
    return httpResponse;
  }

  public void setHttpResponse(String httpResponse) {
    this.httpResponse = httpResponse;
  }

  public UnifiedApiResponseMeta responseCode(Integer responseCode) {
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

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UnifiedApiResponseMeta unifiedApiResponseMeta = (UnifiedApiResponseMeta) o;
    return Objects.equals(this.error, unifiedApiResponseMeta.error) &&
        Objects.equals(this.httpResponse, unifiedApiResponseMeta.httpResponse) &&
        Objects.equals(this.responseCode, unifiedApiResponseMeta.responseCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(error, httpResponse, responseCode);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UnifiedApiResponseMeta {\n");
    sb.append("    error: ").append(toIndentedString(error)).append("\n");
    sb.append("    httpResponse: ").append(toIndentedString(httpResponse)).append("\n");
    sb.append("    responseCode: ").append(toIndentedString(responseCode)).append("\n");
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

