package com.ums.controller;

import com.ums.dao.FacultyDao;
import com.ums.dto.FacultyLoginRequestDTO;
import com.ums.dto.FacultyLoginResponseDTO;
import com.ums.dto.FacultyRegistrationRequestDTO;
import com.ums.dto.FacultyRegistrationResponseDTO;
import com.ums.dto.ForgotPasswordRequestDTO;
import com.ums.dto.OTPVerificationRequestDTO;
import com.ums.dto.ResetPasswordRequestDTO;
import com.ums.service.FacultyAuthService;
import com.ums.util.JwtUtil;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/faculty/auth")
public class FacultyAuthController {

    @Autowired
    private FacultyAuthService facultyAuthService;
    @Autowired
    private FacultyDao facultyDao;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

   

    @PostMapping("/login")
    public FacultyLoginResponseDTO login(@RequestBody @Valid FacultyLoginRequestDTO dto) {
        return facultyAuthService.login(dto);
    }

    @PostMapping("/forgot-password")
    public FacultyLoginResponseDTO forgotPassword(@RequestBody @Valid ForgotPasswordRequestDTO dto) {
        return facultyAuthService.forgotPassword(dto);
    }

    @PostMapping("/verify-otp")
    public FacultyLoginResponseDTO verifyOtp(@RequestBody @Valid OTPVerificationRequestDTO dto) {
        return facultyAuthService.verifyOtp(dto);
    }

    @PostMapping("/reset-password")
    public FacultyLoginResponseDTO resetPassword(@RequestHeader("Authorization") String token,
                                                 @RequestBody @Valid ResetPasswordRequestDTO dto) {
        return facultyAuthService.resetPassword(token.substring(7), dto);
    }
}