package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.math.BigDecimal;
import org.springframework.lang.Nullable;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.List;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * VenueTypeDTO
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-30T14:55:21.167626900+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class VenueTypeDTO implements UnifiedApiResponseData, UnifiedApiResponseDataOneOfInner {

  private @Nullable BigDecimal id;

  private @Nullable String name;

  private @Nullable BigDecimal vibeId;

  public VenueTypeDTO id(BigDecimal id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */
  @Valid 
  @Schema(name = "id", example = "1", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("id")
  public BigDecimal getId() {
    return id;
  }

  public void setId(BigDecimal id) {
    this.id = id;
  }

  public VenueTypeDTO name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
   */
  
  @Schema(name = "name", example = "Tea", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public VenueTypeDTO vibeId(BigDecimal vibeId) {
    this.vibeId = vibeId;
    return this;
  }

  /**
   * Get vibeId
   * @return vibeId
   */
  @Valid 
  @Schema(name = "vibeId", example = "1", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("vibeId")
  public BigDecimal getVibeId() {
    return vibeId;
  }

  public void setVibeId(BigDecimal vibeId) {
    this.vibeId = vibeId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    VenueTypeDTO venueTypeDTO = (VenueTypeDTO) o;
    return Objects.equals(this.id, venueTypeDTO.id) &&
        Objects.equals(this.name, venueTypeDTO.name) &&
        Objects.equals(this.vibeId, venueTypeDTO.vibeId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name, vibeId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VenueTypeDTO {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    vibeId: ").append(toIndentedString(vibeId)).append("\n");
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

