package com.ums.service;

import com.ums.dto.*;
import com.ums.expection.InvalidOTPException;
import com.ums.repository.StudentRepository;
import com.ums.util.EmailUtil;
import com.ums.util.JwtUtil;
import com.ums.util.OtpUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class StudentAuthService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private EmailUtil emailUtil;

    private final Map<String, String> otpStore = new HashMap<>();

    public StudentLoginResponseDTO login(StudentLoginRequestDTO dto) {
        StudentRegistrationRequestDTO student = studentRepository.findByEmail(dto.getEmail());

        if (student == null /*|| !passwordEncoder.matches(dto.getPassword(), student.getPassword())*/) {
            return new StudentLoginResponseDTO("Invalid Credentials", false);
        }

        String token = jwtUtil.generateTokenForStudent(
            student.getRollNo(),
            student.getName(),
            student.getProgram(),
            student.getBranch(),
            student.getSem()
        );
        return new StudentLoginResponseDTO("Login Successful", true, token);
    }

    public StudentLoginResponseDTO forgotPassword(ForgotPasswordRequestDTO dto) {
        StudentRegistrationRequestDTO student = studentRepository.findByEmail(dto.getEmail());
        if (student == null) {
            return new StudentLoginResponseDTO("Email not registered", false);
        }

        String otp = OtpUtil.generateOtp();
        otpStore.put(dto.getEmail(), otp);
        emailUtil.sendEmail(dto.getEmail(), "Student Reset OTP", "Your OTP is: " + otp);
        return new StudentLoginResponseDTO("OTP sent to email", true);
    }

    public StudentLoginResponseDTO verifyOtp(OTPVerificationRequestDTO dto) {
        String matchedEmail = null;

        for (Map.Entry<String, String> entry : otpStore.entrySet()) {
            if (entry.getValue().equals(dto.getOtp())) {
                matchedEmail = entry.getKey();
                break;
            }
        }

        if (matchedEmail == null) {
            throw new InvalidOTPException("Invalid OTP");
        }

        otpStore.remove(matchedEmail);
        StudentRegistrationRequestDTO student = studentRepository.findByEmail(matchedEmail);
        String resetToken = jwtUtil.generateTokenForStudent(
            student.getRollNo(),
            student.getName(),
            student.getProgram(),
            student.getBranch(),
            student.getSem()
        );
        return new StudentLoginResponseDTO("OTP Verified", true, resetToken);
    }

    public StudentLoginResponseDTO resetPassword(String token, ResetPasswordRequestDTO dto) {
        String email = jwtUtil.extractEmail(token);

        return new StudentLoginResponseDTO("Password reset not supported in this version", false);
    }
}