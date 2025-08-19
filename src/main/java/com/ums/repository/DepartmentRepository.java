package com.ums.repository;

import com.ums.dto.DepartmentDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<DepartmentDTO, Integer> {
    // Custom queries can be added here if needed
} 