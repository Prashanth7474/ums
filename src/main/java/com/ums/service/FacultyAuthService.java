package com.ums.service;

import com.ums.dto.*;
import com.ums.expection.InvalidOTPException;
import com.ums.repository.FacultyRepository;
import com.ums.util.EmailUtil;
import com.ums.util.JwtUtil;
import com.ums.util.OtpUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class FacultyAuthService {

    @Autowired
    private FacultyRepository facultyRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private EmailUtil emailUtil;

    private final Map<String, String> otpStore = new HashMap<>();
    

    public FacultyLoginResponseDTO login(FacultyLoginRequestDTO dto) {
        FacultyRegistrationRequestDTO faculty = facultyRepository.findByEmail(dto.getEmail());

        if (faculty == null || !passwordEncoder.matches(dto.getPassword(), faculty.getPassword())) {
            return new FacultyLoginResponseDTO("Invalid Credentials", false);
        }

        String token = jwtUtil.generateTokenForFaculty(faculty.getEmail(), faculty.getRole(), faculty.getFacultyId(), faculty.getDepartment());
        return new FacultyLoginResponseDTO("Login Successful", true, token);
    }

    public FacultyLoginResponseDTO forgotPassword(ForgotPasswordRequestDTO dto) {
        FacultyRegistrationRequestDTO faculty = facultyRepository.findByEmail(dto.getEmail());
        if (faculty == null) {
            return new FacultyLoginResponseDTO("Email not registered", false);
        }

        String otp = OtpUtil.generateOtp();
        otpStore.put(dto.getEmail(), otp);
        emailUtil.sendEmail(dto.getEmail(), "Reset OTP", "Your OTP is: " + otp);

        return new FacultyLoginResponseDTO("OTP sent to email", true);
    }

    public FacultyLoginResponseDTO verifyOtp(OTPVerificationRequestDTO dto) {
        String otpInput = dto.getOtp();
        String email = null;

        for (Map.Entry<String, String> entry : otpStore.entrySet()) {
            if (entry.getValue().equals(otpInput)) {
                email = entry.getKey();
                break;
            }
        }

        if (email == null) {
            throw new InvalidOTPException("Invalid OTP");
        }

        otpStore.remove(email);
        FacultyRegistrationRequestDTO faculty = facultyRepository.findByEmail(email);
        String resetToken = jwtUtil.generateTokenForFaculty(email, faculty.getRole(), faculty.getFacultyId(), faculty.getDepartment());
        return new FacultyLoginResponseDTO("OTP Verified", true, resetToken);
    }

    public FacultyLoginResponseDTO resetPassword(String token, ResetPasswordRequestDTO dto) {
        String email = jwtUtil.extractEmail(token);

        if (!dto.getNewPassword().equals(dto.getConfirmPassword())) {
            return new FacultyLoginResponseDTO("Passwords do not match", false);
        }

        FacultyRegistrationRequestDTO faculty = facultyRepository.findByEmail(email);
        faculty.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        facultyRepository.save(faculty);

        String newToken = jwtUtil.generateTokenForFaculty(email, faculty.getRole(), faculty.getFacultyId(), faculty.getDepartment());
        return new FacultyLoginResponseDTO("Password Reset Successfully", true, newToken);
    }
}
