package com.ums.repository;

import com.ums.dto.HODRegistrationRequestDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HODRepository extends JpaRepository<HODRegistrationRequestDTO, Long> {
    boolean existsByEmail(String email);
    
    // ✅ Add this method:
    HODRegistrationRequestDTO findByEmail(String email);
    
    HODRegistrationRequestDTO findByDepartmentId(String departmentId);
}