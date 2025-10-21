package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import org.springframework.lang.Nullable;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.List;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * SubscriptionPlan
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-20T01:14:21.332403200+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class SubscriptionPlan implements UnifiedApiResponseData {

  private @Nullable Integer id;

  private @Nullable String planName;

  private @Nullable Float price;

  private @Nullable Integer durationInDays;

  private @Nullable Integer maxRightSwipes;

  private @Nullable Integer maxLeftSwipes;

  private @Nullable Integer maxTableCreation;

  private @Nullable Boolean canLeftSwipe;

  private @Nullable Boolean canSeeWhoFollowed;

  private @Nullable String featureUnlocks;

  private @Nullable Boolean isActive;

  public SubscriptionPlan id(Integer id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */
  
  @Schema(name = "id", example = "1", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("id")
  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public SubscriptionPlan planName(String planName) {
    this.planName = planName;
    return this;
  }

  /**
   * Get planName
   * @return planName
   */
  
  @Schema(name = "planName", example = "Premium", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("planName")
  public String getPlanName() {
    return planName;
  }

  public void setPlanName(String planName) {
    this.planName = planName;
  }

  public SubscriptionPlan price(Float price) {
    this.price = price;
    return this;
  }

  /**
   * Get price
   * @return price
   */
  
  @Schema(name = "price", example = "500", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("price")
  public Float getPrice() {
    return price;
  }

  public void setPrice(Float price) {
    this.price = price;
  }

  public SubscriptionPlan durationInDays(Integer durationInDays) {
    this.durationInDays = durationInDays;
    return this;
  }

  /**
   * Get durationInDays
   * @return durationInDays
   */
  
  @Schema(name = "durationInDays", example = "30", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("durationInDays")
  public Integer getDurationInDays() {
    return durationInDays;
  }

  public void setDurationInDays(Integer durationInDays) {
    this.durationInDays = durationInDays;
  }

  public SubscriptionPlan maxRightSwipes(Integer maxRightSwipes) {
    this.maxRightSwipes = maxRightSwipes;
    return this;
  }

  /**
   * Get maxRightSwipes
   * @return maxRightSwipes
   */
  
  @Schema(name = "maxRightSwipes", example = "40", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("maxRightSwipes")
  public Integer getMaxRightSwipes() {
    return maxRightSwipes;
  }

  public void setMaxRightSwipes(Integer maxRightSwipes) {
    this.maxRightSwipes = maxRightSwipes;
  }

  public SubscriptionPlan maxLeftSwipes(Integer maxLeftSwipes) {
    this.maxLeftSwipes = maxLeftSwipes;
    return this;
  }

  /**
   * Get maxLeftSwipes
   * @return maxLeftSwipes
   */
  
  @Schema(name = "maxLeftSwipes", example = "10", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("maxLeftSwipes")
  public Integer getMaxLeftSwipes() {
    return maxLeftSwipes;
  }

  public void setMaxLeftSwipes(Integer maxLeftSwipes) {
    this.maxLeftSwipes = maxLeftSwipes;
  }

  public SubscriptionPlan maxTableCreation(Integer maxTableCreation) {
    this.maxTableCreation = maxTableCreation;
    return this;
  }

  /**
   * Get maxTableCreation
   * @return maxTableCreation
   */
  
  @Schema(name = "maxTableCreation", example = "6", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("maxTableCreation")
  public Integer getMaxTableCreation() {
    return maxTableCreation;
  }

  public void setMaxTableCreation(Integer maxTableCreation) {
    this.maxTableCreation = maxTableCreation;
  }

  public SubscriptionPlan canLeftSwipe(Boolean canLeftSwipe) {
    this.canLeftSwipe = canLeftSwipe;
    return this;
  }

  /**
   * Get canLeftSwipe
   * @return canLeftSwipe
   */
  
  @Schema(name = "canLeftSwipe", example = "true", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("canLeftSwipe")
  public Boolean getCanLeftSwipe() {
    return canLeftSwipe;
  }

  public void setCanLeftSwipe(Boolean canLeftSwipe) {
    this.canLeftSwipe = canLeftSwipe;
  }

  public SubscriptionPlan canSeeWhoFollowed(Boolean canSeeWhoFollowed) {
    this.canSeeWhoFollowed = canSeeWhoFollowed;
    return this;
  }

  /**
   * Get canSeeWhoFollowed
   * @return canSeeWhoFollowed
   */
  
  @Schema(name = "canSeeWhoFollowed", example = "true", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("canSeeWhoFollowed")
  public Boolean getCanSeeWhoFollowed() {
    return canSeeWhoFollowed;
  }

  public void setCanSeeWhoFollowed(Boolean canSeeWhoFollowed) {
    this.canSeeWhoFollowed = canSeeWhoFollowed;
  }

  public SubscriptionPlan featureUnlocks(String featureUnlocks) {
    this.featureUnlocks = featureUnlocks;
    return this;
  }

  /**
   * Get featureUnlocks
   * @return featureUnlocks
   */
  
  @Schema(name = "featureUnlocks", example = "Extended visibility, premium badge, boost profile", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("featureUnlocks")
  public String getFeatureUnlocks() {
    return featureUnlocks;
  }

  public void setFeatureUnlocks(String featureUnlocks) {
    this.featureUnlocks = featureUnlocks;
  }

  public SubscriptionPlan isActive(Boolean isActive) {
    this.isActive = isActive;
    return this;
  }

  /**
   * Get isActive
   * @return isActive
   */
  
  @Schema(name = "isActive", example = "true", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("isActive")
  public Boolean getIsActive() {
    return isActive;
  }

  public void setIsActive(Boolean isActive) {
    this.isActive = isActive;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SubscriptionPlan subscriptionPlan = (SubscriptionPlan) o;
    return Objects.equals(this.id, subscriptionPlan.id) &&
        Objects.equals(this.planName, subscriptionPlan.planName) &&
        Objects.equals(this.price, subscriptionPlan.price) &&
        Objects.equals(this.durationInDays, subscriptionPlan.durationInDays) &&
        Objects.equals(this.maxRightSwipes, subscriptionPlan.maxRightSwipes) &&
        Objects.equals(this.maxLeftSwipes, subscriptionPlan.maxLeftSwipes) &&
        Objects.equals(this.maxTableCreation, subscriptionPlan.maxTableCreation) &&
        Objects.equals(this.canLeftSwipe, subscriptionPlan.canLeftSwipe) &&
        Objects.equals(this.canSeeWhoFollowed, subscriptionPlan.canSeeWhoFollowed) &&
        Objects.equals(this.featureUnlocks, subscriptionPlan.featureUnlocks) &&
        Objects.equals(this.isActive, subscriptionPlan.isActive);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, planName, price, durationInDays, maxRightSwipes, maxLeftSwipes, maxTableCreation, canLeftSwipe, canSeeWhoFollowed, featureUnlocks, isActive);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SubscriptionPlan {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    planName: ").append(toIndentedString(planName)).append("\n");
    sb.append("    price: ").append(toIndentedString(price)).append("\n");
    sb.append("    durationInDays: ").append(toIndentedString(durationInDays)).append("\n");
    sb.append("    maxRightSwipes: ").append(toIndentedString(maxRightSwipes)).append("\n");
    sb.append("    maxLeftSwipes: ").append(toIndentedString(maxLeftSwipes)).append("\n");
    sb.append("    maxTableCreation: ").append(toIndentedString(maxTableCreation)).append("\n");
    sb.append("    canLeftSwipe: ").append(toIndentedString(canLeftSwipe)).append("\n");
    sb.append("    canSeeWhoFollowed: ").append(toIndentedString(canSeeWhoFollowed)).append("\n");
    sb.append("    featureUnlocks: ").append(toIndentedString(featureUnlocks)).append("\n");
    sb.append("    isActive: ").append(toIndentedString(isActive)).append("\n");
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

