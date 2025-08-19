package com.ums.service;

import com.ums.dao.CourseDao;
import com.ums.dto.CourseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    @Autowired
    private CourseDao courseDao;

    public List<CourseDTO> getAllCourses() {
        return courseDao.findAll();
    }

    public Optional<CourseDTO> getCourseById(Integer id) {
        return courseDao.findById(id);
    }

    public CourseDTO saveCourse(CourseDTO course) {
        return courseDao.save(course);
    }

    public void deleteCourse(Integer id) {
        courseDao.deleteById(id);
    }
} 