package com.example.HospitalManagementApplication.service;


import com.example.HospitalManagementApplication.dto.DoctorResponseDto;
import com.example.HospitalManagementApplication.dto.OnboardDoctorRequestDto;
import com.example.HospitalManagementApplication.entity.Doctor;
import com.example.HospitalManagementApplication.entity.User;
import com.example.HospitalManagementApplication.entity.type.RoleType;
import com.example.HospitalManagementApplication.repository.DoctorRepository;
import com.example.HospitalManagementApplication.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import javax.print.Doc;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public List<DoctorResponseDto> getAllDoctors(){
        List<Doctor> doctors = doctorRepository.findAll();
        List<DoctorResponseDto> doctorResponseDtos = doctors.stream().map(doctor -> {
            return new DoctorResponseDto(doctor.getId(),doctor.getName(),doctor.getSpecialization(),doctor.getEmail());
        }).toList();

        return doctorResponseDtos;
    }

    @Transactional
    public DoctorResponseDto onBoardDoctor(OnboardDoctorRequestDto onboardDoctorRequestDto){
        User user = userRepository.findById(onboardDoctorRequestDto.getUserId()).orElse(null);

        if(doctorRepository.existsById(onboardDoctorRequestDto.getUserId())){
            throw new IllegalArgumentException("Already a doctor!");
        }

        Doctor doctor = Doctor.builder()
                .name(onboardDoctorRequestDto.getName())
                .specialization(onboardDoctorRequestDto.getSpecialization())
                .user(user)
                .build();
        user.getRoles().add(RoleType.DOCTOR);

        return modelMapper.map(doctorRepository.save(doctor), DoctorResponseDto.class);
    }
}
