package com.connectnow.userservice.dto;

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
public class UserUpdateRequestDto {

    @NotBlank(message = "Name is required")
    private String fullName;

    @NotBlank(message = "Phone number is required")
    @Size(max=10,message = "Phone number cannot exceed 10")
    private String phone;
}
