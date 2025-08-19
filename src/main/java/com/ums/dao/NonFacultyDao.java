package com.ums.dao;

import com.ums.dto.NonFacultyRegistrationRequestDTO;
import java.util.List;

public interface NonFacultyDao {

    NonFacultyRegistrationRequestDTO save(NonFacultyRegistrationRequestDTO dto);

    List<NonFacultyRegistrationRequestDTO> getAll();

    NonFacultyRegistrationRequestDTO getById(Long id);

    NonFacultyRegistrationRequestDTO update(NonFacultyRegistrationRequestDTO dto);

    void delete(Long id);

    boolean existsByEmail(String email);

    NonFacultyRegistrationRequestDTO findByEmail(String email);
}