package com.ums.dto;

public class FacultyRegistrationResponseDTO {
    private String message;
    private boolean status;

    public FacultyRegistrationResponseDTO(String message, boolean status) {
        this.message = message;
        this.status = status;
    }

    // Getters and setters
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public boolean isStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }
}