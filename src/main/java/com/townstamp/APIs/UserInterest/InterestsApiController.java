package com.townstamp.APIs.UserInterest;

import com.townstamp.entityDTO.InterestDTO;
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

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-27T10:13:08.147326700+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
@Controller
@RequestMapping("${openapi.townStamp.base-path:}")
public class InterestsApiController implements InterestsApi {

    private final InterestsApiDelegate delegate;

    public InterestsApiController(@Autowired(required = false) InterestsApiDelegate delegate) {
        this.delegate = Optional.ofNullable(delegate).orElse(new InterestsApiDelegate() {});
    }

    @Override
    public InterestsApiDelegate getDelegate() {
        return delegate;
    }

}
