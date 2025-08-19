package com.ums.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SuperAdminRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public String getEmail() {
        String sql = "SELECT email FROM superadmin LIMIT 1";
        return jdbcTemplate.queryForObject(sql, String.class);
    }

    public String getPassword() {
        String sql = "SELECT password FROM superadmin LIMIT 1";
        return jdbcTemplate.queryForObject(sql, String.class);
    }

    public void updatePassword(String newPassword) {
        String sql = "UPDATE superadmin SET password = ? WHERE email = ?";
        jdbcTemplate.update(sql, newPassword, getEmail());
    }
}