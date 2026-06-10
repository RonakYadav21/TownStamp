package com.townstamp.APIs.Vibes;

import java.math.BigDecimal;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.VenueTypeDTO;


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

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-05-29T16:40:44.853349800+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
@Controller
@RequestMapping("${openapi.vibesVenueTypes.base-path:}")
public class VibesApiController implements VibesApi {

    private final VibesApiDelegate delegate;

    public VibesApiController(@Autowired(required = false) VibesApiDelegate delegate) {
        this.delegate = Optional.ofNullable(delegate).orElse(new VibesApiDelegate() {});
    }

    @Override
    public VibesApiDelegate getDelegate() {
        return delegate;
    }

}
