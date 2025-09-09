package com.example.smarthealthcare.service;

import com.example.smarthealthcare.dto.PatientDtos.CreatePatientRequest;
import com.example.smarthealthcare.dto.PatientDtos.UpdatePatientRequest;
import com.example.smarthealthcare.model.Patient;
import com.example.smarthealthcare.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository patientRepo;

    public PatientService(PatientRepository patientRepo) {
        this.patientRepo = patientRepo;
    }

    @Transactional
    public Patient create(CreatePatientRequest req) {
        Patient p = Patient.builder()
                .name(req.getName())
                .phone(req.getPhone())
                .address(req.getAddress())
                .build();
        return patientRepo.save(p);
    }

    @Transactional
    public Patient update(Long id, UpdatePatientRequest req) {
        Patient p = patientRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found with id " + id));
        if (req.getName() != null) p.setName(req.getName());
        if (req.getPhone() != null) p.setPhone(req.getPhone());
        if (req.getAddress() != null) p.setAddress(req.getAddress());
        return patientRepo.save(p);
    }

    public void delete(Long id) { patientRepo.deleteById(id); }

    public List<Patient> list() { return patientRepo.findAll(); }

    public Patient getById(Long id) {
        return patientRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found with id " + id));
    }
}
