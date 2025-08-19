package com.ums.expection;

public class InvalidOTPException extends RuntimeException {
    
    public InvalidOTPException(String message) {
        super(message);
    }
}
