package com.townstamp.APIs.TrustedPeople;

import com.townstamp.entityDTO.TrustedPeopleRequestDTO;
import com.townstamp.entityDTO.UnifiedApiResponse;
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
 * A delegate to be called by the {@link TrustedPeopleApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-01T14:05:36.434755100+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface TrustedPeopleApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /TrustedPeople : Add a new trusted person
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param trustedPeopleRequestDTO  (required)
     * @return Trusted person created successfully (status code 201)
     * @see TrustedPeopleApi#createTrustedPerson
     */
    default ResponseEntity<UnifiedApiResponse> createTrustedPerson(String xTenantID,
        TrustedPeopleRequestDTO trustedPeopleRequestDTO) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"gender\" : \"male\", \"phone\" : \"+919876543210\", \"name\" : \"Rahul Sharma\", \"id\" : 1, \"userId\" : 101, \"email\" : \"rahul@gmail.com\", \"relation\" : \"FRIEND\" }, \"meta\" : { \"error\" : \"Example of error message\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * DELETE /TrustedPeople/{id} : Delete a trusted person
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param id ID of the trusted person (required)
     * @return Trusted person deleted successfully (status code 204)
     *         or Trusted person not found (status code 404)
     * @see TrustedPeopleApi#deleteTrustedPerson
     */
    default ResponseEntity<Void> deleteTrustedPerson(String xTenantID,
        Long id) {
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /TrustedPeople/relations : Get all available relationship types
     *
     * @return List of all relationship types (status code 200)
     * @see TrustedPeopleApi#getAllRelations
     */
    default ResponseEntity<List<String>> getAllRelations() {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "\"FAMILY\"";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /TrustedPeople : Get all trusted people
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @return List of trusted people (status code 200)
     * @see TrustedPeopleApi#getAllTrustedPeople
     */
    default ResponseEntity<UnifiedApiResponse> getAllTrustedPeople(String xTenantID) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"gender\" : \"male\", \"phone\" : \"+919876543210\", \"name\" : \"Rahul Sharma\", \"id\" : 1, \"userId\" : 101, \"email\" : \"rahul@gmail.com\", \"relation\" : \"FRIEND\" }, \"meta\" : { \"error\" : \"Example of error message\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /TrustedPeople/user/{userId} : Get trusted people by user ID
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @return List of trusted people for the user (status code 200)
     *         or User not found or no trusted people (status code 404)
     * @see TrustedPeopleApi#getTrustedPeopleByUserId
     */
    default ResponseEntity<UnifiedApiResponse> getTrustedPeopleByUserId(String xTenantID) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"gender\" : \"male\", \"phone\" : \"+919876543210\", \"name\" : \"Rahul Sharma\", \"id\" : 1, \"userId\" : 101, \"email\" : \"rahul@gmail.com\", \"relation\" : \"FRIEND\" }, \"meta\" : { \"error\" : \"Example of error message\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /TrustedPeople/{id} : Get a trusted person by ID
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param id ID of the trusted person (required)
     * @return Trusted person found (status code 200)
     *         or Trusted person not found (status code 404)
     * @see TrustedPeopleApi#getTrustedPersonById
     */
    default ResponseEntity<UnifiedApiResponse> getTrustedPersonById(String xTenantID,
        Long id) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"gender\" : \"male\", \"phone\" : \"+919876543210\", \"name\" : \"Rahul Sharma\", \"id\" : 1, \"userId\" : 101, \"email\" : \"rahul@gmail.com\", \"relation\" : \"FRIEND\" }, \"meta\" : { \"error\" : \"Example of error message\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * PUT /TrustedPeople/{id} : Update a trusted person
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param id ID of the trusted person (required)
     * @param trustedPeopleRequestDTO  (required)
     * @return Trusted person updated successfully (status code 200)
     *         or Trusted person not found (status code 404)
     * @see TrustedPeopleApi#updateTrustedPerson
     */
    default ResponseEntity<UnifiedApiResponse> updateTrustedPerson(String xTenantID,
        Long id,
        TrustedPeopleRequestDTO trustedPeopleRequestDTO) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"gender\" : \"male\", \"phone\" : \"+919876543210\", \"name\" : \"Rahul Sharma\", \"id\" : 1, \"userId\" : 101, \"email\" : \"rahul@gmail.com\", \"relation\" : \"FRIEND\" }, \"meta\" : { \"error\" : \"Example of error message\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
