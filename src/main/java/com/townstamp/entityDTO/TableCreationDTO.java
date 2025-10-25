package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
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
 * TableCreationDTO
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-22T11:55:44.740645400+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class TableCreationDTO implements UnifiedApiResponseData {

  private @Nullable String description;

  private @Nullable Integer maxMembers;

  private @Nullable String theme;

  private @Nullable String aboutEvent;

  private @Nullable String venueName;

  private @Nullable String venueType;

  private @Nullable String venueAddress;

  private @Nullable String city;

  private @Nullable String state;

  private @Nullable String latitude;

  private @Nullable String longitude;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private @Nullable LocalDate eventDate;

  private @Nullable String eventTime;

  private @Nullable String genderPreference;

  private @Nullable Boolean splitExpense;

  private @Nullable String tableImageUrl;

  private @Nullable Boolean isPremium;

  public TableCreationDTO description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Get description
   * @return description
   */
  
  @Schema(name = "description", example = "Dinner and social meet-up", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("description")
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public TableCreationDTO maxMembers(Integer maxMembers) {
    this.maxMembers = maxMembers;
    return this;
  }

  /**
   * Get maxMembers
   * @return maxMembers
   */
  
  @Schema(name = "maxMembers", example = "6", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("maxMembers")
  public Integer getMaxMembers() {
    return maxMembers;
  }

  public void setMaxMembers(Integer maxMembers) {
    this.maxMembers = maxMembers;
  }

  public TableCreationDTO theme(String theme) {
    this.theme = theme;
    return this;
  }

  /**
   * Get theme
   * @return theme
   */
  
  @Schema(name = "theme", example = "Romantic Evening", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("theme")
  public String getTheme() {
    return theme;
  }

  public void setTheme(String theme) {
    this.theme = theme;
  }

  public TableCreationDTO aboutEvent(String aboutEvent) {
    this.aboutEvent = aboutEvent;
    return this;
  }

  /**
   * Get aboutEvent
   * @return aboutEvent
   */
  
  @Schema(name = "aboutEvent", example = "Step into an evening of romance and fun...", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("aboutEvent")
  public String getAboutEvent() {
    return aboutEvent;
  }

  public void setAboutEvent(String aboutEvent) {
    this.aboutEvent = aboutEvent;
  }

  public TableCreationDTO venueName(String venueName) {
    this.venueName = venueName;
    return this;
  }

  /**
   * Get venueName
   * @return venueName
   */
  
  @Schema(name = "venueName", example = "The Olive Garden Café", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("venueName")
  public String getVenueName() {
    return venueName;
  }

  public void setVenueName(String venueName) {
    this.venueName = venueName;
  }

  public TableCreationDTO venueType(String venueType) {
    this.venueType = venueType;
    return this;
  }

  /**
   * Get venueType
   * @return venueType
   */
  
  @Schema(name = "venueType", example = "Cafe & Restaurant", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("venueType")
  public String getVenueType() {
    return venueType;
  }

  public void setVenueType(String venueType) {
    this.venueType = venueType;
  }

  public TableCreationDTO venueAddress(String venueAddress) {
    this.venueAddress = venueAddress;
    return this;
  }

  /**
   * Get venueAddress
   * @return venueAddress
   */
  
  @Schema(name = "venueAddress", example = "Roof Top, Hotel Alba Premier Opp C21 Mall, AB Rd, Indore, MP 452010", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("venueAddress")
  public String getVenueAddress() {
    return venueAddress;
  }

  public void setVenueAddress(String venueAddress) {
    this.venueAddress = venueAddress;
  }

  public TableCreationDTO city(String city) {
    this.city = city;
    return this;
  }

  /**
   * Get city
   * @return city
   */
  
  @Schema(name = "city", example = "Indore", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("city")
  public String getCity() {
    return city;
  }

  public void setCity(String city) {
    this.city = city;
  }

  public TableCreationDTO state(String state) {
    this.state = state;
    return this;
  }

  /**
   * Get state
   * @return state
   */
  
  @Schema(name = "state", example = "Madhya Pradesh", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("state")
  public String getState() {
    return state;
  }

  public void setState(String state) {
    this.state = state;
  }

  public TableCreationDTO latitude(String latitude) {
    this.latitude = latitude;
    return this;
  }

  /**
   * Get latitude
   * @return latitude
   */
  
  @Schema(name = "latitude", example = "22.719600", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("latitude")
  public String getLatitude() {
    return latitude;
  }

  public void setLatitude(String latitude) {
    this.latitude = latitude;
  }

  public TableCreationDTO longitude(String longitude) {
    this.longitude = longitude;
    return this;
  }

  /**
   * Get longitude
   * @return longitude
   */
  
  @Schema(name = "longitude", example = "75.857700", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("longitude")
  public String getLongitude() {
    return longitude;
  }

  public void setLongitude(String longitude) {
    this.longitude = longitude;
  }

  public TableCreationDTO eventDate(LocalDate eventDate) {
    this.eventDate = eventDate;
    return this;
  }

  /**
   * Get eventDate
   * @return eventDate
   */
  @Valid 
  @Schema(name = "eventDate", example = "Tue Oct 07 05:30:00 IST 2025", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("eventDate")
  public LocalDate getEventDate() {
    return eventDate;
  }

  public void setEventDate(LocalDate eventDate) {
    this.eventDate = eventDate;
  }

  public TableCreationDTO eventTime(String eventTime) {
    this.eventTime = eventTime;
    return this;
  }

  /**
   * Get eventTime
   * @return eventTime
   */
  
  @Schema(name = "eventTime", example = "20:00:00", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("eventTime")
  public String getEventTime() {
    return eventTime;
  }

  public void setEventTime(String eventTime) {
    this.eventTime = eventTime;
  }

  public TableCreationDTO genderPreference(String genderPreference) {
    this.genderPreference = genderPreference;
    return this;
  }

  /**
   * Get genderPreference
   * @return genderPreference
   */
  
  @Schema(name = "genderPreference", example = "Female", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("genderPreference")
  public String getGenderPreference() {
    return genderPreference;
  }

  public void setGenderPreference(String genderPreference) {
    this.genderPreference = genderPreference;
  }

  public TableCreationDTO splitExpense(Boolean splitExpense) {
    this.splitExpense = splitExpense;
    return this;
  }

  /**
   * Get splitExpense
   * @return splitExpense
   */
  
  @Schema(name = "splitExpense", example = "true", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("splitExpense")
  public Boolean getSplitExpense() {
    return splitExpense;
  }

  public void setSplitExpense(Boolean splitExpense) {
    this.splitExpense = splitExpense;
  }

  public TableCreationDTO tableImageUrl(String tableImageUrl) {
    this.tableImageUrl = tableImageUrl;
    return this;
  }

  /**
   * Get tableImageUrl
   * @return tableImageUrl
   */
  
  @Schema(name = "tableImageUrl", example = "https://example.com/image.jpg", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("tableImageUrl")
  public String getTableImageUrl() {
    return tableImageUrl;
  }

  public void setTableImageUrl(String tableImageUrl) {
    this.tableImageUrl = tableImageUrl;
  }

  public TableCreationDTO isPremium(Boolean isPremium) {
    this.isPremium = isPremium;
    return this;
  }

  /**
   * Get isPremium
   * @return isPremium
   */
  
  @Schema(name = "isPremium", example = "true", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("isPremium")
  public Boolean getIsPremium() {
    return isPremium;
  }

  public void setIsPremium(Boolean isPremium) {
    this.isPremium = isPremium;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TableCreationDTO tableCreationDTO = (TableCreationDTO) o;
    return Objects.equals(this.description, tableCreationDTO.description) &&
        Objects.equals(this.maxMembers, tableCreationDTO.maxMembers) &&
        Objects.equals(this.theme, tableCreationDTO.theme) &&
        Objects.equals(this.aboutEvent, tableCreationDTO.aboutEvent) &&
        Objects.equals(this.venueName, tableCreationDTO.venueName) &&
        Objects.equals(this.venueType, tableCreationDTO.venueType) &&
        Objects.equals(this.venueAddress, tableCreationDTO.venueAddress) &&
        Objects.equals(this.city, tableCreationDTO.city) &&
        Objects.equals(this.state, tableCreationDTO.state) &&
        Objects.equals(this.latitude, tableCreationDTO.latitude) &&
        Objects.equals(this.longitude, tableCreationDTO.longitude) &&
        Objects.equals(this.eventDate, tableCreationDTO.eventDate) &&
        Objects.equals(this.eventTime, tableCreationDTO.eventTime) &&
        Objects.equals(this.genderPreference, tableCreationDTO.genderPreference) &&
        Objects.equals(this.splitExpense, tableCreationDTO.splitExpense) &&
        Objects.equals(this.tableImageUrl, tableCreationDTO.tableImageUrl) &&
        Objects.equals(this.isPremium, tableCreationDTO.isPremium);
  }

  @Override
  public int hashCode() {
    return Objects.hash(description, maxMembers, theme, aboutEvent, venueName, venueType, venueAddress, city, state, latitude, longitude, eventDate, eventTime, genderPreference, splitExpense, tableImageUrl, isPremium);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TableCreationDTO {\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    maxMembers: ").append(toIndentedString(maxMembers)).append("\n");
    sb.append("    theme: ").append(toIndentedString(theme)).append("\n");
    sb.append("    aboutEvent: ").append(toIndentedString(aboutEvent)).append("\n");
    sb.append("    venueName: ").append(toIndentedString(venueName)).append("\n");
    sb.append("    venueType: ").append(toIndentedString(venueType)).append("\n");
    sb.append("    venueAddress: ").append(toIndentedString(venueAddress)).append("\n");
    sb.append("    city: ").append(toIndentedString(city)).append("\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
    sb.append("    latitude: ").append(toIndentedString(latitude)).append("\n");
    sb.append("    longitude: ").append(toIndentedString(longitude)).append("\n");
    sb.append("    eventDate: ").append(toIndentedString(eventDate)).append("\n");
    sb.append("    eventTime: ").append(toIndentedString(eventTime)).append("\n");
    sb.append("    genderPreference: ").append(toIndentedString(genderPreference)).append("\n");
    sb.append("    splitExpense: ").append(toIndentedString(splitExpense)).append("\n");
    sb.append("    tableImageUrl: ").append(toIndentedString(tableImageUrl)).append("\n");
    sb.append("    isPremium: ").append(toIndentedString(isPremium)).append("\n");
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

