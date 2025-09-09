package com.example.smarthealthcare.controller;

import com.example.smarthealthcare.dto.AppointmentDtos.BookRequest;
import com.example.smarthealthcare.model.Appointment;
import com.example.smarthealthcare.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) { this.appointmentService = appointmentService; }

    @PreAuthorize("hasRole('PATIENT')")
    @PostMapping("/book")
    public Appointment book(@Valid @RequestBody BookRequest req) { return appointmentService.book(req); }

    @PreAuthorize("hasAnyRole('PATIENT','ADMIN')")
    @PostMapping("/cancel")
    public void cancel(@RequestParam Long doctorId, @RequestParam LocalDateTime startTime) {
        appointmentService.cancel(doctorId, startTime);
    }

    @PreAuthorize("hasRole('DOCTOR')")
    @PostMapping("/complete")
    public void complete(@RequestParam Long doctorId, @RequestParam LocalDateTime startTime) {
        appointmentService.complete(doctorId, startTime);
    }
}
