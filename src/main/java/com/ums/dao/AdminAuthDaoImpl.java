// ✅ AdminAuthDaoImpl.java
package com.ums.dao;

import com.ums.dto.AdminRegistrationRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AdminAuthDaoImpl implements AdminAuthDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public AdminRegistrationRequestDTO findByEmail(String email) {
        String sql = "SELECT * FROM admin WHERE email = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(AdminRegistrationRequestDTO.class), email);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public int updatePassword(String email, String newPassword) {
        String sql = "UPDATE admin SET password = ? WHERE email = ?";
        return jdbcTemplate.update(sql, newPassword, email);
    }
}