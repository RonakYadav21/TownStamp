package com.townstamp.APIs.UserRating;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;
import jakarta.annotation.Generated;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-29T17:04:14.366118500+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
@Controller
@RequestMapping("${openapi.userRating.base-path:}")
public class UserRatingsApiController implements UserRatingsApi {

    private final UserRatingsApiDelegate delegate;

    public UserRatingsApiController(@Autowired(required = false) UserRatingsApiDelegate delegate) {
        this.delegate = Optional.ofNullable(delegate).orElse(new UserRatingsApiDelegate() {});
    }

    @Override
    public UserRatingsApiDelegate getDelegate() {
        return delegate;
    }

}
