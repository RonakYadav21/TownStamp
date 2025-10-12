package com.townstamp.delegate;
import com.townstamp.APIs.Cities.CityApiDelegate;
import com.townstamp.entityDTO.CreateCitySchemaRequest;
import com.townstamp.entityDTO.CreateUserRequest;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.service.CityService;
import com.townstamp.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.NativeWebRequest;

import java.util.List;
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
    public ResponseEntity<Void> createCitySchema(CreateCitySchemaRequest createCitySchemaRequest) {
        cityService.createSchemaForCity(createCitySchemaRequest.getCityName());
//        return ResponseEntity.ok("Schema created successfully for city: " + createCitySchemaRequest.getCityName());
        return null;
    }

    @Override
    public ResponseEntity<List<String>> listSchemas() {
        return ResponseEntity.ok(cityService.listAllSchemas());
    }
}

class CityRequest {
    private String cityName;
    public String getCityName() { return cityName; }
    public void setCityName(String cityName) { this.cityName = cityName; }
}

