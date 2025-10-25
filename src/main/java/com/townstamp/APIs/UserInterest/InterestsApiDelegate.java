package com.townstamp.APIs.UserInterest;

import com.townstamp.entityDTO.InterestDTO;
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
 * A delegate to be called by the {@link InterestsApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-25T16:26:03.567583800+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface InterestsApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * GET /interests/adventure-travels : Get all adventure travel options
     *
     * @return List of adventure travel options (status code 200)
     * @see InterestsApi#interestsAdventureTravelsGet
     */
    default ResponseEntity<List<String>> interestsAdventureTravelsGet() {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "[ \"HIKING\", \"HIKING\" ]";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * DELETE /interests/{id} : Delete Interest by ID
     *
     * @param xTenantID Tenant identifier for multi-tenancy (required)
     * @param userId  (required)
     * @return Interest deleted successfully (status code 204)
     *         or Interest not found (status code 404)
     * @see InterestsApi#interestsIdDelete
     */
    default ResponseEntity<Void> interestsIdDelete(String xTenantID,
        Long userId) {
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /interests/{id} : Get Interest by ID
     *
     * @param xTenantID Tenant identifier for multi-tenancy (required)
     * @param userId  (required)
     * @return Interest found (status code 200)
     *         or Interest not found (status code 404)
     * @see InterestsApi#interestsIdGet
     */
    default ResponseEntity<UnifiedApiResponse> interestsIdGet(String xTenantID,
        Long userId) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"adventureTravels\" : \"HIKING,STARGAZING\", \"lifestylePersonalities\" : \"READING_JOURNALING,PHOTOGRAPHY\", \"sportsFitness\" : \"YOGA,RUNNING\" }, \"meta\" : { \"error\" : \"Example of error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * PUT /interests/{id} : Update Interest by ID
     *
     * @param xTenantID Tenant identifier for multi-tenancy (required)
     * @param userId  (required)
     * @param interestDTO  (required)
     * @return Interest updated successfully (status code 200)
     *         or Interest not found (status code 404)
     * @see InterestsApi#interestsIdPut
     */
    default ResponseEntity<UnifiedApiResponse> interestsIdPut(String xTenantID,
        Long userId,
        InterestDTO interestDTO) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"adventureTravels\" : \"HIKING,STARGAZING\", \"lifestylePersonalities\" : \"READING_JOURNALING,PHOTOGRAPHY\", \"sportsFitness\" : \"YOGA,RUNNING\" }, \"meta\" : { \"error\" : \"Example of error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /interests/lifestyle-personalities : Get all lifestyle personality options
     *
     * @return List of lifestyle personality options (status code 200)
     * @see InterestsApi#interestsLifestylePersonalitiesGet
     */
    default ResponseEntity<List<String>> interestsLifestylePersonalitiesGet() {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "[ \"READING_JOURNALING\", \"READING_JOURNALING\" ]";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * POST /interests : Create a new Interest
     *
     * @param xTenantID Tenant identifier for multi-tenancy (required)
     * @param userId  (required)
     * @param interestDTO  (required)
     * @return Interest created successfully (status code 201)
     * @see InterestsApi#interestsPost
     */
    default ResponseEntity<UnifiedApiResponse> interestsPost(String xTenantID,
        Long userId,
        InterestDTO interestDTO) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"adventureTravels\" : \"HIKING,STARGAZING\", \"lifestylePersonalities\" : \"READING_JOURNALING,PHOTOGRAPHY\", \"sportsFitness\" : \"YOGA,RUNNING\" }, \"meta\" : { \"error\" : \"Example of error message for API\", \"httpResponse\" : \"BAD_REQUEST\", \"responseCode\" : 400 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /interests/sports-fitness : Get all sports &amp; fitness options
     *
     * @return List of sports &amp; fitness options (status code 200)
     * @see InterestsApi#interestsSportsFitnessGet
     */
    default ResponseEntity<List<String>> interestsSportsFitnessGet() {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "[ \"YOGA\", \"YOGA\" ]";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
