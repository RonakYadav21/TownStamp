package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.townstamp.entityDTO.HostProfileDTO;
import java.time.LocalDate;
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
 * TableListEntityDTO
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T17:43:51.540414+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class TableListEntityDTO {

  private @Nullable Integer id;

  private @Nullable String description;

  private @Nullable Integer maxMembers;

  private @Nullable Boolean isActive;

  private @Nullable String theme;

  private @Nullable String aboutEvent;

  private @Nullable String venueName;

  private @Nullable String venueType;

  private @Nullable String venueAddress;

  private @Nullable String city;

  private @Nullable String state;

  private @Nullable Double latitude;

  private @Nullable Double longitude;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private @Nullable LocalDate eventDate;

  private @Nullable String eventTime;

  private @Nullable String genderPreference;

  private @Nullable Boolean splitExpense;

  private @Nullable String tableImageUrl;

  private @Nullable Boolean isPremium;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private @Nullable LocalDateTime createdAt;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private @Nullable LocalDateTime updatedAt;

  private @Nullable Integer createdById;

  @Valid
  private List<Integer> memberIds = new ArrayList<>();

  private @Nullable HostProfileDTO hostProfile;

  public TableListEntityDTO id(Integer id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */
  
  @Schema(name = "id", example = "101", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("id")
  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public TableListEntityDTO description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Get description
   * @return description
   */
  
  @Schema(name = "description", example = "Weekend night meetup with tech enthusiasts", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("description")
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public TableListEntityDTO maxMembers(Integer maxMembers) {
    this.maxMembers = maxMembers;
    return this;
  }

  /**
   * Get maxMembers
   * @return maxMembers
   */
  
  @Schema(name = "maxMembers", example = "10", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("maxMembers")
  public Integer getMaxMembers() {
    return maxMembers;
  }

  public void setMaxMembers(Integer maxMembers) {
    this.maxMembers = maxMembers;
  }

  public TableListEntityDTO isActive(Boolean isActive) {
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

  public TableListEntityDTO theme(String theme) {
    this.theme = theme;
    return this;
  }

  /**
   * Get theme
   * @return theme
   */
  
  @Schema(name = "theme", example = "Tech Talks & Networking", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("theme")
  public String getTheme() {
    return theme;
  }

  public void setTheme(String theme) {
    this.theme = theme;
  }

  public TableListEntityDTO aboutEvent(String aboutEvent) {
    this.aboutEvent = aboutEvent;
    return this;
  }

  /**
   * Get aboutEvent
   * @return aboutEvent
   */
  
  @Schema(name = "aboutEvent", example = "A fun networking evening for developers and founders to share startup ideas.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("aboutEvent")
  public String getAboutEvent() {
    return aboutEvent;
  }

  public void setAboutEvent(String aboutEvent) {
    this.aboutEvent = aboutEvent;
  }

  public TableListEntityDTO venueName(String venueName) {
    this.venueName = venueName;
    return this;
  }

  /**
   * Get venueName
   * @return venueName
   */
  
  @Schema(name = "venueName", example = "Code Cafe", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("venueName")
  public String getVenueName() {
    return venueName;
  }

  public void setVenueName(String venueName) {
    this.venueName = venueName;
  }

  public TableListEntityDTO venueType(String venueType) {
    this.venueType = venueType;
    return this;
  }

  /**
   * Get venueType
   * @return venueType
   */
  
  @Schema(name = "venueType", example = "Cafe", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("venueType")
  public String getVenueType() {
    return venueType;
  }

  public void setVenueType(String venueType) {
    this.venueType = venueType;
  }

  public TableListEntityDTO venueAddress(String venueAddress) {
    this.venueAddress = venueAddress;
    return this;
  }

  /**
   * Get venueAddress
   * @return venueAddress
   */
  
  @Schema(name = "venueAddress", example = "123 MG Road, Indore", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("venueAddress")
  public String getVenueAddress() {
    return venueAddress;
  }

  public void setVenueAddress(String venueAddress) {
    this.venueAddress = venueAddress;
  }

  public TableListEntityDTO city(String city) {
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

  public TableListEntityDTO state(String state) {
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

  public TableListEntityDTO latitude(Double latitude) {
    this.latitude = latitude;
    return this;
  }

  /**
   * Get latitude
   * @return latitude
   */
  
  @Schema(name = "latitude", example = "22.7196", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("latitude")
  public Double getLatitude() {
    return latitude;
  }

  public void setLatitude(Double latitude) {
    this.latitude = latitude;
  }

  public TableListEntityDTO longitude(Double longitude) {
    this.longitude = longitude;
    return this;
  }

  /**
   * Get longitude
   * @return longitude
   */
  
  @Schema(name = "longitude", example = "75.8577", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("longitude")
  public Double getLongitude() {
    return longitude;
  }

  public void setLongitude(Double longitude) {
    this.longitude = longitude;
  }

  public TableListEntityDTO eventDate(LocalDate eventDate) {
    this.eventDate = eventDate;
    return this;
  }

  /**
   * Get eventDate
   * @return eventDate
   */
  @Valid 
  @Schema(name = "eventDate", example = "Sat Nov 15 05:30:00 IST 2025", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("eventDate")
  public LocalDate getEventDate() {
    return eventDate;
  }

  public void setEventDate(LocalDate eventDate) {
    this.eventDate = eventDate;
  }

  public TableListEntityDTO eventTime(String eventTime) {
    this.eventTime = eventTime;
    return this;
  }

  /**
   * Get eventTime
   * @return eventTime
   */
  
  @Schema(name = "eventTime", example = "19:30:00", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("eventTime")
  public String getEventTime() {
    return eventTime;
  }

  public void setEventTime(String eventTime) {
    this.eventTime = eventTime;
  }

  public TableListEntityDTO genderPreference(String genderPreference) {
    this.genderPreference = genderPreference;
    return this;
  }

  /**
   * Get genderPreference
   * @return genderPreference
   */
  
  @Schema(name = "genderPreference", example = "Mixed", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("genderPreference")
  public String getGenderPreference() {
    return genderPreference;
  }

  public void setGenderPreference(String genderPreference) {
    this.genderPreference = genderPreference;
  }

  public TableListEntityDTO splitExpense(Boolean splitExpense) {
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

  public TableListEntityDTO tableImageUrl(String tableImageUrl) {
    this.tableImageUrl = tableImageUrl;
    return this;
  }

  /**
   * Get tableImageUrl
   * @return tableImageUrl
   */
  
  @Schema(name = "tableImageUrl", example = "https://cdn.townstamp.in/images/table_101.png", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("tableImageUrl")
  public String getTableImageUrl() {
    return tableImageUrl;
  }

  public void setTableImageUrl(String tableImageUrl) {
    this.tableImageUrl = tableImageUrl;
  }

  public TableListEntityDTO isPremium(Boolean isPremium) {
    this.isPremium = isPremium;
    return this;
  }

  /**
   * Get isPremium
   * @return isPremium
   */
  
  @Schema(name = "isPremium", example = "false", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("isPremium")
  public Boolean getIsPremium() {
    return isPremium;
  }

  public void setIsPremium(Boolean isPremium) {
    this.isPremium = isPremium;
  }

  public TableListEntityDTO createdAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Get createdAt
   * @return createdAt
   */
  @Valid 
  @Schema(name = "createdAt", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("createdAt")
  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public TableListEntityDTO updatedAt(LocalDateTime updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * Get updatedAt
   * @return updatedAt
   */
  @Valid 
  @Schema(name = "updatedAt", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("updatedAt")
  public LocalDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(LocalDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }

  public TableListEntityDTO createdById(Integer createdById) {
    this.createdById = createdById;
    return this;
  }

  /**
   * Get createdById
   * @return createdById
   */
  
  @Schema(name = "createdById", example = "1", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("createdById")
  public Integer getCreatedById() {
    return createdById;
  }

  public void setCreatedById(Integer createdById) {
    this.createdById = createdById;
  }

  public TableListEntityDTO memberIds(List<Integer> memberIds) {
    this.memberIds = memberIds;
    return this;
  }

  public TableListEntityDTO addMemberIdsItem(Integer memberIdsItem) {
    if (this.memberIds == null) {
      this.memberIds = new ArrayList<>();
    }
    this.memberIds.add(memberIdsItem);
    return this;
  }

  /**
   * Get memberIds
   * @return memberIds
   */
  
  @Schema(name = "memberIds", example = "[1,2,3,4]", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("memberIds")
  public List<Integer> getMemberIds() {
    return memberIds;
  }

  public void setMemberIds(List<Integer> memberIds) {
    this.memberIds = memberIds;
  }

  public TableListEntityDTO hostProfile(HostProfileDTO hostProfile) {
    this.hostProfile = hostProfile;
    return this;
  }

  /**
   * Get hostProfile
   * @return hostProfile
   */
  @Valid 
  @Schema(name = "HostProfile", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("HostProfile")
  public HostProfileDTO getHostProfile() {
    return hostProfile;
  }

  public void setHostProfile(HostProfileDTO hostProfile) {
    this.hostProfile = hostProfile;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TableListEntityDTO tableListEntityDTO = (TableListEntityDTO) o;
    return Objects.equals(this.id, tableListEntityDTO.id) &&
        Objects.equals(this.description, tableListEntityDTO.description) &&
        Objects.equals(this.maxMembers, tableListEntityDTO.maxMembers) &&
        Objects.equals(this.isActive, tableListEntityDTO.isActive) &&
        Objects.equals(this.theme, tableListEntityDTO.theme) &&
        Objects.equals(this.aboutEvent, tableListEntityDTO.aboutEvent) &&
        Objects.equals(this.venueName, tableListEntityDTO.venueName) &&
        Objects.equals(this.venueType, tableListEntityDTO.venueType) &&
        Objects.equals(this.venueAddress, tableListEntityDTO.venueAddress) &&
        Objects.equals(this.city, tableListEntityDTO.city) &&
        Objects.equals(this.state, tableListEntityDTO.state) &&
        Objects.equals(this.latitude, tableListEntityDTO.latitude) &&
        Objects.equals(this.longitude, tableListEntityDTO.longitude) &&
        Objects.equals(this.eventDate, tableListEntityDTO.eventDate) &&
        Objects.equals(this.eventTime, tableListEntityDTO.eventTime) &&
        Objects.equals(this.genderPreference, tableListEntityDTO.genderPreference) &&
        Objects.equals(this.splitExpense, tableListEntityDTO.splitExpense) &&
        Objects.equals(this.tableImageUrl, tableListEntityDTO.tableImageUrl) &&
        Objects.equals(this.isPremium, tableListEntityDTO.isPremium) &&
        Objects.equals(this.createdAt, tableListEntityDTO.createdAt) &&
        Objects.equals(this.updatedAt, tableListEntityDTO.updatedAt) &&
        Objects.equals(this.createdById, tableListEntityDTO.createdById) &&
        Objects.equals(this.memberIds, tableListEntityDTO.memberIds) &&
        Objects.equals(this.hostProfile, tableListEntityDTO.hostProfile);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, description, maxMembers, isActive, theme, aboutEvent, venueName, venueType, venueAddress, city, state, latitude, longitude, eventDate, eventTime, genderPreference, splitExpense, tableImageUrl, isPremium, createdAt, updatedAt, createdById, memberIds, hostProfile);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TableListEntityDTO {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    maxMembers: ").append(toIndentedString(maxMembers)).append("\n");
    sb.append("    isActive: ").append(toIndentedString(isActive)).append("\n");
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
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    createdById: ").append(toIndentedString(createdById)).append("\n");
    sb.append("    memberIds: ").append(toIndentedString(memberIds)).append("\n");
    sb.append("    hostProfile: ").append(toIndentedString(hostProfile)).append("\n");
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

