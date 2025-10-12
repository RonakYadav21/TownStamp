package com.townstamp.service;

import com.townstamp.entity.Users;
import com.townstamp.entityDTO.CreateUserRequest;
import com.townstamp.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void createUser(CreateUserRequest createUserRequest) {
        Users user = new Users();
        user.setName(createUserRequest.getName());
        userRepository.save(user);
    }

}
