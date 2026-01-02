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
 * Contains allowed or remaining swipes and table counts for a user.
 */

@Schema(name = "swipesUsageResponseDTO", description = "Contains allowed or remaining swipes and table counts for a user.")
@JsonTypeName("swipesUsageResponseDTO")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-30T17:31:56.208990700+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class SwipesUsageResponseDTO {

  private @Nullable Integer rightSwipes;

  private @Nullable Integer leftSwipes;

  private @Nullable Integer tableCreations;

  public SwipesUsageResponseDTO rightSwipes(Integer rightSwipes) {
    this.rightSwipes = rightSwipes;
    return this;
  }

  /**
   * Total or remaining right swipes available for the user
   * @return rightSwipes
   */
  
  @Schema(name = "rightSwipes", example = "200", description = "Total or remaining right swipes available for the user", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("rightSwipes")
  public Integer getRightSwipes() {
    return rightSwipes;
  }

  public void setRightSwipes(Integer rightSwipes) {
    this.rightSwipes = rightSwipes;
  }

  public SwipesUsageResponseDTO leftSwipes(Integer leftSwipes) {
    this.leftSwipes = leftSwipes;
    return this;
  }

  /**
   * Total or remaining left swipes available for the user
   * @return leftSwipes
   */
  
  @Schema(name = "leftSwipes", example = "150", description = "Total or remaining left swipes available for the user", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("leftSwipes")
  public Integer getLeftSwipes() {
    return leftSwipes;
  }

  public void setLeftSwipes(Integer leftSwipes) {
    this.leftSwipes = leftSwipes;
  }

  public SwipesUsageResponseDTO tableCreations(Integer tableCreations) {
    this.tableCreations = tableCreations;
    return this;
  }

  /**
   * Total or remaining table creations available for the user
   * @return tableCreations
   */
  
  @Schema(name = "tableCreations", example = "5", description = "Total or remaining table creations available for the user", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("tableCreations")
  public Integer getTableCreations() {
    return tableCreations;
  }

  public void setTableCreations(Integer tableCreations) {
    this.tableCreations = tableCreations;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SwipesUsageResponseDTO swipesUsageResponseDTO = (SwipesUsageResponseDTO) o;
    return Objects.equals(this.rightSwipes, swipesUsageResponseDTO.rightSwipes) &&
        Objects.equals(this.leftSwipes, swipesUsageResponseDTO.leftSwipes) &&
        Objects.equals(this.tableCreations, swipesUsageResponseDTO.tableCreations);
  }

  @Override
  public int hashCode() {
    return Objects.hash(rightSwipes, leftSwipes, tableCreations);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SwipesUsageResponseDTO {\n");
    sb.append("    rightSwipes: ").append(toIndentedString(rightSwipes)).append("\n");
    sb.append("    leftSwipes: ").append(toIndentedString(leftSwipes)).append("\n");
    sb.append("    tableCreations: ").append(toIndentedString(tableCreations)).append("\n");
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

