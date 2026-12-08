package com.example.HospitalManagementApplication.service;

import com.example.HospitalManagementApplication.dto.AppointmentResponseDto;
import com.example.HospitalManagementApplication.entity.Appointment;
import com.example.HospitalManagementApplication.entity.Doctor;
import com.example.HospitalManagementApplication.entity.Patient;
import com.example.HospitalManagementApplication.repository.AppointmentRepository;
import com.example.HospitalManagementApplication.repository.DoctorRepository;
import com.example.HospitalManagementApplication.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;
    private final ModelMapper modelMapper;

    @Transactional
    @Secured("ROLE_PATIENT")
    public Appointment createNewAppointment(Appointment appointment, Long patient_id, Long doctor_id){

        Patient patient = patientRepository.findById(patient_id).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctor_id).orElseThrow();

        if(appointment.getId() != null ){
            throw new IllegalArgumentException("Appointment should not have an Id");
        }

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        //To maintain Bi-Directional consistency
        patient.getAppointments().add(appointment);

        // Dirty checking for appointment does not apply here because the appointment is not yet a managed entity.
        // It must be saved first so Hibernate can track and persist its state changes.
        return appointmentRepository.save(appointment);
    }

    @Transactional
    @PreAuthorize("hasAuthority('appointment:write') or #doctorId == authentication.principal.id")
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointment_id, Long doctor_id){
        Appointment appointment = appointmentRepository.findById(appointment_id).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctor_id).orElseThrow();

        appointment.setDoctor(doctor);

        //For maintaining Bi_Directional consistency
        doctor.getAppointments().add(appointment);
        //Dirty Checking saves the appointment
        return appointment;
    }

    @PreAuthorize("hasRole('ADMIN') OR (hasRole('DOCTOR') AND #doctorId == authentication.principal.id)")
    public List<AppointmentResponseDto> getAllAppointmentsOfDoctor(Long doctor_id) {
        Doctor doctor = doctorRepository.findById(doctor_id).orElseThrow();

        return doctor.getAppointments()
                .stream()
                .map(appointment -> modelMapper.map(appointment, AppointmentResponseDto.class))
                .collect(Collectors.toList());
    }
}
