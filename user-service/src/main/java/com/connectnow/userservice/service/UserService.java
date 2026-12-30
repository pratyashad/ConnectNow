package com.connectnow.userservice.service;

import com.connectnow.userservice.dto.UserRegistrationRequestDto;
import com.connectnow.userservice.dto.UserResponseDto;
import com.connectnow.userservice.dto.UserUpdateRequestDto;
import com.connectnow.userservice.entity.User;
import com.connectnow.userservice.exception.UserAlreadyExistException;
import com.connectnow.userservice.exception.UserNotFoundException;
import com.connectnow.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository)
    {
     this.userRepository=userRepository;
    }

    public UserResponseDto registerUser(UserRegistrationRequestDto request){

        if(userRepository.existsByEmail(request.getEmail()))
        {
            throw new UserAlreadyExistException("Email already registered.");
        }

        if(userRepository.existsByUsername(request.getUsername()))
        {
            throw new UserAlreadyExistException("Username already taken.");
        }

        User user=User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .fullName(request.getFullName())
                .phone(request.getPhone())
                .role(request.getRole())
                .build();

        User savedUser=userRepository.save(user);

        return UserResponseDto.builder()
                .id(savedUser.getId())
                .username(savedUser.getUsername())
                .fullName(savedUser.getFullName())
                .email(savedUser.getEmail())
                .phone(savedUser.getPhone())
                .role(savedUser.getRole())
                .build();
    }

    public UserResponseDto getUserById(Long id){

        User savedUser=userRepository.findById(id)
                .orElseThrow(()->new UserNotFoundException("User with ID: "+id+"does not exist"));

        return UserResponseDto.builder()
                .id(savedUser.getId())
                .username(savedUser.getUsername())
                .fullName(savedUser.getFullName())
                .email(savedUser.getEmail())
                .phone(savedUser.getPhone())
                .role(savedUser.getRole())
                .build();
    }


    public UserResponseDto updateUser(Long id,UserUpdateRequestDto updateUser)
    {
        User user=userRepository.findById(id)
                .orElseThrow(()-> new UserNotFoundException("User with ID: "+id+"does not exist"));

        user.setFullName(updateUser.getFullName());
        user.setPhone(updateUser.getPhone());

        User savedUser=userRepository.save(user);

        return UserResponseDto.builder()
                .id(savedUser.getId())
                .username(savedUser.getUsername())
                .fullName(savedUser.getFullName())
                .email(savedUser.getEmail())
                .phone(savedUser.getPhone())
                .role(savedUser.getRole())
                .build();
    }

    public List<UserResponseDto> getAllUser()
    {
        List<User> users=userRepository.findAll();

        return users.stream()
                .map(user->UserResponseDto.builder()
                        .id(user.getId())
                        .username(user.getUsername())
                        .fullName(user.getFullName())
                        .email(user.getEmail())
                        .phone(user.getPhone())
                        .role(user.getRole())
                        .build())
                .toList();

    }

    public void deleteUser(Long id)
    {
        User user=userRepository.findById(id)
                .orElseThrow(()-> new UserNotFoundException("User with ID: "+id+"does not exist"));

        userRepository.delete(user);
    }

}
