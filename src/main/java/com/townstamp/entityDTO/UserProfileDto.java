package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.lang.Nullable;
import java.util.NoSuchElementException;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * UserProfileDto
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-14T21:22:10.209922800+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class UserProfileDto {

  private @Nullable Long userId;

  private String fullName;

  private String gender;

  private String about;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate dob;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private JsonNullable<LocalDateTime> createdAt = JsonNullable.<LocalDateTime>undefined();

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private JsonNullable<LocalDateTime> updatedAt = JsonNullable.<LocalDateTime>undefined();

  public UserProfileDto() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public UserProfileDto(String fullName, String gender, String about, LocalDate dob) {
    this.fullName = fullName;
    this.gender = gender;
    this.about = about;
    this.dob = dob;
  }

  public UserProfileDto userId(Long userId) {
    this.userId = userId;
    return this;
  }

  /**
   * ID of the linked signup user
   * @return userId
   */
  
  @Schema(name = "userId", example = "1", description = "ID of the linked signup user", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("userId")
  public Long getUserId() {
    return userId;
  }

  public void setUserId(Long userId) {
    this.userId = userId;
  }

  public UserProfileDto fullName(String fullName) {
    this.fullName = fullName;
    return this;
  }

  /**
   * Get fullName
   * @return fullName
   */
  @NotNull @Size(max = 100) 
  @Schema(name = "fullName", example = "Piyush Mahajan", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("fullName")
  public String getFullName() {
    return fullName;
  }

  public void setFullName(String fullName) {
    this.fullName = fullName;
  }

  public UserProfileDto gender(String gender) {
    this.gender = gender;
    return this;
  }

  /**
   * Get gender
   * @return gender
   */
  @NotNull @Size(max = 10) 
  @Schema(name = "gender", example = "Male", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("gender")
  public String getGender() {
    return gender;
  }

  public void setGender(String gender) {
    this.gender = gender;
  }

  public UserProfileDto about(String about) {
    this.about = about;
    return this;
  }

  /**
   * Get about
   * @return about
   */
  @NotNull @Size(max = 500) 
  @Schema(name = "about", example = "I love coding and traveling.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("about")
  public String getAbout() {
    return about;
  }

  public void setAbout(String about) {
    this.about = about;
  }

  public UserProfileDto dob(LocalDate dob) {
    this.dob = dob;
    return this;
  }

  /**
   * Get dob
   * @return dob
   */
  @NotNull @Valid 
  @Schema(name = "dob", example = "Sat Apr 10 05:30:00 IST 2004", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("dob")
  public LocalDate getDob() {
    return dob;
  }

  public void setDob(LocalDate dob) {
    this.dob = dob;
  }

  public UserProfileDto createdAt(LocalDateTime createdAt) {
    this.createdAt = JsonNullable.of(createdAt);
    return this;
  }

  /**
   * Get createdAt
   * @return createdAt
   */
  @Valid 
  @Schema(name = "createdAt", accessMode = Schema.AccessMode.READ_ONLY, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("createdAt")
  public JsonNullable<LocalDateTime> getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(JsonNullable<LocalDateTime> createdAt) {
    this.createdAt = createdAt;
  }

  public UserProfileDto updatedAt(LocalDateTime updatedAt) {
    this.updatedAt = JsonNullable.of(updatedAt);
    return this;
  }

  /**
   * Get updatedAt
   * @return updatedAt
   */
  @Valid 
  @Schema(name = "updatedAt", accessMode = Schema.AccessMode.READ_ONLY, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("updatedAt")
  public JsonNullable<LocalDateTime> getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(JsonNullable<LocalDateTime> updatedAt) {
    this.updatedAt = updatedAt;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UserProfileDto userProfileDto = (UserProfileDto) o;
    return Objects.equals(this.userId, userProfileDto.userId) &&
        Objects.equals(this.fullName, userProfileDto.fullName) &&
        Objects.equals(this.gender, userProfileDto.gender) &&
        Objects.equals(this.about, userProfileDto.about) &&
        Objects.equals(this.dob, userProfileDto.dob) &&
        equalsNullable(this.createdAt, userProfileDto.createdAt) &&
        equalsNullable(this.updatedAt, userProfileDto.updatedAt);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(userId, fullName, gender, about, dob, hashCodeNullable(createdAt), hashCodeNullable(updatedAt));
  }

  private static <T> int hashCodeNullable(JsonNullable<T> a) {
    if (a == null) {
      return 1;
    }
    return a.isPresent() ? Arrays.deepHashCode(new Object[]{a.get()}) : 31;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UserProfileDto {\n");
    sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
    sb.append("    fullName: ").append(toIndentedString(fullName)).append("\n");
    sb.append("    gender: ").append(toIndentedString(gender)).append("\n");
    sb.append("    about: ").append(toIndentedString(about)).append("\n");
    sb.append("    dob: ").append(toIndentedString(dob)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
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

