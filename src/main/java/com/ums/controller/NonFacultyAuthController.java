package com.ums.controller;

import com.ums.dto.*;
import com.ums.service.NonFacultyAuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/non-faculty/auth")
public class NonFacultyAuthController {

    @Autowired
    private NonFacultyAuthService nonFacultyAuthService;

    // ✅ Login
    @PostMapping("/login")
    public NonFacultyLoginResponseDTO login(@RequestBody @Valid NonFacultyLoginRequestDTO dto) {
        return nonFacultyAuthService.login(dto);
    }

    // ✅ Forgot Password
    @PostMapping("/forgot-password")
    public NonFacultyLoginResponseDTO forgotPassword(@RequestBody @Valid ForgotPasswordRequestDTO dto) {
        return nonFacultyAuthService.forgotPassword(dto);
    }

    // ✅ Verify OTP
    @PostMapping("/verify-otp")
    public NonFacultyLoginResponseDTO verifyOtp(@RequestBody @Valid OTPVerificationRequestDTO dto) {
        return nonFacultyAuthService.verifyOtp(dto);
    }

    // ✅ Reset Password
    @PostMapping("/reset-password")
    public NonFacultyLoginResponseDTO resetPassword(
            @RequestHeader("Authorization") String token,
            @RequestBody @Valid ResetPasswordRequestDTO dto) {
        return nonFacultyAuthService.resetPassword(token.substring(7), dto);
    }
}