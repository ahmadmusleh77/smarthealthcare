package com.example.smarthealthcare.controller;

import com.example.smarthealthcare.dto.PatientDtos.CreatePatientRequest;
import com.example.smarthealthcare.dto.PatientDtos.UpdatePatientRequest;
import com.example.smarthealthcare.model.Patient;
import com.example.smarthealthcare.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) { this.patientService = patientService; }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Patient create(@Valid @RequestBody CreatePatientRequest req) { return patientService.create(req); }

    @PreAuthorize("hasAnyRole('ADMIN','PATIENT')")
    @PutMapping("/{id}")
    public Patient update(@PathVariable Long id, @RequestBody UpdatePatientRequest req) {
        return patientService.update(id, req);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { patientService.delete(id); }

    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    @GetMapping("/{id}")
    public Patient getById(@PathVariable Long id) { return patientService.getById(id); }

    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    @GetMapping
    public List<Patient> list() { return patientService.list(); }
}
