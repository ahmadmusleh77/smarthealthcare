package com.example.smarthealthcare.mongo;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

@Document(collection = "prescriptions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PrescriptionDocument {
    @Id
    private String id;

    private Long patientId;
    private Long doctorId;
    private Long appointmentId;

    private String notes;
    private List<String> medicines;
    private Instant createdAt;
}
