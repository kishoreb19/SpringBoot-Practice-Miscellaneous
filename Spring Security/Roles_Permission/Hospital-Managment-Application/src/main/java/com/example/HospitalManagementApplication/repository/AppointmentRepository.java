package com.example.HospitalManagementApplication.repository;

import com.example.HospitalManagementApplication.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}