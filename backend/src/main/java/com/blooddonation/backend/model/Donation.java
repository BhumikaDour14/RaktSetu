package com.blooddonation.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "donations")
public class Donation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Which user is donating
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Which hospital they will donate at
    @Column(name = "hospital_name")
    private String hospitalName;

    @Column(name = "blood_group")
    private String bloodGroup;

    @Column(name = "scheduled_date")
    private LocalDate scheduledDate;

    // If donating at a camp
    @Column(name = "camp_id")
    private Long campId;

    @Enumerated(EnumType.STRING)
    private Status status = Status.SCHEDULED;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    public enum Status {
        SCHEDULED, COMPLETED, CANCELLED
    }
}