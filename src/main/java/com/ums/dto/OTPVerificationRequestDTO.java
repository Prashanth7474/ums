package com.ums.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class OTPVerificationRequestDTO {
 

    @NotBlank
    private String otp;
 

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

    // Getters and Setters
    
}