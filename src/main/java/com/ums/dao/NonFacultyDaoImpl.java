package com.ums.dao;

import com.ums.dto.NonFacultyRegistrationRequestDTO;
import com.ums.repository.NonFacultyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class NonFacultyDaoImpl implements NonFacultyDao {

    @Autowired
    private NonFacultyRepository nonFacultyRepository;

    @Override
    public NonFacultyRegistrationRequestDTO save(NonFacultyRegistrationRequestDTO dto) {
        return nonFacultyRepository.save(dto);
    }

    @Override
    public List<NonFacultyRegistrationRequestDTO> getAll() {
        return nonFacultyRepository.findAll();
    }

    @Override
    public NonFacultyRegistrationRequestDTO getById(Long id) {
        return nonFacultyRepository.findById(id).orElse(null);
    }

    @Override
    public NonFacultyRegistrationRequestDTO update(NonFacultyRegistrationRequestDTO dto) {
        return nonFacultyRepository.save(dto);
    }

    @Override
    public void delete(Long id) {
        nonFacultyRepository.deleteById(id);
    }

    @Override
    public boolean existsByEmail(String email) {
        return nonFacultyRepository.existsByEmail(email);
    }

    @Override
    public NonFacultyRegistrationRequestDTO findByEmail(String email) {
        return nonFacultyRepository.findByEmail(email);
    }
}