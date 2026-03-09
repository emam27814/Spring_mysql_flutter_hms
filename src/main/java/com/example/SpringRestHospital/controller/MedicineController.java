package com.example.SpringRestHospital.controller;

import com.example.SpringRestHospital.entity.Medicine;
import com.example.SpringRestHospital.services.MedicineService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicines")
@Tag(name = "Medicine", description = "CRUD operations for Medicines")
public class MedicineController {

    private final MedicineService medicineService;

    public MedicineController(MedicineService medicineService) {
        this.medicineService = medicineService;
    }

    @PostMapping
    @Operation(summary = "Create a new medicine")
    public ResponseEntity<Medicine> createMedicine(@RequestBody Medicine medicine) {
        return ResponseEntity.ok(medicineService.createMedicine(medicine));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get medicine by ID")
    public ResponseEntity<Medicine> getMedicine(@PathVariable Long id) {
        Medicine med = medicineService.getMedicineById(id);
        if (med != null) return ResponseEntity.ok(med);
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    @Operation(summary = "Get all medicines")
    public ResponseEntity<List<Medicine>> getAllMedicines() {
        return ResponseEntity.ok(medicineService.getAllMedicines());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a medicine by ID")
    public ResponseEntity<Medicine> updateMedicine(@PathVariable Long id, @RequestBody Medicine medicine) {
        Medicine updated = medicineService.updateMedicine(id, medicine);
        if (updated != null) return ResponseEntity.ok(updated);
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a medicine by ID")
    public ResponseEntity<Void> deleteMedicine(@PathVariable Long id) {
        medicineService.deleteMedicine(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/prescription/{prescriptionId}")
    @Operation(summary = "Get medicines by prescription ID")
    public ResponseEntity<List<Medicine>> getByPrescription(@PathVariable Long prescriptionId) {
        return ResponseEntity.ok(medicineService.findByPrescriptionId(prescriptionId));
    }
}
