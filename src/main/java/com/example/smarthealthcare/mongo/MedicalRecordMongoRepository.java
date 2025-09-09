package com.example.smarthealthcare.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface MedicalRecordMongoRepository extends MongoRepository<MedicalRecordDocument, String> {
    List<MedicalRecordDocument> findByPatientId(Long patientId);
}