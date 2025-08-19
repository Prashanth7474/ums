package com.ums.service;

import com.ums.dto.*;
import com.ums.expection.InvalidOTPException;
import com.ums.repository.HODRepository;
import com.ums.util.EmailUtil;
import com.ums.util.JwtUtil;
import com.ums.util.OtpUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class HODAuthService {

    @Autowired
    private HODRepository hodRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private EmailUtil emailUtil;

    private final Map<String, String> otpStore = new HashMap<>();

    // ✅ Login
    public HODLoginResponseDTO login(HODLoginRequestDTO dto) {
        HODRegistrationRequestDTO hod = hodRepository.findByEmail(dto.getEmail());
        if (hod == null || !passwordEncoder.matches(dto.getPassword(), hod.getPassword())) {
            return new HODLoginResponseDTO("Invalid Credentials", false);
        }

        String token = jwtUtil.generateTokenForHOD(hod.getEmail(), hod.getPosition(), hod.getDepartmentId());
        return new HODLoginResponseDTO("Login Successful", true, token);
    }

    // ✅ Forgot Password
    public HODLoginResponseDTO forgotPassword(ForgotPasswordRequestDTO dto) {
        HODRegistrationRequestDTO hod = hodRepository.findByEmail(dto.getEmail());
        if (hod == null) {
            return new HODLoginResponseDTO("Email not registered", false);
        }

        String otp = OtpUtil.generateOtp();
        otpStore.put(dto.getEmail(), otp);
        emailUtil.sendEmail(dto.getEmail(), "Reset OTP", "Your OTP is: " + otp);
        return new HODLoginResponseDTO("OTP sent to email", true);
    }

    // ✅ Verify OTP
    public HODLoginResponseDTO verifyOtp(OTPVerificationRequestDTO dto) {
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
        HODRegistrationRequestDTO hod = hodRepository.findByEmail(email);
        String resetToken = jwtUtil.generateTokenForHOD(email, hod.getPosition(), hod.getDepartmentId());
        return new HODLoginResponseDTO("OTP Verified", true, resetToken);
    }

    // ✅ Reset Password
    public HODLoginResponseDTO resetPassword(String token, ResetPasswordRequestDTO dto) {
        String email;
        try {
            email = jwtUtil.extractEmail(token);
        } catch (Exception e) {
            return new HODLoginResponseDTO("Invalid or expired token", false);
        }

        if (!dto.getNewPassword().equals(dto.getConfirmPassword())) {
            return new HODLoginResponseDTO("Passwords do not match", false);
        }

        HODRegistrationRequestDTO hod = hodRepository.findByEmail(email);
        hod.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        hodRepository.save(hod);

        String newLoginToken = jwtUtil.generateTokenForHOD(email, hod.getPosition(), hod.getDepartmentId());
        return new HODLoginResponseDTO("Password Reset Successfully", true, newLoginToken);
    }
}