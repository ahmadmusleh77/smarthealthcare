package com.example.smarthealthcare.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

public interface PrescriptionDtos {

    @Data
    class CreatePrescriptionRequest {
        @NotNull private Long patientId;
        @NotNull private Long doctorId;
        private Long appointmentId;
        private String notes;
        private List<String> medicines;
    }
}
