package com.townstamp.APIs.Cities;

import com.townstamp.entityDTO.CreateCitySchemaRequest;
import com.townstamp.entityDTO.UnifiedApiResponse;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import jakarta.annotation.Generated;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-26T09:50:56.529055600+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
@Controller
@RequestMapping("${openapi.citySchema.base-path:}")
public class CityApiController implements CityApi {

    private final CityApiDelegate delegate;

    public CityApiController(@Autowired(required = false) CityApiDelegate delegate) {
        this.delegate = Optional.ofNullable(delegate).orElse(new CityApiDelegate() {});
    }

    @Override
    public CityApiDelegate getDelegate() {
        return delegate;
    }

}
