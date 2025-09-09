package com.example.smarthealthcare.service;

import com.example.smarthealthcare.dto.AppointmentDtos.BookRequest;
import com.example.smarthealthcare.model.*;
import com.example.smarthealthcare.repository.AppointmentRepository;
import com.example.smarthealthcare.repository.DoctorRepository;
import com.example.smarthealthcare.repository.PatientRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;
import java.util.Optional;

public class AppointmentServiceTest {

    @Test
    void preventsDoubleBooking() {
        AppointmentRepository apptRepo = Mockito.mock(AppointmentRepository.class);
        DoctorRepository doctorRepo = Mockito.mock(DoctorRepository.class);
        PatientRepository patientRepo = Mockito.mock(PatientRepository.class);

        AppointmentService svc = new AppointmentService(apptRepo, doctorRepo, patientRepo);

        Doctor d = Doctor.builder().id(1L).name("Dr A").specialty("cardio").build();
        Patient p = Patient.builder().id(2L).name("Alice").build();

        Mockito.when(doctorRepo.findById(1L)).thenReturn(Optional.of(d));
        Mockito.when(patientRepo.findById(2L)).thenReturn(Optional.of(p));
        LocalDateTime start = LocalDateTime.now().plusDays(1);
        Mockito.when(apptRepo.existsByDoctorAndStartTime(d, start)).thenReturn(true);

        BookRequest req = new BookRequest();
        req.setDoctorId(1L); req.setPatientId(2L);
        req.setStartTime(start); req.setEndTime(start.plusMinutes(30));

        Assertions.assertThrows(IllegalStateException.class, () -> svc.book(req));
    }
}
