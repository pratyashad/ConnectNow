package com.connectnow.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRegistrationRequestDto {

    @NotBlank(message = "Username cannot be empty")
    @Size(max=20,message = "Username cannot exceed 20 characters")
    private String username;

    @NotBlank(message = "Name cannot be empty")
    private String fullName;

    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Provide valid email address")
    private String email;

    @NotBlank(message = "Phone number cannot be empty")
    @Size(max=10,message = "Phone number cannot exceed 10")
    private String phone;

    @NotBlank(message= "Role cannot be empty")
    private String role;
}
