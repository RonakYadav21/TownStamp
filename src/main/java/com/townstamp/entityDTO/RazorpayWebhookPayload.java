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
 * Payload received from Razorpay webhook for events
 */

@Schema(name = "RazorpayWebhookPayload", description = "Payload received from Razorpay webhook for events")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T11:19:05.754115200+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class RazorpayWebhookPayload {

  private @Nullable String event;

  private @Nullable String payload;

  private @Nullable String signature;

  public RazorpayWebhookPayload event(String event) {
    this.event = event;
    return this;
  }

  /**
   * Get event
   * @return event
   */
  
  @Schema(name = "event", example = "payment.captured", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("event")
  public String getEvent() {
    return event;
  }

  public void setEvent(String event) {
    this.event = event;
  }

  public RazorpayWebhookPayload payload(String payload) {
    this.payload = payload;
    return this;
  }

  /**
   * Get payload
   * @return payload
   */
  
  @Schema(name = "payload", example = "{\"payment\": {\"id\": \"pay_J1g8XWZt5n9F7S\"}}", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("payload")
  public String getPayload() {
    return payload;
  }

  public void setPayload(String payload) {
    this.payload = payload;
  }

  public RazorpayWebhookPayload signature(String signature) {
    this.signature = signature;
    return this;
  }

  /**
   * Get signature
   * @return signature
   */
  
  @Schema(name = "signature", example = "f3a4eaf9b9374d7e2e99891e6b08d44f0c12345e", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("signature")
  public String getSignature() {
    return signature;
  }

  public void setSignature(String signature) {
    this.signature = signature;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RazorpayWebhookPayload razorpayWebhookPayload = (RazorpayWebhookPayload) o;
    return Objects.equals(this.event, razorpayWebhookPayload.event) &&
        Objects.equals(this.payload, razorpayWebhookPayload.payload) &&
        Objects.equals(this.signature, razorpayWebhookPayload.signature);
  }

  @Override
  public int hashCode() {
    return Objects.hash(event, payload, signature);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RazorpayWebhookPayload {\n");
    sb.append("    event: ").append(toIndentedString(event)).append("\n");
    sb.append("    payload: ").append(toIndentedString(payload)).append("\n");
    sb.append("    signature: ").append(toIndentedString(signature)).append("\n");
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

