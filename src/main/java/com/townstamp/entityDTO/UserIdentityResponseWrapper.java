package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UserIdentityResponseDTO;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * Wrapper for API response returning the DTO
 */

@Schema(name = "UserIdentityResponseWrapper", description = "Wrapper for API response returning the DTO")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T14:38:18.573497500+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class UserIdentityResponseWrapper {

  private @Nullable ErrorResponse meta;

  private @Nullable UserIdentityResponseDTO data;

  public UserIdentityResponseWrapper meta(ErrorResponse meta) {
    this.meta = meta;
    return this;
  }

  /**
   * Get meta
   * @return meta
   */
  @Valid 
  @Schema(name = "meta", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("meta")
  public ErrorResponse getMeta() {
    return meta;
  }

  public void setMeta(ErrorResponse meta) {
    this.meta = meta;
  }

  public UserIdentityResponseWrapper data(UserIdentityResponseDTO data) {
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
  public UserIdentityResponseDTO getData() {
    return data;
  }

  public void setData(UserIdentityResponseDTO data) {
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
    UserIdentityResponseWrapper userIdentityResponseWrapper = (UserIdentityResponseWrapper) o;
    return Objects.equals(this.meta, userIdentityResponseWrapper.meta) &&
        Objects.equals(this.data, userIdentityResponseWrapper.data);
  }

  @Override
  public int hashCode() {
    return Objects.hash(meta, data);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UserIdentityResponseWrapper {\n");
    sb.append("    meta: ").append(toIndentedString(meta)).append("\n");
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

