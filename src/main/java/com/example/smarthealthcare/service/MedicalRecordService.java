package com.example.smarthealthcare.service;

import com.example.smarthealthcare.mongo.MedicalRecordDocument;
import com.example.smarthealthcare.mongo.MedicalRecordMongoRepository;
import com.example.smarthealthcare.dto.MedicalRecordDtos.CreateMedicalRecordRequest;
import com.example.smarthealthcare.dto.MedicalRecordDtos.UpdateMedicalRecordRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicalRecordService {

    private final MedicalRecordMongoRepository repo;

    public MedicalRecordDocument create(CreateMedicalRecordRequest req) {
        var rec = MedicalRecordDocument.builder()
                .patientId(req.getPatientId())
                .labResults(req.getLabResults())
                .attachments(req.getAttachments())
                .build();
        return repo.save(rec);
    }

    public MedicalRecordDocument getById(String id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Medical record not found"));
    }

    public List<MedicalRecordDocument> findByPatient(Long patientId) {
        return repo.findByPatientId(patientId);
    }

    public MedicalRecordDocument update(String id, UpdateMedicalRecordRequest req) {
        var rec = getById(id);
        if (req.getLabResults() != null)   rec.setLabResults(req.getLabResults());
        if (req.getAttachments() != null)  rec.setAttachments(req.getAttachments());
        return repo.save(rec);
    }

    public void delete(String id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Medical record not found");
        }
        repo.deleteById(id);
    }
}