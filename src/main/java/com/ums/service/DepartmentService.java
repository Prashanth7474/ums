package com.ums.service;

import com.ums.dto.DepartmentDTO;
import com.ums.dto.HODRegistrationRequestDTO;
import com.ums.repository.DepartmentRepository;
import com.ums.repository.FacultyRepository;
import com.ums.repository.HODRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private FacultyRepository facultyRepository;

    @Autowired
    private HODRepository hodRepository;

    public List<DepartmentDTO> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Optional<DepartmentDTO> getDepartmentById(Integer id) {
        return departmentRepository.findById(id);
    }

    public DepartmentDTO saveDepartment(DepartmentDTO department) {
        HODRegistrationRequestDTO hod = hodRepository.findByDepartmentId(department.getDepartment_code());
        department.setHeadOfDepartment(hod);
        int count = getFacultyCountForDepartment(department.getDepartment_name());
        department.setFaculty_count(count);
        return departmentRepository.save(department);
    }

    public void deleteDepartment(Integer id) {
        departmentRepository.deleteById(id);
    }

    public int getFacultyCountForDepartment(String department) {
        return (int) facultyRepository.countByDepartment(department);
    }

    public DepartmentDTO updateFacultyCount(DepartmentDTO department) {
        int count = getFacultyCountForDepartment(department.getDepartment_name());
        department.setFaculty_count(count);
        HODRegistrationRequestDTO hod = hodRepository.findByDepartmentId(department.getDepartment_code());
        department.setHeadOfDepartment(hod);
        return departmentRepository.save(department);
    }
} 