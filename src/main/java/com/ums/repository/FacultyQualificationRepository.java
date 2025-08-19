package com.ums.repository;

import com.ums.dto.FacultyQualification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FacultyQualificationRepository extends JpaRepository<FacultyQualification, Long> {
    List<FacultyQualification> findByFacultyId(String facultyId);
} 