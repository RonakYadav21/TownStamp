package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * DTO for creating or updating trusted person
 */

@Schema(name = "TrustedPeopleRequestDTO", description = "DTO for creating or updating trusted person")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T17:24:44.762058100+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class TrustedPeopleRequestDTO {

  private @Nullable String name;

  private @Nullable String phone;

  private @Nullable String gender;

  private @Nullable String email;

  /**
   * Gets or Sets relation
   */
  public enum RelationEnum {
    FATHER("FATHER"),
    
    MOTHER("MOTHER"),
    
    BROTHER("BROTHER"),
    
    SISTER("SISTER"),
    
    WIFE("WIFE"),
    
    HUSBAND("HUSBAND"),
    
    FRIEND("FRIEND"),
    
    UNCLE("UNCLE"),
    
    AUNT("AUNT"),
    
    OTHER("OTHER");

    private String value;

    RelationEnum(String value) {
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
    public static RelationEnum fromValue(String value) {
      for (RelationEnum b : RelationEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private @Nullable RelationEnum relation;

  public TrustedPeopleRequestDTO name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
   */
  
  @Schema(name = "name", example = "Rahul Sharma", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public TrustedPeopleRequestDTO phone(String phone) {
    this.phone = phone;
    return this;
  }

  /**
   * Get phone
   * @return phone
   */
  
  @Schema(name = "phone", example = "+919876543210", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("phone")
  public String getPhone() {
    return phone;
  }

  public void setPhone(String phone) {
    this.phone = phone;
  }

  public TrustedPeopleRequestDTO gender(String gender) {
    this.gender = gender;
    return this;
  }

  /**
   * Get gender
   * @return gender
   */
  
  @Schema(name = "gender", example = "male", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("gender")
  public String getGender() {
    return gender;
  }

  public void setGender(String gender) {
    this.gender = gender;
  }

  public TrustedPeopleRequestDTO email(String email) {
    this.email = email;
    return this;
  }

  /**
   * Get email
   * @return email
   */
  
  @Schema(name = "email", example = "rahul@gmail.com", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("email")
  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public TrustedPeopleRequestDTO relation(RelationEnum relation) {
    this.relation = relation;
    return this;
  }

  /**
   * Get relation
   * @return relation
   */
  
  @Schema(name = "relation", example = "FRIEND", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("relation")
  public RelationEnum getRelation() {
    return relation;
  }

  public void setRelation(RelationEnum relation) {
    this.relation = relation;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TrustedPeopleRequestDTO trustedPeopleRequestDTO = (TrustedPeopleRequestDTO) o;
    return Objects.equals(this.name, trustedPeopleRequestDTO.name) &&
        Objects.equals(this.phone, trustedPeopleRequestDTO.phone) &&
        Objects.equals(this.gender, trustedPeopleRequestDTO.gender) &&
        Objects.equals(this.email, trustedPeopleRequestDTO.email) &&
        Objects.equals(this.relation, trustedPeopleRequestDTO.relation);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, phone, gender, email, relation);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TrustedPeopleRequestDTO {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    phone: ").append(toIndentedString(phone)).append("\n");
    sb.append("    gender: ").append(toIndentedString(gender)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    relation: ").append(toIndentedString(relation)).append("\n");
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

