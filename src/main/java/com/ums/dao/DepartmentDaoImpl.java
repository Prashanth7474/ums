package com.ums.dao;

import com.ums.dto.DepartmentDTO;
import com.ums.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class DepartmentDaoImpl implements DepartmentDao {
    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public List<DepartmentDTO> findAll() {
        return departmentRepository.findAll();
    }

    @Override
    public Optional<DepartmentDTO> findById(Integer id) {
        return departmentRepository.findById(id);
    }

    @Override
    public DepartmentDTO save(DepartmentDTO department) {
        return departmentRepository.save(department);
    }

    @Override
    public void deleteById(Integer id) {
        departmentRepository.deleteById(id);
    }
} 