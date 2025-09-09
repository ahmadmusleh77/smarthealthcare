package com.example.smarthealthcare.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

public interface PatientDtos {

    @Data
    class CreatePatientRequest {
        @NotBlank private String name;
        private String phone;
        private String address;
    }

    @Data
    class UpdatePatientRequest {
        private String name;
        private String phone;
        private String address;
    }
}
