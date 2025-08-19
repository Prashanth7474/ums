package com.ums.repository;

import com.ums.dto.FacultyRegistrationRequestDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FacultyRepository extends JpaRepository<FacultyRegistrationRequestDTO, Long> {
    boolean existsByEmail(String email);
    FacultyRegistrationRequestDTO findByEmail(String email);
    long countByDepartment(String department);
}