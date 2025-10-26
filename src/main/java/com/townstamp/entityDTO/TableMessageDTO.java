package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import org.springframework.lang.Nullable;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * TableMessageDTO
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-26T11:53:11.532549200+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class TableMessageDTO implements UnifiedApiResponseData, UnifiedApiResponseDataOneOfInner {

  /**
   * Gets or Sets type
   */
  public enum TypeEnum {
    TEXT("TEXT"),
    
    VOICE("VOICE");

    private String value;

    TypeEnum(String value) {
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
    public static TypeEnum fromValue(String value) {
      for (TypeEnum b : TypeEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private @Nullable TypeEnum type;

  private @Nullable String text;

  private @Nullable String voiceUrl;

  private @Nullable Integer durationSec;

  public TableMessageDTO type(TypeEnum type) {
    this.type = type;
    return this;
  }

  /**
   * Get type
   * @return type
   */
  
  @Schema(name = "type", example = "TEXT", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("type")
  public TypeEnum getType() {
    return type;
  }

  public void setType(TypeEnum type) {
    this.type = type;
  }

  public TableMessageDTO text(String text) {
    this.text = text;
    return this;
  }

  /**
   * Get text
   * @return text
   */
  
  @Schema(name = "text", example = "Hello there!", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("text")
  public String getText() {
    return text;
  }

  public void setText(String text) {
    this.text = text;
  }

  public TableMessageDTO voiceUrl(String voiceUrl) {
    this.voiceUrl = voiceUrl;
    return this;
  }

  /**
   * Get voiceUrl
   * @return voiceUrl
   */
  
  @Schema(name = "voiceUrl", example = "https://example.com/voice.mp3", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("voiceUrl")
  public String getVoiceUrl() {
    return voiceUrl;
  }

  public void setVoiceUrl(String voiceUrl) {
    this.voiceUrl = voiceUrl;
  }

  public TableMessageDTO durationSec(Integer durationSec) {
    this.durationSec = durationSec;
    return this;
  }

  /**
   * Get durationSec
   * @return durationSec
   */
  
  @Schema(name = "durationSec", example = "12", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("durationSec")
  public Integer getDurationSec() {
    return durationSec;
  }

  public void setDurationSec(Integer durationSec) {
    this.durationSec = durationSec;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TableMessageDTO tableMessageDTO = (TableMessageDTO) o;
    return Objects.equals(this.type, tableMessageDTO.type) &&
        Objects.equals(this.text, tableMessageDTO.text) &&
        Objects.equals(this.voiceUrl, tableMessageDTO.voiceUrl) &&
        Objects.equals(this.durationSec, tableMessageDTO.durationSec);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, text, voiceUrl, durationSec);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TableMessageDTO {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    text: ").append(toIndentedString(text)).append("\n");
    sb.append("    voiceUrl: ").append(toIndentedString(voiceUrl)).append("\n");
    sb.append("    durationSec: ").append(toIndentedString(durationSec)).append("\n");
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

