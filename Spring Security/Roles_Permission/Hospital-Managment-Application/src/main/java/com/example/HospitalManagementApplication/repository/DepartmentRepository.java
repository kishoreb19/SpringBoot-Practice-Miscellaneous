package com.example.HospitalManagementApplication.repository;

import com.example.HospitalManagementApplication.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}