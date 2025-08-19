package com.ums.dao;

import com.ums.dto.AdminRegistrationRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class AdminDaoImpl implements AdminDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public int registerAdmin(AdminRegistrationRequestDTO dto) {
        String sql = "INSERT INTO admin (name, email, password, position, role) VALUES (?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql, 
                dto.getName(), 
                dto.getEmail(), 
                dto.getPassword(), 
                dto.getPosition(),
                dto.getRole() // ✅ Added role here
        );
    }

    @Override
    public List<AdminRegistrationRequestDTO> getAllAdmins() {
        String sql = "SELECT * FROM admin";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(AdminRegistrationRequestDTO.class));
    }

    @Override
    public AdminRegistrationRequestDTO getAdminById(Long id) {
        String sql = "SELECT * FROM admin WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(AdminRegistrationRequestDTO.class), id);
    }

    @Override
    public int updateAdmin(AdminRegistrationRequestDTO dto) {
        String sql = "UPDATE admin SET name=?, email=?, password=?, position=?, role=? WHERE id=?";
        return jdbcTemplate.update(sql, 
                dto.getName(), 
                dto.getEmail(), 
                dto.getPassword(), 
                dto.getPosition(),
                dto.getRole(), // ✅ Added role here
                dto.getId()
        );
    }

    @Override
    public int deleteAdmin(Long id) {
        String sql = "DELETE FROM admin WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}