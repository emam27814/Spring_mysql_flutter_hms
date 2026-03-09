package com.example.SpringRestHospital.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name = "admissions")
public class Admission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.TIMESTAMP)
    private Date admitDate;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dischargeDate;

    // e.g., ADMITTED, DISCHARGED, TRANSFERRED, CANCELLED
    @Column(length = 20)
    private String status;

    // Reason for admission (new field)
    @Column(length = 255)
    private String reason;

    // Additional notes (new field)
    @Column(columnDefinition = "TEXT")
    private String notes;

    // Billing status (new field)
    @Setter
    @Getter
    private Boolean billGenerated = false;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    // Audit fields
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt = new Date();

    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt = new Date();

    public void setId(Long id) {
    }

    // Getters and Setters (or tell me if you prefer Lombok)
}
