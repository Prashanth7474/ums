package com.ums.dao;

import com.ums.dto.CourseDTO;
import java.util.List;
import java.util.Optional;

public interface CourseDao {
    List<CourseDTO> findAll();
    Optional<CourseDTO> findById(Integer id);
    CourseDTO save(CourseDTO course);
    void deleteById(Integer id);
} 