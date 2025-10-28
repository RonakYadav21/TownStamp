package com.townstamp.delegate;
import com.townstamp.APIs.Cities.CityApiDelegate;
import com.townstamp.entityDTO.CreateCitySchemaRequest;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.service.CityService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.NativeWebRequest;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
//@RequestMapping("/city")
public class CityApiDelegateImpl implements CityApiDelegate {

    private final CityService cityService;

    public CityApiDelegateImpl(CityService cityService) {
        this.cityService = cityService;
    }

    @Override
    public Optional<NativeWebRequest> getRequest() {
        return CityApiDelegate.super.getRequest();
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> createCitySchema(CreateCitySchemaRequest createCitySchemaRequest) {
        cityService.createSchemaForCity(createCitySchemaRequest.getCityName());
//        return ResponseEntity.ok("Schema created successfully for city: " + createCitySchemaRequest.getCityName());
        return null;
    }

    @Override
    
    public ResponseEntity<UnifiedApiResponse> listSchemas() {
        List<Map<String, Object>> schemas = cityService.listAllSchemas();

        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse()
                .error(null)
                .responseCode(HttpStatus.OK.value())
                .httpResponse(HttpStatus.OK.getReasonPhrase());

        response.setMeta(meta);
        response.setData(schemas);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

class CityRequest {
    private String cityName;
    public String getCityName() { return cityName; }
    public void setCityName(String cityName) { this.cityName = cityName; }
}

