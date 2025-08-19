package com.ums.dao;

import com.ums.dto.FacultyRegistrationRequestDTO;
import com.ums.repository.FacultyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FacultyDaoImpl implements FacultyDao {

    @Autowired
    private FacultyRepository facultyRepository;

    @Override
    public FacultyRegistrationRequestDTO saveFaculty(FacultyRegistrationRequestDTO dto) {
        return facultyRepository.save(dto);
    }

    @Override
    public List<FacultyRegistrationRequestDTO> getAllFaculty() {
        return facultyRepository.findAll();
    }

    @Override
    public FacultyRegistrationRequestDTO getFacultyById(Long id) {
        return facultyRepository.findById(id).orElse(null);
    }

    @Override
    public FacultyRegistrationRequestDTO updateFaculty(FacultyRegistrationRequestDTO dto) {
        return facultyRepository.save(dto);
    }

    @Override
    public void deleteFaculty(Long id) {
        facultyRepository.deleteById(id);
    }

    @Override
    public boolean existsByEmail(String email) {
        return facultyRepository.existsByEmail(email);
    }

    @Override
    public FacultyRegistrationRequestDTO findByEmail(String email) {
        return facultyRepository.findByEmail(email);
    }

    @Override
    public Page<FacultyRegistrationRequestDTO> getAllFaculty(Pageable pageable) {
        return facultyRepository.findAll(pageable);
    }
}