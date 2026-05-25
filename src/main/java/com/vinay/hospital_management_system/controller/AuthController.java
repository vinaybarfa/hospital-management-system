package com.vinay.hospital_management_system.controller;


import com.vinay.hospital_management_system.dto.LoginRequestDto;
import com.vinay.hospital_management_system.dto.LoginResponseDto;
import com.vinay.hospital_management_system.dto.SignUpRequestDto;
import com.vinay.hospital_management_system.dto.SignUpResponseDto;
import com.vinay.hospital_management_system.security.AuthService;
import lombok.RequiredArgsConstructor;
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

    @PostMapping("/login")          // @RequestBody => It is use to convert 'JSON object' into 'java object'
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto){
        return ResponseEntity.ok(authService.login(loginRequestDto));
    }

    @PostMapping("/signup")
    public ResponseEntity<SignUpResponseDto> signup(@RequestBody SignUpRequestDto signupRequestDto){
        return ResponseEntity.ok(authService.signup(signupRequestDto));
    }
}
