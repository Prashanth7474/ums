package com.ums.service;

import com.ums.dto.*;
import com.ums.expection.InvalidOTPException;
import com.ums.repository.NonFacultyRepository;
import com.ums.util.EmailUtil;
import com.ums.util.JwtUtil;
import com.ums.util.OtpUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class NonFacultyAuthService {

    @Autowired
    private NonFacultyRepository nonFacultyRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private EmailUtil emailUtil;

    private final Map<String, String> otpStore = new HashMap<>();

    public NonFacultyLoginResponseDTO login(NonFacultyLoginRequestDTO dto) {
        NonFacultyRegistrationRequestDTO nonFaculty = nonFacultyRepository.findByEmail(dto.getEmail());

        if (nonFaculty == null || !passwordEncoder.matches(dto.getPassword(), nonFaculty.getPassword())) {
            return new NonFacultyLoginResponseDTO("Invalid Credentials", false);
        }

        String token = jwtUtil.generateToken(nonFaculty.getEmail(), nonFaculty.getRole(), nonFaculty.getDesignation());
        return new NonFacultyLoginResponseDTO("Login Successful", true, token);
    }

    public NonFacultyLoginResponseDTO forgotPassword(ForgotPasswordRequestDTO dto) {
        NonFacultyRegistrationRequestDTO user = nonFacultyRepository.findByEmail(dto.getEmail());
        if (user == null) {
            return new NonFacultyLoginResponseDTO("Email not registered", false);
        }

        String otp = OtpUtil.generateOtp();
        otpStore.put(dto.getEmail(), otp);
        emailUtil.sendEmail(dto.getEmail(), "Reset OTP", "Your OTP is: " + otp);
        return new NonFacultyLoginResponseDTO("OTP sent to email", true);
    }

    public NonFacultyLoginResponseDTO verifyOtp(OTPVerificationRequestDTO dto) {
        String email = null;

        for (Map.Entry<String, String> entry : otpStore.entrySet()) {
            if (entry.getValue().equals(dto.getOtp())) {
                email = entry.getKey();
                break;
            }
        }

        if (email == null) {
            throw new InvalidOTPException("Invalid OTP");
        }

        otpStore.remove(email);
        NonFacultyRegistrationRequestDTO nonFaculty = nonFacultyRepository.findByEmail(email);

        String resetToken = jwtUtil.generateToken(email, nonFaculty.getRole(), nonFaculty.getDesignation());
        return new NonFacultyLoginResponseDTO("OTP Verified", true, resetToken);
    }

    public NonFacultyLoginResponseDTO resetPassword(String token, ResetPasswordRequestDTO dto) {
        String email = jwtUtil.extractEmail(token);

        if (!dto.getNewPassword().equals(dto.getConfirmPassword())) {
            return new NonFacultyLoginResponseDTO("Passwords do not match", false);
        }

        NonFacultyRegistrationRequestDTO nonFaculty = nonFacultyRepository.findByEmail(email);
        nonFaculty.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        nonFacultyRepository.save(nonFaculty);

        String newToken = jwtUtil.generateToken(email, nonFaculty.getRole(), nonFaculty.getDesignation());
        return new NonFacultyLoginResponseDTO("Password Reset Successfully", true, newToken);
    }
}