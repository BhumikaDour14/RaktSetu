package com.blooddonation.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "blood_camps")
public class BloodCamp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Which hospital organized this camp
    @Column(name = "hospital_name")
    private String hospitalName;

    private String title;
    private String description;
    private String address;
    private String city;
    private String state;

    // Location for nearby search
    private Double latitude;
    private Double longitude;

    @Column(name = "camp_date")
    private LocalDate campDate;

    @Column(name = "camp_time")
    private LocalTime campTime;

    @Column(name = "max_capacity")
    private Integer maxCapacity;

    @Column(name = "registered_donors")
    private Integer registeredDonors = 0;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
