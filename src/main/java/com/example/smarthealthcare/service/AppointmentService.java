package com.example.smarthealthcare.service;

import com.example.smarthealthcare.dto.AppointmentDtos.BookRequest;
import com.example.smarthealthcare.model.*;
import com.example.smarthealthcare.repository.AppointmentRepository;
import com.example.smarthealthcare.repository.DoctorRepository;
import com.example.smarthealthcare.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class AppointmentService {

    private final AppointmentRepository apptRepo;
    private final DoctorRepository doctorRepo;
    private final PatientRepository patientRepo;

    public AppointmentService(AppointmentRepository apptRepo, DoctorRepository doctorRepo, PatientRepository patientRepo) {
        this.apptRepo = apptRepo;
        this.doctorRepo = doctorRepo;
        this.patientRepo = patientRepo;
    }

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public Appointment book(BookRequest req) {
        Doctor d = doctorRepo.findById(req.getDoctorId()).orElseThrow();
        Patient p = patientRepo.findById(req.getPatientId()).orElseThrow();
        LocalDateTime start = req.getStartTime();
        if (apptRepo.existsByDoctorAndStartTime(d, start)) {
            throw new IllegalStateException("Time slot already taken");
        }
        Appointment a = Appointment.builder()
                .doctor(d)
                .patient(p)
                .startTime(start)
                .endTime(req.getEndTime())
                .status(AppointmentStatus.BOOKED)
                .build();
        return apptRepo.save(a);
    }

    @Transactional
    public void cancel(Long doctorId, LocalDateTime startTime) {
        Appointment a = apptRepo.findByDoctorIdAndStartTime(doctorId, startTime)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found"));
        a.setStatus(AppointmentStatus.CANCELLED);
        apptRepo.save(a);
    }

    @Transactional
    public void complete(Long doctorId, LocalDateTime startTime) {
        Appointment a = apptRepo.findByDoctorIdAndStartTime(doctorId, startTime)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found"));
        a.setStatus(AppointmentStatus.COMPLETED);
        apptRepo.save(a);
    }
}
