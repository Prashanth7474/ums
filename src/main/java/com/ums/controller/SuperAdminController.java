package com.ums.controller;

import com.ums.dto.*;
import com.ums.service.SuperAdminService;
import com.ums.util.JwtUtil;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/superadmin")
public class SuperAdminController {

    @Autowired
    private SuperAdminService superAdminService;
    
    @Autowired
    private JwtUtil jwtUtil;   // ✅ Add this line

    @PostMapping("/login")
    public SuperAdminResponseDTO login(@RequestBody SuperAdminLoginRequestDTO dto) {
        return superAdminService.login(dto);  // Login now directly returns JWT
    }

    // Removed: @PostMapping("/verify-otp")  ✅ DELETE this endpoint

    @PostMapping("/forgot-password")
    public SuperAdminResponseDTO forgotPassword(@RequestBody ForgotPasswordRequestDTO dto) {
        return superAdminService.forgotPassword(dto);
    }

    @PostMapping("/verify-forgot-otp")
    public SuperAdminResponseDTO verifyForgotOtp(@RequestBody OTPVerificationRequestDTO dto) {
        return superAdminService.verifyForgotOtp(dto);
    }

    @PostMapping("/reset-password")
    public SuperAdminResponseDTO resetPassword(@RequestBody ResetPasswordRequestDTO dto, @RequestHeader("Authorization") String token) {
        return superAdminService.resetPassword(dto, token);
    }

    @PostMapping("/register-admin")
    public ResponseEntity<?> registerAdmin(@Valid @RequestBody AdminRegistrationRequestDTO dto, HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Missing or invalid Authorization header");
        }
        String token = authHeader.substring(7);
        String role = jwtUtil.extractRole(token);
        if (role == null || !role.equalsIgnoreCase("SUPERADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied: Only SUPERADMIN can register admins");
        }
        AdminRegistrationResponseDTO response = superAdminService.registerAdmin(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/admins")
    public List<AdminRegistrationRequestDTO> getAllAdmins() {
        return superAdminService.getAllAdmins();
    }

    @GetMapping("/admin/{id}")
    public AdminRegistrationRequestDTO getAdminById(@PathVariable Long id) {
        return superAdminService.getAdminById(id);
    }

    @PutMapping("/update-admin")
    public AdminRegistrationResponseDTO updateAdmin(@Valid @RequestBody AdminRegistrationRequestDTO dto) {
        return superAdminService.updateAdmin(dto);
    }

    @DeleteMapping("/delete-admin/{id}")
    public AdminRegistrationResponseDTO deleteAdmin(@PathVariable Long id) {
        return superAdminService.deleteAdmin(id);
    }





}