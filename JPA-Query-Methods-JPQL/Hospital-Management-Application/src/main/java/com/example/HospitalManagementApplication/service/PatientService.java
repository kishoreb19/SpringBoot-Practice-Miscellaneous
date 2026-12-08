package com.example.HospitalManagementApplication.service;

import com.example.HospitalManagementApplication.entity.Patient;
import com.example.HospitalManagementApplication.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

    @Transactional
    public Patient getPatientById(Long id){
        Patient p1 = patientRepository.findById(id).orElseThrow();
        Patient p2 = patientRepository.findById(id).orElseThrow();

        System.out.println(p1==p2);
        //Dirty Checking
        p1.setName("Aarav Shukla");
        return p1;
    }
}
