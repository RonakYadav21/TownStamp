package com.townstamp.APIs.userPreference;

import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.UserPreferenceDTO;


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

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-27T10:13:07.066036900+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
@Controller
@RequestMapping("${openapi.userPreferences.base-path:}")
public class PreferencesApiController implements PreferencesApi {

    private final PreferencesApiDelegate delegate;

    public PreferencesApiController(@Autowired(required = false) PreferencesApiDelegate delegate) {
        this.delegate = Optional.ofNullable(delegate).orElse(new PreferencesApiDelegate() {});
    }

    @Override
    public PreferencesApiDelegate getDelegate() {
        return delegate;
    }

}
