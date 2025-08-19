package com.ums.repository;

import com.ums.dto.NonFacultyRegistrationRequestDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NonFacultyRepository extends JpaRepository<NonFacultyRegistrationRequestDTO, Long> {
    boolean existsByEmail(String email);
    NonFacultyRegistrationRequestDTO findByEmail(String email);
}