package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.net.URI;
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

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-28T00:28:35.569743200+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class UserProfileDto {

  private @Nullable Long userId;

  private String fullName;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate dob;

  private String gender;

  /**
   * Gets or Sets relationshipStatus
   */
  public enum RelationshipStatusEnum {
    SINGLE("SINGLE"),
    
    IN_RELATIONSHIP("IN_RELATIONSHIP"),
    
    MARRIED("MARRIED"),
    
    ENGAGED("ENGAGED"),
    
    DIVORCED("DIVORCED"),
    
    WIDOWED("WIDOWED"),
    
    SEPARATED("SEPARATED"),
    
    OTHER("OTHER");

    private String value;

    RelationshipStatusEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static RelationshipStatusEnum fromValue(String value) {
      for (RelationshipStatusEnum b : RelationshipStatusEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private RelationshipStatusEnum relationshipStatus;

  /**
   * Gets or Sets occupation
   */
  public enum OccupationEnum {
    STUDENT("STUDENT"),
    
    ENGINEER("ENGINEER"),
    
    DOCTOR("DOCTOR"),
    
    TEACHER("TEACHER"),
    
    BUSINESS("BUSINESS"),
    
    GOVERNMENT_EMPLOYEE("GOVERNMENT_EMPLOYEE"),
    
    FARMER("FARMER"),
    
    HOUSEWIFE("HOUSEWIFE"),
    
    UNEMPLOYED("UNEMPLOYED"),
    
    OTHER("OTHER");

    private String value;

    OccupationEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static OccupationEnum fromValue(String value) {
      for (OccupationEnum b : OccupationEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private @Nullable OccupationEnum occupation;

  /**
   * Gets or Sets religion
   */
  public enum ReligionEnum {
    HINDU("HINDU"),
    
    MUSLIM("MUSLIM"),
    
    CHRISTIAN("CHRISTIAN"),
    
    SIKH("SIKH"),
    
    BUDDHIST("BUDDHIST"),
    
    JAIN("JAIN"),
    
    PARSI("PARSI"),
    
    JEWISH("JEWISH"),
    
    OTHER("OTHER");

    private String value;

    ReligionEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static ReligionEnum fromValue(String value) {
      for (ReligionEnum b : ReligionEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private ReligionEnum religion;

  private @Nullable Double height;

  private @Nullable Double weight;

  private String about;

  private @Nullable URI profilePhoto;

  private @Nullable URI backgroundPhoto;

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
  public UserProfileDto(String fullName, LocalDate dob, String gender, RelationshipStatusEnum relationshipStatus, ReligionEnum religion, String about) {
    this.fullName = fullName;
    this.dob = dob;
    this.gender = gender;
    this.relationshipStatus = relationshipStatus;
    this.religion = religion;
    this.about = about;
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

  public UserProfileDto gender(String gender) {
    this.gender = gender;
    return this;
  }

  /**
   * Get gender
   * @return gender
   */
  @NotNull 
  @Schema(name = "gender", example = "Male", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("gender")
  public String getGender() {
    return gender;
  }

  public void setGender(String gender) {
    this.gender = gender;
  }

  public UserProfileDto relationshipStatus(RelationshipStatusEnum relationshipStatus) {
    this.relationshipStatus = relationshipStatus;
    return this;
  }

  /**
   * Get relationshipStatus
   * @return relationshipStatus
   */
  @NotNull 
  @Schema(name = "relationshipStatus", example = "SINGLE", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("relationshipStatus")
  public RelationshipStatusEnum getRelationshipStatus() {
    return relationshipStatus;
  }

  public void setRelationshipStatus(RelationshipStatusEnum relationshipStatus) {
    this.relationshipStatus = relationshipStatus;
  }

  public UserProfileDto occupation(OccupationEnum occupation) {
    this.occupation = occupation;
    return this;
  }

  /**
   * Get occupation
   * @return occupation
   */
  
  @Schema(name = "occupation", example = "ENGINEER", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("occupation")
  public OccupationEnum getOccupation() {
    return occupation;
  }

  public void setOccupation(OccupationEnum occupation) {
    this.occupation = occupation;
  }

  public UserProfileDto religion(ReligionEnum religion) {
    this.religion = religion;
    return this;
  }

  /**
   * Get religion
   * @return religion
   */
  @NotNull 
  @Schema(name = "religion", example = "HINDU", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("religion")
  public ReligionEnum getReligion() {
    return religion;
  }

  public void setReligion(ReligionEnum religion) {
    this.religion = religion;
  }

  public UserProfileDto height(Double height) {
    this.height = height;
    return this;
  }

  /**
   * Get height
   * @return height
   */
  
  @Schema(name = "height", example = "175.5", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("height")
  public Double getHeight() {
    return height;
  }

  public void setHeight(Double height) {
    this.height = height;
  }

  public UserProfileDto weight(Double weight) {
    this.weight = weight;
    return this;
  }

  /**
   * Get weight
   * @return weight
   */
  
  @Schema(name = "weight", example = "70.2", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("weight")
  public Double getWeight() {
    return weight;
  }

  public void setWeight(Double weight) {
    this.weight = weight;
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

  public UserProfileDto profilePhoto(URI profilePhoto) {
    this.profilePhoto = profilePhoto;
    return this;
  }

  /**
   * Get profilePhoto
   * @return profilePhoto
   */
  @Valid 
  @Schema(name = "profilePhoto", example = "https://res.cloudinary.com/demo/image/upload/v172345/photo1.jpg", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("profilePhoto")
  public URI getProfilePhoto() {
    return profilePhoto;
  }

  public void setProfilePhoto(URI profilePhoto) {
    this.profilePhoto = profilePhoto;
  }

  public UserProfileDto backgroundPhoto(URI backgroundPhoto) {
    this.backgroundPhoto = backgroundPhoto;
    return this;
  }

  /**
   * Get backgroundPhoto
   * @return backgroundPhoto
   */
  @Valid 
  @Schema(name = "backgroundPhoto", example = "https://res.cloudinary.com/demo/image/upload/v172345/bg1.jpg", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("backgroundPhoto")
  public URI getBackgroundPhoto() {
    return backgroundPhoto;
  }

  public void setBackgroundPhoto(URI backgroundPhoto) {
    this.backgroundPhoto = backgroundPhoto;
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
        Objects.equals(this.dob, userProfileDto.dob) &&
        Objects.equals(this.gender, userProfileDto.gender) &&
        Objects.equals(this.relationshipStatus, userProfileDto.relationshipStatus) &&
        Objects.equals(this.occupation, userProfileDto.occupation) &&
        Objects.equals(this.religion, userProfileDto.religion) &&
        Objects.equals(this.height, userProfileDto.height) &&
        Objects.equals(this.weight, userProfileDto.weight) &&
        Objects.equals(this.about, userProfileDto.about) &&
        Objects.equals(this.profilePhoto, userProfileDto.profilePhoto) &&
        Objects.equals(this.backgroundPhoto, userProfileDto.backgroundPhoto) &&
        equalsNullable(this.createdAt, userProfileDto.createdAt) &&
        equalsNullable(this.updatedAt, userProfileDto.updatedAt);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(userId, fullName, dob, gender, relationshipStatus, occupation, religion, height, weight, about, profilePhoto, backgroundPhoto, hashCodeNullable(createdAt), hashCodeNullable(updatedAt));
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
    sb.append("    dob: ").append(toIndentedString(dob)).append("\n");
    sb.append("    gender: ").append(toIndentedString(gender)).append("\n");
    sb.append("    relationshipStatus: ").append(toIndentedString(relationshipStatus)).append("\n");
    sb.append("    occupation: ").append(toIndentedString(occupation)).append("\n");
    sb.append("    religion: ").append(toIndentedString(religion)).append("\n");
    sb.append("    height: ").append(toIndentedString(height)).append("\n");
    sb.append("    weight: ").append(toIndentedString(weight)).append("\n");
    sb.append("    about: ").append(toIndentedString(about)).append("\n");
    sb.append("    profilePhoto: ").append(toIndentedString(profilePhoto)).append("\n");
    sb.append("    backgroundPhoto: ").append(toIndentedString(backgroundPhoto)).append("\n");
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

