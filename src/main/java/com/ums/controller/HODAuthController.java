package com.ums.controller;

import com.ums.dto.*;

import com.ums.service.HODAuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hod/auth")
public class HODAuthController {

    @Autowired
    private HODAuthService hodAuthService;

    // ✅ Login
    @PostMapping("/login")
    public HODLoginResponseDTO login(@RequestBody @Valid HODLoginRequestDTO dto) {
        return hodAuthService.login(dto);
    }

    // ✅ Forgot Password
    @PostMapping("/forgot-password")
    public HODLoginResponseDTO forgotPassword(@RequestBody @Valid ForgotPasswordRequestDTO dto) {
        return hodAuthService.forgotPassword(dto);
    }

    // ✅ Verify OTP
    @PostMapping("/verify-otp")
    public HODLoginResponseDTO verifyOtp(@RequestBody @Valid OTPVerificationRequestDTO dto) {
        return hodAuthService.verifyOtp(dto);
    }

    // ✅ Reset Password
    @PostMapping("/reset-password")
    public HODLoginResponseDTO resetPassword(
            @RequestHeader("Authorization") String authHeader,
            @RequestBody @Valid ResetPasswordRequestDTO dto) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return new HODLoginResponseDTO("Missing or invalid token", false);
        }

        String token = authHeader.substring(7).trim(); // ✅ fix for 500 error
        return hodAuthService.resetPassword(token, dto);
    }
}