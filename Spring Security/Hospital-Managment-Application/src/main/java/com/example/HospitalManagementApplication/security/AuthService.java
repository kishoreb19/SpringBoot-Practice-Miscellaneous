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
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(),loginRequestDto.getPassword())
        );

        User user = (User) authentication.getPrincipal();

        String token = authUtil.generateAccessToken(user);

        return new LoginResponseDto(token,user.getId());
    }

    public User signUpInternal(SignUpRequestDto signupRequestDto, AuthProviderType authProviderType, String providerId){
        User user = userRepository.findByUsername(signupRequestDto.getUsername()).orElse(null);

        if(user != null){
            throw new IllegalArgumentException("User already exists!");
        }

        //If User doesn't exist, Create a new user and save it in DB
        user = User.builder()
                .username(signupRequestDto.getUsername())
                .providerId(providerId)
                .authProviderType(authProviderType)
                .roles(signupRequestDto.getRoles())//Role.PATIENT
                .build();

        if(authProviderType == AuthProviderType.EMAIL){
            user.setPassword(passwordEncoder.encode(signupRequestDto.getPassword()));
        }

        user = userRepository.save(user);

        Patient patient = Patient.builder()
                .name(signupRequestDto.getName())
                .email(signupRequestDto.getUsername())
                .user(user)
                .build();
        patientRepository.save(patient);
        return user;
    }

    //Login Controller
    public SignupResponseDto signup(SignUpRequestDto signupRequestDto) {
        User user = signUpInternal(signupRequestDto, AuthProviderType.EMAIL, null);
        return new SignupResponseDto(user.getId(),user.getUsername());
    }

    @Transactional
    public ResponseEntity<LoginResponseDto> handleOAuth2LoginRequest(OAuth2User oAuth2User, String registrationId) {
//        fetch providerType and providerId
//        save the providerType and provider id info with user
//        if the user has an account: directly login
//        otherwise, first signup and then Login

        AuthProviderType providerType = authUtil.getAuthProviderTypeFromRegistrationId(registrationId);
        String providerId = authUtil.determineProviderIdFromOAuth2User(oAuth2User,registrationId);

        User user = userRepository.findByProviderIdAndAuthProviderType(providerId,providerType).orElse(null);
        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");

        User emailUser = userRepository.findByUsername(email).orElse(null);

        if(user == null && emailUser == null){
            //Signup -> User not registered
            String username = authUtil.determineUsernameFromOAuth2User(oAuth2User,registrationId,providerId);

            user = signUpInternal(new SignUpRequestDto(username,null,name, Set.of(RoleType.PATIENT)), providerType, providerId);
        }else if(user != null){
            //Set or Update the email of the user if new email is available from the provider
            if(email != null && !email.isBlank() && !email.equals(user.getUsername())){
                user.setUsername(email);
                userRepository.save(user);
            }
        }else{
            throw new BadCredentialsException("This email is already registered with provider "+emailUser.getAuthProviderType());
        }

        LoginResponseDto loginResponseDto = new LoginResponseDto(authUtil.generateAccessToken(user), user.getId());
        return ResponseEntity.ok(loginResponseDto);
    }
}