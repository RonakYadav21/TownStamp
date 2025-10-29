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
 * Request to verify payment and credit wallet
 */

@Schema(name = "VerifyPaymentRequest", description = "Request to verify payment and credit wallet")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T11:19:05.754115200+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class VerifyPaymentRequest {

  private String orderId;

  private String paymentId;

  public VerifyPaymentRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public VerifyPaymentRequest(String orderId, String paymentId) {
    this.orderId = orderId;
    this.paymentId = paymentId;
  }

  public VerifyPaymentRequest orderId(String orderId) {
    this.orderId = orderId;
    return this;
  }

  /**
   * Get orderId
   * @return orderId
   */
  @NotNull 
  @Schema(name = "orderId", example = "order_J1g72hjhT58zsd", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("orderId")
  public String getOrderId() {
    return orderId;
  }

  public void setOrderId(String orderId) {
    this.orderId = orderId;
  }

  public VerifyPaymentRequest paymentId(String paymentId) {
    this.paymentId = paymentId;
    return this;
  }

  /**
   * Get paymentId
   * @return paymentId
   */
  @NotNull 
  @Schema(name = "paymentId", example = "pay_J1g8XWZt5n9F7S", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("paymentId")
  public String getPaymentId() {
    return paymentId;
  }

  public void setPaymentId(String paymentId) {
    this.paymentId = paymentId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    VerifyPaymentRequest verifyPaymentRequest = (VerifyPaymentRequest) o;
    return Objects.equals(this.orderId, verifyPaymentRequest.orderId) &&
        Objects.equals(this.paymentId, verifyPaymentRequest.paymentId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(orderId, paymentId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VerifyPaymentRequest {\n");
    sb.append("    orderId: ").append(toIndentedString(orderId)).append("\n");
    sb.append("    paymentId: ").append(toIndentedString(paymentId)).append("\n");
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

