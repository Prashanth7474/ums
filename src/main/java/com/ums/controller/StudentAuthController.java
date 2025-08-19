package com.ums.controller;

import com.ums.dto.*;
import com.ums.service.StudentAuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.ums.repository.StudentRepository;
import com.ums.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/student/auth")
public class StudentAuthController {

    @Autowired
    private StudentAuthService studentAuthService;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private JwtUtil jwtUtil;

    // ✅ Student Login
    @PostMapping("/login")
    public StudentLoginResponseDTO login(@RequestBody @Valid StudentLoginRequestDTO dto) {
        return studentAuthService.login(dto);
    }

    // ✅ Forgot Password
    @PostMapping("/forgot-password")
    public StudentLoginResponseDTO forgotPassword(@RequestBody @Valid ForgotPasswordRequestDTO dto) {
        return studentAuthService.forgotPassword(dto);
    }

    // ✅ Verify OTP
    @PostMapping("/verify-otp")
    public StudentLoginResponseDTO verifyOtp(@RequestBody @Valid OTPVerificationRequestDTO dto) {
        return studentAuthService.verifyOtp(dto);
    }

    // ✅ Reset Password
    @PostMapping("/reset-password")
    public StudentLoginResponseDTO resetPassword(@RequestHeader("Authorization") String token,
                                                 @RequestBody @Valid ResetPasswordRequestDTO dto) {
        return studentAuthService.resetPassword(token.substring(7), dto);
    }

    // ✅ Student Registration (only SUPERADMIN)
    @PostMapping("/register")
    public ResponseEntity<?> registerStudent(@RequestBody @Valid StudentRegistrationRequestDTO dto, HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Missing or invalid Authorization header");
        }
        String token = authHeader.substring(7);
        String role = jwtUtil.extractRole(token);
        if (role == null || !role.equalsIgnoreCase("SUPERADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied: Only SUPERADMIN can register students");
        }
        studentRepository.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Student registered successfully");
    }
}