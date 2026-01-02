package com.townstamp.entityDTO;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * UserPhotoDTO
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-31T20:06:52.178705900+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public class UserPhotoDTO {

  private Long userId = null;

  @Valid
  private List<URI> photoUrls = new ArrayList<>();

  public UserPhotoDTO userId(Long userId) {
    this.userId = userId;
    return this;
  }

  /**
   * Get userId
   * @return userId
   */
  
  @Schema(name = "userId", example = "101", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("userId")
  public Long getUserId() {
    return userId;
  }

  public void setUserId(Long userId) {
    this.userId = userId;
  }

  public UserPhotoDTO photoUrls(List<URI> photoUrls) {
    this.photoUrls = photoUrls;
    return this;
  }

  public UserPhotoDTO addPhotoUrlsItem(URI photoUrlsItem) {
    if (this.photoUrls == null) {
      this.photoUrls = new ArrayList<>();
    }
    this.photoUrls.add(photoUrlsItem);
    return this;
  }

  /**
   * Get photoUrls
   * @return photoUrls
   */
  @Valid 
  @Schema(name = "photoUrls", example = "[\"https://res.cloudinary.com/demo/image/upload/v1696981234/photo1.jpg\",\"https://res.cloudinary.com/demo/image/upload/v1696981234/photo2.jpg\"]", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("photoUrls")
  public List<URI> getPhotoUrls() {
    return photoUrls;
  }

  public void setPhotoUrls(List<URI> photoUrls) {
    this.photoUrls = photoUrls;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UserPhotoDTO userPhotoDTO = (UserPhotoDTO) o;
    return Objects.equals(this.userId, userPhotoDTO.userId) &&
        Objects.equals(this.photoUrls, userPhotoDTO.photoUrls);
  }

  @Override
  public int hashCode() {
    return Objects.hash(userId, photoUrls);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UserPhotoDTO {\n");
    sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
    sb.append("    photoUrls: ").append(toIndentedString(photoUrls)).append("\n");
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

