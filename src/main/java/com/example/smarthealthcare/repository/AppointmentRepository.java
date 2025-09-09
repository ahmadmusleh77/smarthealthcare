package com.example.smarthealthcare.repository;

import com.example.smarthealthcare.model.Appointment;
import com.example.smarthealthcare.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Optional;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    boolean existsByDoctorAndStartTime(Doctor doctor, LocalDateTime startTime);
    Optional<Appointment> findByDoctorIdAndStartTime(Long doctorId, LocalDateTime startTime);
}
