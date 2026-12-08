package com.example.HospitalManagementApplication.security;

import com.example.HospitalManagementApplication.dto.LoginRequestDto;
import com.example.HospitalManagementApplication.dto.LoginResponseDto;
import com.example.HospitalManagementApplication.dto.SignUpRequestDto;
import com.example.HospitalManagementApplication.dto.SignupResponseDto;
import com.example.HospitalManagementApplication.entity.Patient;
import com.example.HospitalManagementApplication.entity.User;
import com.example.HospitalManagementApplication.entity.type.AuthProviderType;
import com.example.HospitalManagementApplication.entity.type.RoleType;
import com.example.HospitalManagementApplication.repository.PatientRepository;
import com.example.HospitalManagementApplication.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final PatientRepository patientRepository;

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(),loginRequestDto.getPassword())
        );

        User user = (User) authentication.getPrincipal();

        String token = authUtil.generateAccessToken(user);

        return new LoginResponseDto(token,user.getId());
    }

    public SignupResponseDto signup(SignUpRequestDto signupRequestDto) {
        User user = userRepository.findByUsername(signupRequestDto.getUsername()).orElse(null);

        if(user != null){
            throw new IllegalArgumentException("User already exists!");
        }

        //If User doesn't exist, Create a new user and save it in DB
        user = userRepository.save(
                User.builder()
                .username(signupRequestDto.getUsername())
                .password(passwordEncoder.encode(signupRequestDto.getPassword()))
                .authProviderType(AuthProviderType.EMAIL)//New
                .roles(signupRequestDto.getRoles())//New Role.PATIENT
                .build()
        );

        Patient patient = Patient.builder()
                .name(signupRequestDto.getName())
                .email(signupRequestDto.getUsername())
                .user(user)
                .build();

        patientRepository.save(patient);

        return new SignupResponseDto(user.getId(),user.getUsername());
    }
}