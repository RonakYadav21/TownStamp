package com.townstamp.APIs.Cities;

import com.townstamp.entityDTO.CreateCitySchemaRequest;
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
 * A delegate to be called by the {@link CityApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-27T10:13:04.719290700+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface CityApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /city/create : Create new city schema
     * Creates a new schema for the given city name.
     *
     * @param createCitySchemaRequest  (required)
     * @return Schema created successfully (status code 200)
     *         or Invalid input (status code 400)
     *         or Server error (status code 500)
     * @see CityApi#createCitySchema
     */
    default ResponseEntity<Void> createCitySchema(CreateCitySchemaRequest createCitySchemaRequest) {
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /city/list : List existing schemas
     * Lists all schemas starting with &#x60;schema_&#x60;
     *
     * @return Table created successfully (status code 200)
     * @see CityApi#listSchemas
     */
    default ResponseEntity<UnifiedApiResponse> listSchemas() {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"sampleField\" : \"sample data value\", \"description\" : \"This is an example of the data section.\" }, \"meta\" : { \"error\" : \"example of Error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
