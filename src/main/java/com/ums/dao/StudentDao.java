package com.ums.dao;

import com.ums.dto.StudentRegistrationRequestDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface StudentDao {

    StudentRegistrationRequestDTO saveStudent(StudentRegistrationRequestDTO dto);

    List<StudentRegistrationRequestDTO> getAllStudents();

    StudentRegistrationRequestDTO getStudentById(Long id);

    StudentRegistrationRequestDTO updateStudent(StudentRegistrationRequestDTO dto);

    void deleteStudent(Long id);

    boolean existsByEmail(String email);

    StudentRegistrationRequestDTO findByEmail(String email);

    Page<StudentRegistrationRequestDTO> getAllStudents(Pageable pageable);
}