package com.example.smarthealthcare.repository;

import com.example.smarthealthcare.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> { }
