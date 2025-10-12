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
 * CityRequestDto
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-05T17:41:39.325661700+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class CityRequestDto {

  private String cityName;

  private String state;

  private String country;

  public CityRequestDto() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public CityRequestDto(String cityName, String state, String country) {
    this.cityName = cityName;
    this.state = state;
    this.country = country;
  }

  public CityRequestDto cityName(String cityName) {
    this.cityName = cityName;
    return this;
  }

  /**
   * Name of the city to create or update.
   * @return cityName
   */
  @NotNull 
  @Schema(name = "cityName", example = "Bangalore", description = "Name of the city to create or update.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("cityName")
  public String getCityName() {
    return cityName;
  }

  public void setCityName(String cityName) {
    this.cityName = cityName;
  }

  public CityRequestDto state(String state) {
    this.state = state;
    return this;
  }

  /**
   * State or region of the city.
   * @return state
   */
  @NotNull 
  @Schema(name = "state", example = "Karnataka", description = "State or region of the city.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("state")
  public String getState() {
    return state;
  }

  public void setState(String state) {
    this.state = state;
  }

  public CityRequestDto country(String country) {
    this.country = country;
    return this;
  }

  /**
   * Country of the city.
   * @return country
   */
  @NotNull 
  @Schema(name = "country", example = "India", description = "Country of the city.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("country")
  public String getCountry() {
    return country;
  }

  public void setCountry(String country) {
    this.country = country;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CityRequestDto cityRequestDto = (CityRequestDto) o;
    return Objects.equals(this.cityName, cityRequestDto.cityName) &&
        Objects.equals(this.state, cityRequestDto.state) &&
        Objects.equals(this.country, cityRequestDto.country);
  }

  @Override
  public int hashCode() {
    return Objects.hash(cityName, state, country);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CityRequestDto {\n");
    sb.append("    cityName: ").append(toIndentedString(cityName)).append("\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
    sb.append("    country: ").append(toIndentedString(country)).append("\n");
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

