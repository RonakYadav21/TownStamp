package com.townstamp.APIs.UserProfile;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import jakarta.annotation.Generated;

/**
 * A delegate to be called by the {@link DropdownsApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-05-29T16:40:46.210597500+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface DropdownsApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * GET /dropdowns/occupations : Get all occupations
     * Retrieve all occupation options for dropdown
     *
     * @return List of occupations retrieved successfully (status code 200)
     * @see DropdownsApi#dropdownsOccupationsGet
     */
    default ResponseEntity<List<String>> dropdownsOccupationsGet() {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "[ \"ENGINEER\", \"ENGINEER\" ]";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /dropdowns/relationship-status : Get all relationship statuses
     * Retrieve all relationship status options for dropdown
     *
     * @return List of relationship statuses retrieved successfully (status code 200)
     * @see DropdownsApi#dropdownsRelationshipStatusGet
     */
    default ResponseEntity<List<String>> dropdownsRelationshipStatusGet() {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "[ \"SINGLE\", \"SINGLE\" ]";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /dropdowns/religions : Get all religions
     * Retrieve all religion options for dropdown
     *
     * @return List of religions retrieved successfully (status code 200)
     * @see DropdownsApi#dropdownsReligionsGet
     */
    default ResponseEntity<List<String>> dropdownsReligionsGet() {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "[ \"HINDU\", \"HINDU\" ]";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
