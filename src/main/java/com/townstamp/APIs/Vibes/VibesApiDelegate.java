package com.townstamp.APIs.Vibes;

import java.math.BigDecimal;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.VenueTypeDTO;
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
 * A delegate to be called by the {@link VibesApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-05-29T16:40:44.853349800+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface VibesApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /vibes/{vibeId}/venue-types : Create a new venue type for a specific vibe
     * Add a new venue type under the given vibe ID.
     *
     * @param vibeId  (required)
     * @param venueTypeDTO  (required)
     * @return Venue type created successfully (status code 201)
     *         or Vibe not found (status code 404)
     * @see VibesApi#createVenueType
     */
    default ResponseEntity<UnifiedApiResponse> createVenueType(BigDecimal vibeId,
        VenueTypeDTO venueTypeDTO) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : [ { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 }, { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 } ], \"meta\" : { \"error\" : \"Vibe not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : [ { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 }, { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 } ], \"meta\" : { \"error\" : \"Vibe not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * POST /vibes : Create a new vibe
     * Add a new vibe with optional image upload.
     *
     * @param name Name of the vibe (optional)
     * @param image Image file to upload (optional)
     * @return Vibe created successfully (status code 201)
     *         or Invalid input (status code 400)
     * @see VibesApi#createVibe
     */
    default ResponseEntity<UnifiedApiResponse> createVibe(String name,
        MultipartFile image) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : [ { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 }, { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 } ], \"meta\" : { \"error\" : \"Vibe not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : [ { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 }, { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 } ], \"meta\" : { \"error\" : \"Vibe not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * DELETE /vibes/{vibeId}/venue-types/{venueTypeId} : Delete a venue type
     * Remove a venue type under a specific vibe.
     *
     * @param vibeId  (required)
     * @param venueTypeId  (required)
     * @return Venue type deleted successfully (status code 204)
     *         or Venue type or vibe not found (status code 404)
     * @see VibesApi#deleteVenueType
     */
    default ResponseEntity<Void> deleteVenueType(BigDecimal vibeId,
        BigDecimal venueTypeId) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : [ { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 }, { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 } ], \"meta\" : { \"error\" : \"Vibe not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * DELETE /vibes/{vibeId} : Delete a vibe
     * Remove a vibe by its ID.
     *
     * @param vibeId  (required)
     * @return Vibe deleted successfully (status code 204)
     *         or Vibe not found (status code 404)
     * @see VibesApi#deleteVibe
     */
    default ResponseEntity<Void> deleteVibe(BigDecimal vibeId) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : [ { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 }, { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 } ], \"meta\" : { \"error\" : \"Vibe not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /vibes : Get all vibes
     * Retrieve all available vibes for the system.
     *
     * @return Successfully fetched vibes (status code 200)
     *         or Internal server error (status code 500)
     * @see VibesApi#getAllVibes
     */
    default ResponseEntity<UnifiedApiResponse> getAllVibes() {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : [ { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 }, { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 } ], \"meta\" : { \"error\" : \"Vibe not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : [ { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 }, { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 } ], \"meta\" : { \"error\" : \"Vibe not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /vibes/{vibeId}/venue-types : Get venue types for a specific vibe
     * Retrieve all venue types under a particular vibe.
     *
     * @param vibeId The ID of the vibe to fetch its associated venue types (required)
     * @return Successfully fetched venue types (status code 200)
     *         or Vibe not found (status code 404)
     * @see VibesApi#getVenueTypesByVibe
     */
    default ResponseEntity<UnifiedApiResponse> getVenueTypesByVibe(BigDecimal vibeId) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : [ { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 }, { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 } ], \"meta\" : { \"error\" : \"Vibe not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : [ { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 }, { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 } ], \"meta\" : { \"error\" : \"Vibe not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * PUT /vibes/{vibeId}/venue-types/{venueTypeId} : Update a venue type
     * Update details of a venue type under a specific vibe.
     *
     * @param vibeId  (required)
     * @param venueTypeId  (required)
     * @param venueTypeDTO  (required)
     * @return Venue type updated successfully (status code 200)
     *         or Venue type or vibe not found (status code 404)
     * @see VibesApi#updateVenueType
     */
    default ResponseEntity<UnifiedApiResponse> updateVenueType(BigDecimal vibeId,
        BigDecimal venueTypeId,
        VenueTypeDTO venueTypeDTO) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : [ { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 }, { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 } ], \"meta\" : { \"error\" : \"Vibe not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : [ { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 }, { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 } ], \"meta\" : { \"error\" : \"Vibe not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * PUT /vibes/{vibeId} : Update an existing vibe
     * Modify the details or image of an existing vibe by its ID.
     *
     * @param vibeId  (required)
     * @param name Updated vibe name (optional)
     * @param image New image file to upload (optional)
     * @return Vibe updated successfully (status code 200)
     *         or Vibe not found (status code 404)
     * @see VibesApi#updateVibe
     */
    default ResponseEntity<UnifiedApiResponse> updateVibe(BigDecimal vibeId,
        String name,
        MultipartFile image) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : [ { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 }, { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 } ], \"meta\" : { \"error\" : \"Vibe not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : [ { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 }, { \"imageUrl\" : \"https://res.cloudinary.com/demo/image/upload/v1729912321/vibes/cafe.png\", \"name\" : \"Cafe & Restaurant\", \"id\" : 1 } ], \"meta\" : { \"error\" : \"Vibe not found\", \"httpResponse\" : \"NOT_FOUND\", \"responseCode\" : 404 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
