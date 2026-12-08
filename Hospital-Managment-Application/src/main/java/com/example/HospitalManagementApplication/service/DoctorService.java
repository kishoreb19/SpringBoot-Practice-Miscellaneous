package com.example.HospitalManagementApplication.service;


import com.example.HospitalManagementApplication.dto.DoctorResponseDto;
import com.example.HospitalManagementApplication.entity.Doctor;
import com.example.HospitalManagementApplication.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final DoctorRepository doctorRepository;

    public List<DoctorResponseDto> getAllDoctors(){
        List<Doctor> doctors = doctorRepository.findAll();
        List<DoctorResponseDto> doctorResponseDtos = doctors.stream().map(doctor -> {
            return new DoctorResponseDto(doctor.getId(),doctor.getName(),doctor.getSpecialization(),doctor.getEmail());
        }).toList();

        return doctorResponseDtos;
    }
}
