package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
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
 * AdminRegisterPostRequest
 */

@JsonTypeName("_admin_register_post_request")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T17:24:44.934479600+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class AdminRegisterPostRequest {

  private String name;

  private String phoneNo;

  /**
   * Gets or Sets role
   */
  public enum RoleEnum {
    SUPER_ADMIN("SUPER_ADMIN"),
    
    ADMIN("ADMIN"),
    
    MODERATOR("MODERATOR");

    private String value;

    RoleEnum(String value) {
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
    public static RoleEnum fromValue(String value) {
      for (RoleEnum b : RoleEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private RoleEnum role;

  public AdminRegisterPostRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public AdminRegisterPostRequest(String name, String phoneNo, RoleEnum role) {
    this.name = name;
    this.phoneNo = phoneNo;
    this.role = role;
  }

  public AdminRegisterPostRequest name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
   */
  @NotNull 
  @Schema(name = "name", example = "John Doe", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public AdminRegisterPostRequest phoneNo(String phoneNo) {
    this.phoneNo = phoneNo;
    return this;
  }

  /**
   * Get phoneNo
   * @return phoneNo
   */
  @NotNull @Pattern(regexp = "^[0-9]{10}$") 
  @Schema(name = "phoneNo", example = "9876543210", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("phoneNo")
  public String getPhoneNo() {
    return phoneNo;
  }

  public void setPhoneNo(String phoneNo) {
    this.phoneNo = phoneNo;
  }

  public AdminRegisterPostRequest role(RoleEnum role) {
    this.role = role;
    return this;
  }

  /**
   * Get role
   * @return role
   */
  @NotNull 
  @Schema(name = "role", example = "ADMIN", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("role")
  public RoleEnum getRole() {
    return role;
  }

  public void setRole(RoleEnum role) {
    this.role = role;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AdminRegisterPostRequest adminRegisterPostRequest = (AdminRegisterPostRequest) o;
    return Objects.equals(this.name, adminRegisterPostRequest.name) &&
        Objects.equals(this.phoneNo, adminRegisterPostRequest.phoneNo) &&
        Objects.equals(this.role, adminRegisterPostRequest.role);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, phoneNo, role);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AdminRegisterPostRequest {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    phoneNo: ").append(toIndentedString(phoneNo)).append("\n");
    sb.append("    role: ").append(toIndentedString(role)).append("\n");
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

