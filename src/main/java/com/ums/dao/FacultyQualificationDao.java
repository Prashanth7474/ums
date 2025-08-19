package com.ums.dao;

import com.ums.dto.FacultyQualification;
import java.util.List;

public interface FacultyQualificationDao {
    FacultyQualification save(FacultyQualification qualification);
    List<FacultyQualification> findAll();
    FacultyQualification findById(Long id);
    FacultyQualification update(FacultyQualification qualification);
    void delete(Long id);
    List<FacultyQualification> findByFacultyId(String facultyId);
} 