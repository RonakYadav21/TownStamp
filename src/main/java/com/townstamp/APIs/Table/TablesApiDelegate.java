package com.townstamp.APIs.Table;

import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import com.townstamp.entityDTO.TableCreationDTO;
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
 * A delegate to be called by the {@link TablesApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-01T14:05:34.143134900+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface TablesApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /tables : Create a new table
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param tableCreationDTO  (required)
     * @return Table created successfully (status code 200)
     * @see TablesApi#createTable
     */
    default ResponseEntity<UnifiedApiResponse> createTable(String xTenantID,
        TableCreationDTO tableCreationDTO) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * DELETE /tables/{id} : Delete a table
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param id  (required)
     * @return Table deleted successfully (status code 204)
     *         or Table not found (status code 404)
     * @see TablesApi#deleteTable
     */
    default ResponseEntity<UnifiedApiResponse> deleteTable(String xTenantID,
        Integer id) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /tables : Get all tables
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param page  (optional, default to 0)
     * @param size  (optional, default to 10)
     * @param city  (optional)
     * @param state  (optional)
     * @param venueType  (optional)
     * @param theme  (optional)
     * @param genderPreference  (optional)
     * @param isPremium  (optional)
     * @param fromDate  (optional)
     * @param toDate  (optional)
     * @param search  (optional)
     * @param sortBy Field to sort by (optional, default to createdAt)
     * @param orderBy Sort order (optional, default to desc)
     * @return Paginated list of tables (status code 200)
     *         or Invalid request parameters (status code 400)
     *         or Access denied (status code 403)
     *         or Internal server error (status code 500)
     * @see TablesApi#getAllTables
     */
    default ResponseEntity<UnifiedApiResponse> getAllTables(String xTenantID,
        Integer page,
        Integer size,
        String city,
        String state,
        String venueType,
        String theme,
        String genderPreference,
        Boolean isPremium,
        LocalDate fromDate,
        LocalDate toDate,
        String search,
        String sortBy,
        String orderBy) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /tables/{id} : Get a table by ID
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param id ID of the table (required)
     * @return Table found (status code 200)
     *         or Table not found (status code 404)
     * @see TablesApi#getTableById
     */
    default ResponseEntity<UnifiedApiResponse> getTableById(String xTenantID,
        Integer id) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * PUT /tables/{id} : Update a table
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param id  (required)
     * @param tableCreationDTO  (required)
     * @return Table updated successfully (status code 200)
     *         or Table not found (status code 404)
     * @see TablesApi#updateTable
     */
    default ResponseEntity<UnifiedApiResponse> updateTable(String xTenantID,
        Integer id,
        TableCreationDTO tableCreationDTO) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
