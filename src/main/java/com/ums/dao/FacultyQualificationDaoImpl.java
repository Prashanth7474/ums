package com.ums.dao;

import com.ums.dto.FacultyQualification;
import com.ums.repository.FacultyQualificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FacultyQualificationDaoImpl implements FacultyQualificationDao {
    @Autowired
    private FacultyQualificationRepository repository;

    @Override
    public FacultyQualification save(FacultyQualification qualification) {
        return repository.save(qualification);
    }

    @Override
    public List<FacultyQualification> findAll() {
        return repository.findAll();
    }

    @Override
    public FacultyQualification findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public FacultyQualification update(FacultyQualification qualification) {
        return repository.save(qualification);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<FacultyQualification> findByFacultyId(String facultyId) {
        return repository.findByFacultyId(facultyId);
    }
} 