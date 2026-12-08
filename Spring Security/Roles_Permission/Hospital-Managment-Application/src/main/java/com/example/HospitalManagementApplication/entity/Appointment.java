package com.example.HospitalManagementApplication.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime appointmentTime;

    @Column(length = 500)
    private String reason;

    @ToString.Exclude
    @ManyToOne// Owning side
    @JoinColumn(nullable = false)
    private Patient patient;

    @ToString.Exclude
    @ManyToOne //Owning Side
    @JoinColumn(nullable = false)
    private Doctor doctor;
}
