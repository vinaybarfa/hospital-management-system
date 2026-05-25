package com.vinay.hospital_management_system.security;

import com.vinay.hospital_management_system.dto.LoginRequestDto;
import com.vinay.hospital_management_system.dto.LoginResponseDto;
import com.vinay.hospital_management_system.dto.SignUpRequestDto;
import com.vinay.hospital_management_system.dto.SignUpResponseDto;
import com.vinay.hospital_management_system.entity.User;
import com.vinay.hospital_management_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    //    UsernamePasswordAuthenticationToken => It use because here we are doing login with username and password
    public LoginResponseDto login(LoginRequestDto loginRequestDto) {

        Authentication authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        );

        User user = (User) authenticate.getPrincipal();

        String token = authUtil.generateAccessToken(user);

        return new LoginResponseDto(token,user.getId());
    }


    public SignUpResponseDto signup(SignUpRequestDto signupRequestDto) {

        User user = userRepository.findByUsername(signupRequestDto.getUsername()).orElse(null);

        if (user != null) {
            throw new IllegalArgumentException("User is already exists");
        }

        user = userRepository.save(User.builder()
                    .username(signupRequestDto.getUsername())
                    .password(passwordEncoder.encode(signupRequestDto.getPassword()))
                    .build()
        );

        return new SignUpResponseDto(user.getId(), user.getUsername());
    }
}
