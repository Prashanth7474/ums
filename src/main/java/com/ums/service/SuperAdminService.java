package com.ums.service;

import com.ums.dao.AdminDao;
import com.ums.dao.SuperAdminDao;
import com.ums.dto.*;
import com.ums.expection.InvalidOTPException;
import com.ums.util.*;

import jakarta.annotation.PostConstruct;
import jakarta.validation.ValidationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SuperAdminService {

    @Autowired
    private SuperAdminDao superAdminDao;
    
    @Autowired
    private PasswordEncoder passwordEncoder;  // Spring's BCrypt encoder


    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private EmailUtil emailUtil;

    private String generatedOtp;
    
    @Autowired
    private AdminDao adminDao;
    
   
    
    // private static final List<String> ALLOWED_POSITIONS = List.of("Finance", "HR", "Manager");


    private String forgotOtp;  // OTP only for forgot password now
    private final ConcurrentHashMap<String, Long> otpTimestamps = new ConcurrentHashMap<>();

    public SuperAdminResponseDTO login(SuperAdminLoginRequestDTO dto) {
        if (dto.getEmail().equals(superAdminDao.getEmail()) &&
            passwordEncoder.matches(dto.getPassword(), superAdminDao.getPassword())) {
            // Direct JWT Generation — OTP removed for login
            String token = jwtUtil.generateTokenForSuperAdmin(dto.getEmail(),"SuperAdmin");
            return new SuperAdminResponseDTO("Login successful.", true, token);  // ✅ Return token directly
        }
        return new SuperAdminResponseDTO("Invalid credentials.", false);
    }

    // Removed: public SuperAdminResponseDTO verifyOtp(OTPVerificationRequestDTO dto) { ... } ✅ DELETE THIS METHOD


    public SuperAdminResponseDTO forgotPassword(ForgotPasswordRequestDTO dto) {
        if (!dto.getEmail().equals(superAdminDao.getEmail())) {
            return new SuperAdminResponseDTO("Email not found.", false);
        }
        forgotOtp = String.format("%06d", new Random().nextInt(999999));
        otpTimestamps.put(dto.getEmail(), System.currentTimeMillis());
        emailUtil.sendEmail(dto.getEmail(), "Forgot Password OTP", "OTP: " + forgotOtp);
        return new SuperAdminResponseDTO("OTP sent to email for password reset.", true);
    }

    public SuperAdminResponseDTO verifyForgotOtp(OTPVerificationRequestDTO dto) {
        String email = superAdminDao.getEmail();
        if (!dto.getOtp().equals(forgotOtp)) {
            throw new InvalidOTPException("Invalid OTP for forgot password");
        }
        if (System.currentTimeMillis() - otpTimestamps.getOrDefault(email, 0L) > 60000) {
            throw new InvalidOTPException("OTP expired");
        }
        String resetToken = jwtUtil.generateTokenForSuperAdmin(email,"SuperAdmin");
        return new SuperAdminResponseDTO("Forgot OTP Verified.", true, resetToken);
    }

    public SuperAdminResponseDTO resetPassword(ResetPasswordRequestDTO dto, String token) {
        String extractedToken = token.replace("Bearer ", "");
        if (!jwtUtil.validateToken(extractedToken)) {
            throw new IllegalArgumentException("Invalid or expired token");
        }
        String email = jwtUtil.extractEmail(extractedToken);
        if (!dto.getNewPassword().equals(dto.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords do not match");
        }

        // ✅ HASHING the new password before storing
        String encodedPassword = passwordEncoder.encode(dto.getNewPassword());
        superAdminDao.updatePassword(passwordEncoder.encode(dto.getNewPassword())); // ✅ OK

        String newToken = jwtUtil.generateTokenForSuperAdmin(email,"SuperAdmin");
        return new SuperAdminResponseDTO("Password updated successfully.", true, newToken);
    }
    
    
    
 
    public AdminRegistrationResponseDTO registerAdmin(AdminRegistrationRequestDTO dto) {
        List<AdminRegistrationRequestDTO> existingAdmins = adminDao.getAllAdmins();
        if (existingAdmins.size() >= 5) {
            throw new ValidationException("Maximum number of positions (5) reached.");
        }
        if(dto.getPosition() == null || dto.getPosition().isBlank()) {
            throw new ValidationException("Position is mandatory.");
        }
        if(dto.getRole() == null || dto.getRole().isBlank()) {
            throw new ValidationException("Role is mandatory.");
        }
        dto.setPassword(passwordEncoder.encode(dto.getPassword()));
        adminDao.registerAdmin(dto);
        return new AdminRegistrationResponseDTO("Admin registered successfully", true);
    }


    public List<AdminRegistrationRequestDTO> getAllAdmins() {
        return adminDao.getAllAdmins();
    }

    public AdminRegistrationRequestDTO getAdminById(Long id) {
        return adminDao.getAdminById(id);
    }

    public AdminRegistrationResponseDTO updateAdmin(AdminRegistrationRequestDTO dto) {
        // Always hash password before saving
        String encodedPassword = passwordEncoder.encode(dto.getPassword());
        dto.setPassword(encodedPassword);

        int rows = adminDao.updateAdmin(dto);
        if (rows > 0) {
            return new AdminRegistrationResponseDTO("Admin updated successfully", true);
        }
        return new AdminRegistrationResponseDTO("Update failed", false);
    }


    public AdminRegistrationResponseDTO deleteAdmin(Long id) {
        int rows = adminDao.deleteAdmin(id);
        if (rows > 0) return new AdminRegistrationResponseDTO("Admin deleted successfully", true);
        return new AdminRegistrationResponseDTO("Delete failed", false);
    }
}