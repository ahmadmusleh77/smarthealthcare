package com.example.smarthealthcare.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

public interface AppointmentDtos {

    @Data
    class BookRequest {
        @NotNull private Long doctorId;
        @NotNull private Long patientId;
        @NotNull private LocalDateTime startTime;
        @NotNull private LocalDateTime endTime;
    }
}
