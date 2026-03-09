package com.example.SpringRestHospital.services;



import com.example.SpringRestHospital.entity.Patient;
import com.example.SpringRestHospital.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    // Save a new patient
    public Patient savePatient(Patient patient) {
        return patientRepository.save(patient);
    }

    // Update existing patient
    public Patient updatePatient(Patient patient) {
        return patientRepository.save(patient);
    }

    // Delete patient by ID
    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }

    // Get patient by ID
    public Patient getPatientById(Long id) {
        return patientRepository.findById(id).orElse(null);
    }

    // Get all patients
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // Search patients by name (partial match)
    public List<Patient> findByFullName(String name) {
        return patientRepository.findByFullNameContaining(name);
    }

    // Search patients by phone
    public List<Patient> findByPhone(String phone) {
        return patientRepository.findByPhone(phone);
    }
}


