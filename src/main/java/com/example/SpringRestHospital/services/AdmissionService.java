package com.example.SpringRestHospital.services;




import com.example.SpringRestHospital.entity.Admission;
import com.example.SpringRestHospital.repository.AdmissionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdmissionService {

    private final AdmissionRepository admissionRepository;

    public AdmissionService(AdmissionRepository admissionRepository) {
        this.admissionRepository = admissionRepository;
    }

    public Admission createAdmission(Admission admission) {
        return admissionRepository.save(admission);
    }

    public Admission getAdmissionById(Long id) {
        return admissionRepository.findById(id).orElse(null);
    }

    public List<Admission> getAllAdmissions() {
        return admissionRepository.findAll();
    }

    public Admission updateAdmission(Long id, Admission admission) {
        Optional<Admission> existing = admissionRepository.findById(id);
        if (existing.isPresent()) {
            admission.setId(id);
            return admissionRepository.save(admission);
        }
        return null;
    }

    public void deleteAdmission(Long id) {
        admissionRepository.deleteById(id);
    }
}

