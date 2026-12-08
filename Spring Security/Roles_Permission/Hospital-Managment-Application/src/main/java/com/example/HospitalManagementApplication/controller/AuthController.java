package com.example.HospitalManagementApplication.controller;

import com.example.HospitalManagementApplication.dto.LoginRequestDto;
import com.example.HospitalManagementApplication.dto.LoginResponseDto;
import com.example.HospitalManagementApplication.dto.SignUpRequestDto;
import com.example.HospitalManagementApplication.dto.SignupResponseDto;
import com.example.HospitalManagementApplication.security.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto){
        return ResponseEntity.status(HttpStatus.OK).body(authService.login(loginRequestDto));
    }

    @PostMapping("/signup")
    ResponseEntity<SignupResponseDto> signup(@RequestBody SignUpRequestDto signupRequestDto){
        return ResponseEntity.status(HttpStatus.OK).body(authService.signup(signupRequestDto));
    }
}
