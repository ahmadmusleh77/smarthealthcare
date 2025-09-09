package com.example.smarthealthcare.controller;

import com.example.smarthealthcare.dto.PrescriptionDtos.CreatePrescriptionRequest;
import com.example.smarthealthcare.mongo.PrescriptionDocument;
import com.example.smarthealthcare.service.PrescriptionService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    public PrescriptionController(PrescriptionService prescriptionService) { this.prescriptionService = prescriptionService; }

    @PreAuthorize("hasRole('DOCTOR')")
    @PostMapping
    public PrescriptionDocument create(@Valid @RequestBody CreatePrescriptionRequest req) {
        return prescriptionService.addPrescription(req);
    }

    @PreAuthorize("hasAnyRole('PATIENT','DOCTOR','ADMIN')")
    @GetMapping("/patient/{patientId}")
    public List<PrescriptionDocument> history(@PathVariable Long patientId) {
        return prescriptionService.getHistory(patientId);
    }
}
