package com.ums.repository;

import com.ums.dto.CourseDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<CourseDTO, Integer> {
    // Custom queries can be added here if needed
} 