package com.ums.config;


import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Component
public class SuperAdminTableInitializer {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @PostConstruct
    public void init() {
        // Auto-create superadmin table without ID
        String createTableSql = "CREATE TABLE IF NOT EXISTS superadmin (" +
                "email VARCHAR(255) PRIMARY KEY," +   // email is primary key
                "password VARCHAR(255) NOT NULL" +
                ")";
        jdbcTemplate.execute(createTableSql);

        // Check if superadmin already exists
        String checkAdminSql = "SELECT COUNT(*) FROM superadmin WHERE email = ?";
        Integer count = jdbcTemplate.queryForObject(checkAdminSql, Integer.class, "anubothuprashanthkumar@gmail.com");

        // If not exists, insert default superadmin
        if (count != null && count == 0) {
            String insertSql = "INSERT INTO superadmin (email, password) VALUES (?, ?)";
            jdbcTemplate.update(insertSql, "anubothuprashanthkumar@gmail.com", passwordEncoder.encode("1234"));
            System.out.println("✅ Default SuperAdmin inserted.");
        } else {
            System.out.println("✅ SuperAdmin already exists.");
        }
    }
}

