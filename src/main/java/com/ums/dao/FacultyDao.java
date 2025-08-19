package com.ums.dao;

import com.ums.dto.FacultyRegistrationRequestDTO;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface FacultyDao {
    FacultyRegistrationRequestDTO saveFaculty(FacultyRegistrationRequestDTO dto);
    List<FacultyRegistrationRequestDTO> getAllFaculty();
    FacultyRegistrationRequestDTO getFacultyById(Long id);
    FacultyRegistrationRequestDTO updateFaculty(FacultyRegistrationRequestDTO dto);
    void deleteFaculty(Long id);
    boolean existsByEmail(String email);
    FacultyRegistrationRequestDTO findByEmail(String email);
    Page<FacultyRegistrationRequestDTO> getAllFaculty(Pageable pageable);
}