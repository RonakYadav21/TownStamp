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
 * SigninData
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T14:38:16.264589300+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class SigninData {

  private @Nullable Integer userId;

  private @Nullable String token;

  private @Nullable Boolean isExistingUser;

  public SigninData userId(Integer userId) {
    this.userId = userId;
    return this;
  }

  /**
   * Get userId
   * @return userId
   */
  
  @Schema(name = "userId", example = "1", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("userId")
  public Integer getUserId() {
    return userId;
  }

  public void setUserId(Integer userId) {
    this.userId = userId;
  }

  public SigninData token(String token) {
    this.token = token;
    return this;
  }

  /**
   * Get token
   * @return token
   */
  
  @Schema(name = "token", example = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("token")
  public String getToken() {
    return token;
  }

  public void setToken(String token) {
    this.token = token;
  }

  public SigninData isExistingUser(Boolean isExistingUser) {
    this.isExistingUser = isExistingUser;
    return this;
  }

  /**
   * Indicates whether the user already exists
   * @return isExistingUser
   */
  
  @Schema(name = "isExistingUser", example = "true", description = "Indicates whether the user already exists", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("isExistingUser")
  public Boolean getIsExistingUser() {
    return isExistingUser;
  }

  public void setIsExistingUser(Boolean isExistingUser) {
    this.isExistingUser = isExistingUser;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SigninData signinData = (SigninData) o;
    return Objects.equals(this.userId, signinData.userId) &&
        Objects.equals(this.token, signinData.token) &&
        Objects.equals(this.isExistingUser, signinData.isExistingUser);
  }

  @Override
  public int hashCode() {
    return Objects.hash(userId, token, isExistingUser);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SigninData {\n");
    sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
    sb.append("    token: ").append(toIndentedString(token)).append("\n");
    sb.append("    isExistingUser: ").append(toIndentedString(isExistingUser)).append("\n");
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

