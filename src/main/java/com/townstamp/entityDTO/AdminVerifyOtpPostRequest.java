package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * AdminVerifyOtpPostRequest
 */

@JsonTypeName("_admin_verify_otp_post_request")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-26T21:54:52.755458500+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class AdminVerifyOtpPostRequest {

  private String phoneNo;

  private String otp;

  public AdminVerifyOtpPostRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public AdminVerifyOtpPostRequest(String phoneNo, String otp) {
    this.phoneNo = phoneNo;
    this.otp = otp;
  }

  public AdminVerifyOtpPostRequest phoneNo(String phoneNo) {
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

  public AdminVerifyOtpPostRequest otp(String otp) {
    this.otp = otp;
    return this;
  }

  /**
   * Get otp
   * @return otp
   */
  @NotNull 
  @Schema(name = "otp", example = "123456", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("otp")
  public String getOtp() {
    return otp;
  }

  public void setOtp(String otp) {
    this.otp = otp;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AdminVerifyOtpPostRequest adminVerifyOtpPostRequest = (AdminVerifyOtpPostRequest) o;
    return Objects.equals(this.phoneNo, adminVerifyOtpPostRequest.phoneNo) &&
        Objects.equals(this.otp, adminVerifyOtpPostRequest.otp);
  }

  @Override
  public int hashCode() {
    return Objects.hash(phoneNo, otp);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AdminVerifyOtpPostRequest {\n");
    sb.append("    phoneNo: ").append(toIndentedString(phoneNo)).append("\n");
    sb.append("    otp: ").append(toIndentedString(otp)).append("\n");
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

