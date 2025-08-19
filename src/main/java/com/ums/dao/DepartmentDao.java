package com.ums.dao;

import com.ums.dto.DepartmentDTO;
import java.util.List;
import java.util.Optional;

public interface DepartmentDao {
    List<DepartmentDTO> findAll();
    Optional<DepartmentDTO> findById(Integer id);
    DepartmentDTO save(DepartmentDTO department);
    void deleteById(Integer id);
} 