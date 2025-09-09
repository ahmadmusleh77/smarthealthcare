package com.example.smarthealthcare.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.util.List;

public interface MedicalRecordDtos {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    class CreateMedicalRecordRequest {
        @NotNull @Positive
        private Long patientId;
        private List<String> labResults;
        private List<String> attachments;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    class UpdateMedicalRecordRequest {
        private List<String> labResults;
        private List<String> attachments;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    class MedicalRecordResponse {
        private String id;
        private Long patientId;
        private List<String> labResults;
        private List<String> attachments;
    }
}