package com.example.smarthealthcare.service;

import com.example.smarthealthcare.dto.PrescriptionDtos.CreatePrescriptionRequest;
import com.example.smarthealthcare.mongo.PrescriptionDocument;
import com.example.smarthealthcare.repository.PrescriptionRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepo;

    public PrescriptionService(PrescriptionRepository prescriptionRepo) {
        this.prescriptionRepo = prescriptionRepo;
    }

    public PrescriptionDocument addPrescription(CreatePrescriptionRequest req) {
        PrescriptionDocument doc = PrescriptionDocument.builder()
                .patientId(req.getPatientId())
                .doctorId(req.getDoctorId())
                .appointmentId(req.getAppointmentId())
                .notes(req.getNotes())
                .medicines(req.getMedicines())
                .createdAt(Instant.now())
                .build();
        return prescriptionRepo.save(doc);
    }

    public List<PrescriptionDocument> getHistory(Long patientId) {
        return prescriptionRepo.findByPatientId(patientId);
    }
}
