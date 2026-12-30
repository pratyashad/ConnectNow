package com.connectnow.authservice.dto;

import com.connectnow.authservice.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponseDto {

    private String email;
    private Long userId;
    private Role role;
    private String accessToken;
    private String tokenType;

}
