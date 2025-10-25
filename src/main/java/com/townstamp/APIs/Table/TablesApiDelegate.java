package com.townstamp.APIs.Table;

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
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-25T17:11:12.577750300+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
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
                    String exampleString = "{ \"data\" : { \"splitExpense\" : true, \"venueType\" : \"Cafe & Restaurant\", \"genderPreference\" : \"Female\", \"city\" : \"Indore\", \"latitude\" : \"22.719600\", \"description\" : \"Dinner and social meet-up\", \"venueName\" : \"The Olive Garden Café\", \"maxMembers\" : 6, \"tableImageUrl\" : \"https://example.com/image.jpg\", \"eventTime\" : \"20:00:00\", \"theme\" : \"Romantic Evening\", \"aboutEvent\" : \"Step into an evening of romance and fun...\", \"state\" : \"Madhya Pradesh\", \"isPremium\" : true, \"venueAddress\" : \"Roof Top, Hotel Alba Premier Opp C21 Mall, AB Rd, Indore, MP 452010\", \"longitude\" : \"75.857700\", \"eventDate\" : \"2025-10-07\" }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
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
    default ResponseEntity<Void> deleteTable(String xTenantID,
        Integer id) {
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /tables : Get all tables
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @return List of tables (status code 200)
     * @see TablesApi#getAllTables
     */
    default ResponseEntity<UnifiedApiResponse> getAllTables(String xTenantID) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"splitExpense\" : true, \"venueType\" : \"Cafe & Restaurant\", \"genderPreference\" : \"Female\", \"city\" : \"Indore\", \"latitude\" : \"22.719600\", \"description\" : \"Dinner and social meet-up\", \"venueName\" : \"The Olive Garden Café\", \"maxMembers\" : 6, \"tableImageUrl\" : \"https://example.com/image.jpg\", \"eventTime\" : \"20:00:00\", \"theme\" : \"Romantic Evening\", \"aboutEvent\" : \"Step into an evening of romance and fun...\", \"state\" : \"Madhya Pradesh\", \"isPremium\" : true, \"venueAddress\" : \"Roof Top, Hotel Alba Premier Opp C21 Mall, AB Rd, Indore, MP 452010\", \"longitude\" : \"75.857700\", \"eventDate\" : \"2025-10-07\" }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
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
                    String exampleString = "{ \"data\" : { \"splitExpense\" : true, \"venueType\" : \"Cafe & Restaurant\", \"genderPreference\" : \"Female\", \"city\" : \"Indore\", \"latitude\" : \"22.719600\", \"description\" : \"Dinner and social meet-up\", \"venueName\" : \"The Olive Garden Café\", \"maxMembers\" : 6, \"tableImageUrl\" : \"https://example.com/image.jpg\", \"eventTime\" : \"20:00:00\", \"theme\" : \"Romantic Evening\", \"aboutEvent\" : \"Step into an evening of romance and fun...\", \"state\" : \"Madhya Pradesh\", \"isPremium\" : true, \"venueAddress\" : \"Roof Top, Hotel Alba Premier Opp C21 Mall, AB Rd, Indore, MP 452010\", \"longitude\" : \"75.857700\", \"eventDate\" : \"2025-10-07\" }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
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
                    String exampleString = "{ \"data\" : { \"splitExpense\" : true, \"venueType\" : \"Cafe & Restaurant\", \"genderPreference\" : \"Female\", \"city\" : \"Indore\", \"latitude\" : \"22.719600\", \"description\" : \"Dinner and social meet-up\", \"venueName\" : \"The Olive Garden Café\", \"maxMembers\" : 6, \"tableImageUrl\" : \"https://example.com/image.jpg\", \"eventTime\" : \"20:00:00\", \"theme\" : \"Romantic Evening\", \"aboutEvent\" : \"Step into an evening of romance and fun...\", \"state\" : \"Madhya Pradesh\", \"isPremium\" : true, \"venueAddress\" : \"Roof Top, Hotel Alba Premier Opp C21 Mall, AB Rd, Indore, MP 452010\", \"longitude\" : \"75.857700\", \"eventDate\" : \"2025-10-07\" }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
