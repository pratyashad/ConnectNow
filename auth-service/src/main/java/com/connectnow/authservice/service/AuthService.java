package com.connectnow.authservice.service;

import com.connectnow.authservice.dto.LoginRequestDto;
import com.connectnow.authservice.dto.LoginResponseDto;
import com.connectnow.authservice.dto.RegisterRequestDto;
import com.connectnow.authservice.dto.RegisterResponseDto;
import com.connectnow.authservice.entity.AuthUser;
import com.connectnow.authservice.entity.Role;
import com.connectnow.authservice.exception.PasswordMismatchException;
import com.connectnow.authservice.exception.UserAlreadyExistException;
import com.connectnow.authservice.exception.UserDoesnotExistException;
import com.connectnow.authservice.exception.UserNotEnabledException;
import com.connectnow.authservice.repository.AuthRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthRepository authRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(AuthRepository authRepository, PasswordEncoder passwordEncoder,JwtService jwtService)
    {
        this.authRepository=authRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService=jwtService;
    }

    //Authentication STEP 1
    public RegisterResponseDto registerUser(RegisterRequestDto request){

        if(authRepository.existsByEmail(request.getEmail())){
            throw new UserAlreadyExistException("Email already registered");
        }

        String encodedPassword=passwordEncoder.encode(request.getPassword());

        AuthUser user= AuthUser.builder()
                .email(request.getEmail())
                .password(encodedPassword)
                .role(Role.CANDIDATE)
                .enabled(true)
                .build();

        AuthUser savedUser= authRepository.save(user);

        return RegisterResponseDto.builder()
                .id(savedUser.getId())
                .email(savedUser.getEmail())
                .role(savedUser.getRole())
                .build();

    }

    //Authentication STEP 2
    public LoginResponseDto loginUser(LoginRequestDto request) {
        AuthUser user = authRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UserDoesnotExistException("No registered user with Email: " + request.getEmail() + " found."));

        if (!user.isEnabled()) {
            throw new UserNotEnabledException("User not enabled.");
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new PasswordMismatchException("Incorrect password!");
        }

        String jwtToken=jwtService.generateJwtToken(user);

        return LoginResponseDto.builder()
                .email(user.getEmail())
                .userId(user.getId())
                .role(user.getRole())
                .accessToken(jwtToken)
                .tokenType("Bearer")
                .build();
    }
}
