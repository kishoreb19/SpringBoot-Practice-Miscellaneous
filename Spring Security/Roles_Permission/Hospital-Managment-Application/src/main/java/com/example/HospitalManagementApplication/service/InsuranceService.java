package com.example.HospitalManagementApplication.service;

import com.example.HospitalManagementApplication.entity.Insurance;
import com.example.HospitalManagementApplication.entity.Patient;
import com.example.HospitalManagementApplication.repository.InsuranceRepository;
import com.example.HospitalManagementApplication.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patient_id){
        Patient patient = patientRepository.findById(patient_id).orElseThrow(
                () -> new EntityNotFoundException("Patient not found with id: "+patient_id)
        );

        //Dirty Checking
        patient.setInsurance(insurance);
        //For maintaining Bi-directional consistency
        insurance.setPatient(patient);

        //As we are creating insurance using new keyword, so it doesn't exist in DB
        //Hibernate first checks if its present in DB, if not saves it in DB
        //then updates the patient object (insurance_id) and its record in DB

        return patient;
    }

    @Transactional
    public Patient disassociateInsuranceFromPatient(Long patient_id){
        Patient patient = patientRepository.findById(patient_id).orElseThrow(
                () -> new EntityNotFoundException("Patient not found with id: "+patient_id)
        );

        patient.setInsurance(null);

        return patient;
    }
}
