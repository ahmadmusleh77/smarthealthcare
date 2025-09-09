package com.example.smarthealthcare.repository;

import com.example.smarthealthcare.model.Doctor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    @Cacheable("doctorsBySpecialty")
    List<Doctor> findBySpecialtyIgnoreCase(String specialty);
}
