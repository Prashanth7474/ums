package com.ums.repository;

import com.ums.dto.StudentRegistrationRequestDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<StudentRegistrationRequestDTO, Long> {
    boolean existsByEmail(String email);
    StudentRegistrationRequestDTO findByEmail(String email);
}