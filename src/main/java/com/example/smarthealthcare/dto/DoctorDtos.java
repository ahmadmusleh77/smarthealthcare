package com.example.smarthealthcare.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

public interface DoctorDtos {

    @Data
    class CreateDoctorRequest {
        @NotBlank private String name;
        @NotBlank private String specialty;
        private String availability;
    }

    @Data
    class UpdateDoctorRequest {
        private String name;
        private String specialty;
        private String availability;
    }
}
