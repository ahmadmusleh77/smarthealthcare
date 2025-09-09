package com.example.smarthealthcare.controller;

import com.example.smarthealthcare.dto.DoctorDtos.CreateDoctorRequest;
import com.example.smarthealthcare.dto.DoctorDtos.UpdateDoctorRequest;
import com.example.smarthealthcare.model.Doctor;
import com.example.smarthealthcare.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) { this.doctorService = doctorService; }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Doctor create(@Valid @RequestBody CreateDoctorRequest req) {
        return doctorService.create(req);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Doctor update(@PathVariable Long id, @RequestBody UpdateDoctorRequest req) {
        return doctorService.update(id, req);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        doctorService.delete(id);
    }

    @PreAuthorize("permitAll()")
    @GetMapping("/{id}")
    public Doctor getById(@PathVariable Long id) {
        return doctorService.getById(id);
    }

    @PreAuthorize("permitAll()")
    @GetMapping
    public List<Doctor> list() {
        return doctorService.list();
    }

    @PreAuthorize("permitAll()")
    @GetMapping("/search/{specialty}")
    public List<Doctor> search(@PathVariable String specialty) {
        return doctorService.searchBySpecialty(specialty);
    }
}
