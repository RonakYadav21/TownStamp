package com.townstamp.APIs.tablefilter;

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

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-05-29T16:40:44.276619700+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
@Controller
@RequestMapping("${openapi.tableFilter.base-path:/api}")
public class TablesfilterApiController implements TablesfilterApi {

    private final TablesfilterApiDelegate delegate;

    public TablesfilterApiController(@Autowired(required = false) TablesfilterApiDelegate delegate) {
        this.delegate = Optional.ofNullable(delegate).orElse(new TablesfilterApiDelegate() {});
    }

    @Override
    public TablesfilterApiDelegate getDelegate() {
        return delegate;
    }

}
