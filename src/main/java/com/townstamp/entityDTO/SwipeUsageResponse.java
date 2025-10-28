package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.time.LocalDate;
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
 * SwipeUsageResponse
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-28T01:58:38.896803500+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class SwipeUsageResponse {

  private @Nullable Long userId;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private @Nullable LocalDate date;

  private @Nullable Integer usedRightSwipes;

  private @Nullable Integer usedLeftSwipes;

  private @Nullable Integer remainingRightSwipes;

  private @Nullable Integer remainingLeftSwipes;

  public SwipeUsageResponse userId(Long userId) {
    this.userId = userId;
    return this;
  }

  /**
   * Get userId
   * @return userId
   */
  
  @Schema(name = "userId", example = "12", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("userId")
  public Long getUserId() {
    return userId;
  }

  public void setUserId(Long userId) {
    this.userId = userId;
  }

  public SwipeUsageResponse date(LocalDate date) {
    this.date = date;
    return this;
  }

  /**
   * Get date
   * @return date
   */
  @Valid 
  @Schema(name = "date", example = "Tue Oct 28 05:30:00 IST 2025", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("date")
  public LocalDate getDate() {
    return date;
  }

  public void setDate(LocalDate date) {
    this.date = date;
  }

  public SwipeUsageResponse usedRightSwipes(Integer usedRightSwipes) {
    this.usedRightSwipes = usedRightSwipes;
    return this;
  }

  /**
   * Get usedRightSwipes
   * @return usedRightSwipes
   */
  
  @Schema(name = "usedRightSwipes", example = "5", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("usedRightSwipes")
  public Integer getUsedRightSwipes() {
    return usedRightSwipes;
  }

  public void setUsedRightSwipes(Integer usedRightSwipes) {
    this.usedRightSwipes = usedRightSwipes;
  }

  public SwipeUsageResponse usedLeftSwipes(Integer usedLeftSwipes) {
    this.usedLeftSwipes = usedLeftSwipes;
    return this;
  }

  /**
   * Get usedLeftSwipes
   * @return usedLeftSwipes
   */
  
  @Schema(name = "usedLeftSwipes", example = "2", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("usedLeftSwipes")
  public Integer getUsedLeftSwipes() {
    return usedLeftSwipes;
  }

  public void setUsedLeftSwipes(Integer usedLeftSwipes) {
    this.usedLeftSwipes = usedLeftSwipes;
  }

  public SwipeUsageResponse remainingRightSwipes(Integer remainingRightSwipes) {
    this.remainingRightSwipes = remainingRightSwipes;
    return this;
  }

  /**
   * Get remainingRightSwipes
   * @return remainingRightSwipes
   */
  
  @Schema(name = "remainingRightSwipes", example = "45", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("remainingRightSwipes")
  public Integer getRemainingRightSwipes() {
    return remainingRightSwipes;
  }

  public void setRemainingRightSwipes(Integer remainingRightSwipes) {
    this.remainingRightSwipes = remainingRightSwipes;
  }

  public SwipeUsageResponse remainingLeftSwipes(Integer remainingLeftSwipes) {
    this.remainingLeftSwipes = remainingLeftSwipes;
    return this;
  }

  /**
   * Get remainingLeftSwipes
   * @return remainingLeftSwipes
   */
  
  @Schema(name = "remainingLeftSwipes", example = "18", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("remainingLeftSwipes")
  public Integer getRemainingLeftSwipes() {
    return remainingLeftSwipes;
  }

  public void setRemainingLeftSwipes(Integer remainingLeftSwipes) {
    this.remainingLeftSwipes = remainingLeftSwipes;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SwipeUsageResponse swipeUsageResponse = (SwipeUsageResponse) o;
    return Objects.equals(this.userId, swipeUsageResponse.userId) &&
        Objects.equals(this.date, swipeUsageResponse.date) &&
        Objects.equals(this.usedRightSwipes, swipeUsageResponse.usedRightSwipes) &&
        Objects.equals(this.usedLeftSwipes, swipeUsageResponse.usedLeftSwipes) &&
        Objects.equals(this.remainingRightSwipes, swipeUsageResponse.remainingRightSwipes) &&
        Objects.equals(this.remainingLeftSwipes, swipeUsageResponse.remainingLeftSwipes);
  }

  @Override
  public int hashCode() {
    return Objects.hash(userId, date, usedRightSwipes, usedLeftSwipes, remainingRightSwipes, remainingLeftSwipes);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SwipeUsageResponse {\n");
    sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
    sb.append("    date: ").append(toIndentedString(date)).append("\n");
    sb.append("    usedRightSwipes: ").append(toIndentedString(usedRightSwipes)).append("\n");
    sb.append("    usedLeftSwipes: ").append(toIndentedString(usedLeftSwipes)).append("\n");
    sb.append("    remainingRightSwipes: ").append(toIndentedString(remainingRightSwipes)).append("\n");
    sb.append("    remainingLeftSwipes: ").append(toIndentedString(remainingLeftSwipes)).append("\n");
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

