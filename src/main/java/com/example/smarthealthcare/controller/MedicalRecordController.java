package com.example.smarthealthcare.controller;
import com.example.smarthealthcare.mongo.MedicalRecordDocument;
import com.example.smarthealthcare.service.MedicalRecordService;
import com.example.smarthealthcare.dto.MedicalRecordDtos.CreateMedicalRecordRequest;
import com.example.smarthealthcare.dto.MedicalRecordDtos.UpdateMedicalRecordRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medical-records")
@RequiredArgsConstructor
public class MedicalRecordController {

    private final MedicalRecordService service;

    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    @PostMapping
    public MedicalRecordDocument create(@Valid @RequestBody CreateMedicalRecordRequest req) {
        return service.create(req);
    }

    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    @GetMapping("/{id}")
    public MedicalRecordDocument getById(@PathVariable String id) {
        return service.getById(id);
    }

    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    @PutMapping("/{id}")
    public MedicalRecordDocument update(@PathVariable String id,
                                        @RequestBody UpdateMedicalRecordRequest req) {
        return service.update(id, req);
    }

    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    @GetMapping("/patient/{patientId}")
    public List<MedicalRecordDocument> byPatient(@PathVariable Long patientId) {
        return service.findByPatient(patientId);
    }

    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}