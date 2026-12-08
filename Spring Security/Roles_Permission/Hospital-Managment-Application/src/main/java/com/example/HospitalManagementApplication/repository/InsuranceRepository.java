package com.example.HospitalManagementApplication.repository;

import com.example.HospitalManagementApplication.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}