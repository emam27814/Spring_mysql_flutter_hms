package com.example.SpringRestHospital.services;

import com.example.SpringRestHospital.entity.Medicine;
import com.example.SpringRestHospital.repository.MedicineRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicineService {

    private final MedicineRepository medicineRepository;

    public MedicineService(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    public Medicine createMedicine(Medicine medicine) {
        return medicineRepository.save(medicine);
    }

    public Medicine getMedicineById(Long id) {
        return medicineRepository.findById(id).orElse(null);
    }

    public List<Medicine> getAllMedicines() {
        return medicineRepository.findAll();
    }

    public Medicine updateMedicine(Long id, Medicine medicine) {
        Optional<Medicine> existing = medicineRepository.findById(id);
        if (existing.isPresent()) {
            medicine.setId(id);
            return medicineRepository.save(medicine);
        }
        return null;
    }

    public void deleteMedicine(Long id) {
        medicineRepository.deleteById(id);
    }

    // Custom queries
    public List<Medicine> findByPrescriptionId(Long prescriptionId) {
        return medicineRepository.findByPrescriptionId(prescriptionId);
    }
}
