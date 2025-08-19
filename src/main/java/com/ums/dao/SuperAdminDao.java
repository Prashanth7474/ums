package com.ums.dao;

public interface SuperAdminDao {
    String getEmail();
    String getPassword();
    void updatePassword(String newPassword);
}

