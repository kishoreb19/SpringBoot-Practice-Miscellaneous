package com.example.HospitalManagementApplication.entity;

import com.example.HospitalManagementApplication.entity.type.BloodGroupType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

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
@Builder
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "patient_name", length = 40, nullable = false)
    private String name;
    private LocalDate birthDate;
    @Column(nullable = false, unique = true)
    private String email;
    private String gender;

    @OneToOne
    @MapsId //used when two entities share the same primary key.
    private User user;

    @CreationTimestamp
    @Column(updatable = false)
    //@CreationTimestamp adds date & time during insertion only
    //when you update any field of this record it won't change the time&date
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private BloodGroupType bloodGroupType;

    //Owning Side (Table which has FK)
    @OneToOne(cascade = {CascadeType.ALL}, orphanRemoval = true) //Hibernate auto creates "insurance_id" field
    @JoinColumn(name = "patient_insurance_id") //To give a specific name to join column
    private Insurance insurance;

    //Inverse Side
    @OneToMany(
            mappedBy = "patient",
            cascade = {CascadeType.REMOVE},
            orphanRemoval = true
            , fetch = FetchType.EAGER
    )
    private List<Appointment> appointments;

}
