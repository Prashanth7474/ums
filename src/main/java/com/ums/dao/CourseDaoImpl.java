package com.ums.dao;

import com.ums.dto.CourseDTO;
import com.ums.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CourseDaoImpl implements CourseDao {
    @Autowired
    private CourseRepository courseRepository;

    @Override
    public List<CourseDTO> findAll() {
        return courseRepository.findAll();
    }

    @Override
    public Optional<CourseDTO> findById(Integer id) {
        return courseRepository.findById(id);
    }

    @Override
    public CourseDTO save(CourseDTO course) {
        return courseRepository.save(course);
    }

    @Override
    public void deleteById(Integer id) {
        courseRepository.deleteById(id);
    }
} 