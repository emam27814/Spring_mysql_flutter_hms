package com.example.SpringRestHospital.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Entity
@Data
@Table(name = "rooms")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Room number or identifier
    @Column(nullable = false, length = 20, unique = true)
    private String roomNumber;

    // Type of room: ICU, Cabin, Ward
    @Column(length = 50)
    private String type;

    // Whether the room is currently occupied
    private boolean occupied = false;

    // Maximum capacity of the room (NEW)
    private Integer capacity = 1;

    // Room charges per day (NEW)
    private Double dailyRate;

    // Floor / block info (NEW)
    @Column(length = 50)
    private String location;

    // Relationship to admissions
    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL)
    private List<Admission> admissions;

    // Audit fields
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt = new Date();

    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt = new Date();
}
