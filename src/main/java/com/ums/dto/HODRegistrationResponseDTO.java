package com.ums.dto;

public class HODRegistrationResponseDTO {
    private String message;
    private boolean status;

    public HODRegistrationResponseDTO(String message, boolean status) {
        this.message = message;
        this.status = status;
    }

    // Getters and Setters
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public boolean isStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }
}