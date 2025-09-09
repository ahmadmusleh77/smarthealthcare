package com.example.smarthealthcare.dto;

import com.example.smarthealthcare.model.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

public interface AuthDtos {

    @Data
    class RegisterRequest {
        @NotBlank
        private String username;
        @NotBlank
        private String password;
        @NotNull
        private Role role; // ADMIN/DOCTOR/PATIENT
    }

    @Data
    class LoginRequest {
        @NotBlank
        private String username;
        @NotBlank
        private String password;
    }

    @Data
    class JwtResponse {
        private final String token;
    }
}
