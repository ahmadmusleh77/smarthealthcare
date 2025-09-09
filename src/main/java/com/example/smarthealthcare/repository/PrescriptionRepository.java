package com.example.smarthealthcare.repository;

import com.example.smarthealthcare.mongo.PrescriptionDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PrescriptionRepository extends MongoRepository<PrescriptionDocument, String> {
    List<PrescriptionDocument> findByPatientId(Long patientId);
}
