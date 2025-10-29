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
 * VerifyOtpRequest
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T17:24:40.986461100+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class VerifyOtpRequest {

  private String mobileNumber;

  private String enteredOtp;

  public VerifyOtpRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public VerifyOtpRequest(String mobileNumber, String enteredOtp) {
    this.mobileNumber = mobileNumber;
    this.enteredOtp = enteredOtp;
  }

  public VerifyOtpRequest mobileNumber(String mobileNumber) {
    this.mobileNumber = mobileNumber;
    return this;
  }

  /**
   * Get mobileNumber
   * @return mobileNumber
   */
  @NotNull 
  @Schema(name = "mobileNumber", example = "9876543210", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("mobileNumber")
  public String getMobileNumber() {
    return mobileNumber;
  }

  public void setMobileNumber(String mobileNumber) {
    this.mobileNumber = mobileNumber;
  }

  public VerifyOtpRequest enteredOtp(String enteredOtp) {
    this.enteredOtp = enteredOtp;
    return this;
  }

  /**
   * Get enteredOtp
   * @return enteredOtp
   */
  @NotNull 
  @Schema(name = "enteredOtp", example = "123456", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("enteredOtp")
  public String getEnteredOtp() {
    return enteredOtp;
  }

  public void setEnteredOtp(String enteredOtp) {
    this.enteredOtp = enteredOtp;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    VerifyOtpRequest verifyOtpRequest = (VerifyOtpRequest) o;
    return Objects.equals(this.mobileNumber, verifyOtpRequest.mobileNumber) &&
        Objects.equals(this.enteredOtp, verifyOtpRequest.enteredOtp);
  }

  @Override
  public int hashCode() {
    return Objects.hash(mobileNumber, enteredOtp);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VerifyOtpRequest {\n");
    sb.append("    mobileNumber: ").append(toIndentedString(mobileNumber)).append("\n");
    sb.append("    enteredOtp: ").append(toIndentedString(enteredOtp)).append("\n");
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

