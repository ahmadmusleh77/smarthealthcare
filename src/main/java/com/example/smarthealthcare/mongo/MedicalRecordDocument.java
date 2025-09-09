package com.example.smarthealthcare.mongo;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "medical_records")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class MedicalRecordDocument {
    @Id
    private String id;

    private Long patientId;
    private List<String> labResults;
    private List<String> attachments;
}
