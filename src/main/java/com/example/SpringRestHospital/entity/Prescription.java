package com.example.SpringRestHospital.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Entity
@Data
@Table(name = "prescriptions")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.TIMESTAMP)
    private Date prescriptionDate = new Date();

    // Purpose / diagnosis associated with this prescription (NEW)
    @Column(length = 255)
    private String diagnosis;

    // Additional doctor's notes (NEW)
    @Column(columnDefinition = "TEXT")
    private String notes;

    // Follow-up requirement (NEW)
    private Boolean followUpRequired = false;

    // Follow-up date (NEW)
    @Temporal(TemporalType.DATE)
    private Date followUpDate;

    // Relations ------------------------------------

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @OneToMany(mappedBy = "prescription", cascade = CascadeType.ALL)
    private List<Medicine> medicines;

    // Audit fields
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt = new Date();

    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt = new Date();
}
