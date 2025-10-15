package com.townstamp.delegate;

import com.townstamp.APIs.Users.UserApiDelegate;
import com.townstamp.entityDTO.CreateUserRequest;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.service.CityService;
import com.townstamp.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
public class UserApiDelegateImpl implements UserApiDelegate {

    private final UserService userService;
    public UserApiDelegateImpl( UserService userService) {
        this.userService = userService;
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> createUser(String xTenantID, CreateUserRequest createUserRequest) {
        userService.createUser(createUserRequest);
        return ResponseEntity.ok().body(new UnifiedApiResponse());
    }
}
