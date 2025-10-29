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
 * DTO for creating or updating user subscription
 */

@Schema(name = "UserSubscriptionDTO", description = "DTO for creating or updating user subscription")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T17:24:43.563785100+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class UserSubscriptionDTO {

  private @Nullable Long planId;

  private @Nullable Boolean autoRenew;

  public UserSubscriptionDTO planId(Long planId) {
    this.planId = planId;
    return this;
  }

  /**
   * Get planId
   * @return planId
   */
  
  @Schema(name = "planId", example = "2", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("planId")
  public Long getPlanId() {
    return planId;
  }

  public void setPlanId(Long planId) {
    this.planId = planId;
  }

  public UserSubscriptionDTO autoRenew(Boolean autoRenew) {
    this.autoRenew = autoRenew;
    return this;
  }

  /**
   * Get autoRenew
   * @return autoRenew
   */
  
  @Schema(name = "autoRenew", example = "false", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("autoRenew")
  public Boolean getAutoRenew() {
    return autoRenew;
  }

  public void setAutoRenew(Boolean autoRenew) {
    this.autoRenew = autoRenew;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UserSubscriptionDTO userSubscriptionDTO = (UserSubscriptionDTO) o;
    return Objects.equals(this.planId, userSubscriptionDTO.planId) &&
        Objects.equals(this.autoRenew, userSubscriptionDTO.autoRenew);
  }

  @Override
  public int hashCode() {
    return Objects.hash(planId, autoRenew);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UserSubscriptionDTO {\n");
    sb.append("    planId: ").append(toIndentedString(planId)).append("\n");
    sb.append("    autoRenew: ").append(toIndentedString(autoRenew)).append("\n");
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

