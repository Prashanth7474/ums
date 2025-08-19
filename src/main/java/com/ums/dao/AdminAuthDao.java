package com.ums.dao;

import com.ums.dto.AdminRegistrationRequestDTO;

public interface AdminAuthDao {
    AdminRegistrationRequestDTO findByEmail(String email);
    int updatePassword(String email, String newPassword);
    
}