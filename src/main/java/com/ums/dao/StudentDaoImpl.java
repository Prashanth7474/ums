package com.ums.dao;

import com.ums.dto.StudentRegistrationRequestDTO;
import com.ums.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentDaoImpl implements StudentDao {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public StudentRegistrationRequestDTO saveStudent(StudentRegistrationRequestDTO dto) {
        return studentRepository.save(dto);
    }

    @Override
    public List<StudentRegistrationRequestDTO> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public StudentRegistrationRequestDTO getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public StudentRegistrationRequestDTO updateStudent(StudentRegistrationRequestDTO dto) {
        return studentRepository.save(dto);
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    @Override
    public boolean existsByEmail(String email) {
        return studentRepository.existsByEmail(email);
    }

    @Override
    public StudentRegistrationRequestDTO findByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    @Override
    public Page<StudentRegistrationRequestDTO> getAllStudents(Pageable pageable) {
        return studentRepository.findAll(pageable);
    }
}