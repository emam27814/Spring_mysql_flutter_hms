package com.example.SpringRestHospital.services;

import com.example.SpringRestHospital.entity.Prescription;
import com.example.SpringRestHospital.repository.PrescriptionRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;

    public PrescriptionService(PrescriptionRepository prescriptionRepository) {
        this.prescriptionRepository = prescriptionRepository;
    }

    public Prescription createPrescription(Prescription prescription) {
        return prescriptionRepository.save(prescription);
    }

    public Prescription getPrescriptionById(Long id) {
        return prescriptionRepository.findById(id).orElse(null);
    }

    public List<Prescription> getAllPrescriptions() {
        return prescriptionRepository.findAll();
    }

    public Prescription updatePrescription(Long id, Prescription prescription) {
        Optional<Prescription> existing = prescriptionRepository.findById(id);
        if (existing.isPresent()) {
            prescription.setId(id);
            return prescriptionRepository.save(prescription);
        }
        return null;
    }

    public void deletePrescription(Long id) {
        prescriptionRepository.deleteById(id);
    }

    // Custom queries
    public List<Prescription> findByPatientId(Long patientId) {
        return prescriptionRepository.findByPatientId(patientId);
    }

    public List<Prescription> findByDoctorId(Long doctorId) {
        return prescriptionRepository.findByDoctorId(doctorId);
    }

    public List<Prescription> findByPrescriptionDate(Date date) {
        return prescriptionRepository.findByPrescriptionDate(date);
    }
}
