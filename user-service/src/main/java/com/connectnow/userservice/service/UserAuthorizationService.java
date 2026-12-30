package com.connectnow.userservice.service;

import com.connectnow.userservice.repository.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class UserAuthorizationService {

    private UserRepository userRepository;

    public UserAuthorizationService(UserRepository userRepository){
        this.userRepository=userRepository;
    }

    public boolean isOwner(Long id,String email ){

        return userRepository.findById(id)
                .map(user->user.getEmail().equalsIgnoreCase(email))
                .orElse(false);
    }
}
