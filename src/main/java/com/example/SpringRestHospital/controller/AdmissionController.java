package com.example.SpringRestHospital.controller;



import com.example.SpringRestHospital.entity.Admission;


import com.example.SpringRestHospital.services.AdmissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;




import java.util.List;

@RestController
@RequestMapping("/api/admissions")
@Tag(name = "Admission", description = "CRUD operations for Admissions")
public class AdmissionController {

    private final AdmissionService admissionService;

    public AdmissionController(AdmissionService admissionService) {
        this.admissionService = admissionService;
    }

    @PostMapping
    @Operation(summary = "Create a new admission")
    public ResponseEntity<Admission> createAdmission(@RequestBody Admission admission) {
        return ResponseEntity.ok(admissionService.createAdmission(admission));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get admission by ID")
    public ResponseEntity<Admission> getAdmission(@PathVariable Long id) {
        Admission admission = admissionService.getAdmissionById(id);
        if (admission != null) return ResponseEntity.ok(admission);
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    @Operation(summary = "Get all admissions")
    public ResponseEntity<List<Admission>> getAllAdmissions() {
        return ResponseEntity.ok(admissionService.getAllAdmissions());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Admission> updateAdmission(@PathVariable Long id, @RequestBody Admission admission) {
        Admission updated = admissionService.updateAdmission(id, admission);
        if (updated != null) return ResponseEntity.ok(updated);
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete admission by ID")
    public ResponseEntity<Void> deleteAdmission(@PathVariable Long id) {
        admissionService.deleteAdmission(id);
        return ResponseEntity.noContent().build();
    }
}

