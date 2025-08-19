package com.ums.dto;

public class HODLoginResponseDTO {

    private String message;
    private boolean status;
    private String token;  // optional if needed

    // ✅ Add this constructor
    public HODLoginResponseDTO(String message, boolean status) {
        this.message = message;
        this.status = status;
    }

    // Optionally add this one if you also want to include a token
    public HODLoginResponseDTO(String message, boolean status, String token) {
        this.message = message;
        this.status = status;
        this.token = token;
    }

    // Getters and Setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
