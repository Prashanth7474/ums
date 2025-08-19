package com.ums.util;

import org.springframework.stereotype.Component;
import java.util.Random;

@Component
public class OtpUtil { // ✅ Fixed Name — used in AdminAuthService
    public static String generateOtp() { // made static
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000);
        return String.valueOf(otp);
    }
}