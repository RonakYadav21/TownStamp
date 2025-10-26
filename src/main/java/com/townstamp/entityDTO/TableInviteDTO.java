package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import org.springframework.lang.Nullable;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonValue;
import java.time.LocalDate;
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
 * TableInviteDTO
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-26T11:53:11.532549200+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class TableInviteDTO implements UnifiedApiResponseData, UnifiedApiResponseDataOneOfInner {

  private @Nullable Integer invitedUserId;

  public TableInviteDTO invitedUserId(Integer invitedUserId) {
    this.invitedUserId = invitedUserId;
    return this;
  }

  /**
   * Get invitedUserId
   * @return invitedUserId
   */
  
  @Schema(name = "invitedUserId", example = "12", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("invitedUserId")
  public Integer getInvitedUserId() {
    return invitedUserId;
  }

  public void setInvitedUserId(Integer invitedUserId) {
    this.invitedUserId = invitedUserId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TableInviteDTO tableInviteDTO = (TableInviteDTO) o;
    return Objects.equals(this.invitedUserId, tableInviteDTO.invitedUserId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(invitedUserId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TableInviteDTO {\n");
    sb.append("    invitedUserId: ").append(toIndentedString(invitedUserId)).append("\n");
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

