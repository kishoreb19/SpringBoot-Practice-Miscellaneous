package com.example.HospitalManagementApplication.entity;

import com.example.HospitalManagementApplication.entity.type.BloodGroupType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Enumeration;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name ="patient",
        uniqueConstraints = {
                @UniqueConstraint(name ="unique_patient_email", columnNames = {"email"}),
                @UniqueConstraint(name ="unique_patient_name_birthdate", columnNames = {"patient_name","birth_date"})
        },
        indexes = {
                @Index(name = "idx_patient_birthdate", columnList = "birth_date")
        }
)
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "patient_name", length = 40, nullable = false)
    private String name;
    private LocalDate birthDate;
    private String email;
    private String gender;

    @CreationTimestamp
    @Column(updatable = false)
    //@CreationTimestamp adds date & time during insertion only
    //when you update any field of this record it won't change the time&date
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private BloodGroupType bloodGroupType;
}
