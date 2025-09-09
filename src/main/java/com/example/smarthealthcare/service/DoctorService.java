package com.example.smarthealthcare.service;

import com.example.smarthealthcare.dto.DoctorDtos.CreateDoctorRequest;
import com.example.smarthealthcare.dto.DoctorDtos.UpdateDoctorRequest;
import com.example.smarthealthcare.model.Doctor;
import com.example.smarthealthcare.repository.DoctorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepo;

    public DoctorService(DoctorRepository doctorRepo) {
        this.doctorRepo = doctorRepo;
    }

    @Transactional
    public Doctor create(CreateDoctorRequest req) {
        Doctor d = Doctor.builder()
                .name(req.getName())
                .specialty(req.getSpecialty())
                .availability(req.getAvailability())
                .build();
        return doctorRepo.save(d);
    }

    @Transactional
    public Doctor update(Long id, UpdateDoctorRequest req) {
        Doctor d = doctorRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found: " + id));

        if (req.getName() != null) d.setName(req.getName());
        if (req.getSpecialty() != null) d.setSpecialty(req.getSpecialty());
        if (req.getAvailability() != null) d.setAvailability(req.getAvailability());

        return doctorRepo.save(d);
    }

    @Transactional
    public void delete(Long id) {
        if (!doctorRepo.existsById(id)) {
            throw new EntityNotFoundException("Doctor not found: " + id);
        }
        doctorRepo.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Doctor getById(Long id) {
        return doctorRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<Doctor> list() {
        return doctorRepo.findAll();
    }

    @Transactional(readOnly = true)
    public List<Doctor> searchBySpecialty(String specialty) {
        return doctorRepo.findBySpecialtyIgnoreCase(specialty);
    }
}
