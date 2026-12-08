package com.example.HospitalManagementApplication.repository;

import com.example.HospitalManagementApplication.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}