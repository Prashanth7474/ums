package com.ums.controller;

import com.ums.dto.CourseDTO;
import com.ums.dto.DepartmentDTO;
import com.ums.service.CourseService;
import com.ums.service.DepartmentService;
import com.ums.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/courses")
public class CourseController {
    @Autowired
    private CourseService courseService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping
    public List<CourseDTO> getAllCourses() {
        return courseService.getAllCourses();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseDTO> getCourseById(@PathVariable Integer id) {
        Optional<CourseDTO> courseOpt = courseService.getCourseById(id);
        return courseOpt.map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createCourse(@RequestBody CourseRequest courseRequest, HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Missing or invalid Authorization header");
        }
        String token = authHeader.substring(7);
        String role = jwtUtil.extractRole(token);
        String position = jwtUtil.extractClaim(token, claims -> claims.get("position", String.class));
        if (role == null || !role.equalsIgnoreCase("ADMIN") || position == null || !position.equalsIgnoreCase("Principal")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied: Only ADMIN with Principal position can create courses");
        }
        if (courseRequest.department_id == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Department ID must be provided in the body");
        }
        DepartmentDTO department = departmentService.getDepartmentById(courseRequest.department_id).orElse(null);
        if (department == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid department ID");
        }
        CourseDTO course = new CourseDTO();
        course.setCourse_code(courseRequest.course_code);
        course.setCourse_name(courseRequest.course_name);
        course.setDescription(courseRequest.description);
        course.setCredits(courseRequest.credits);
        course.setWeeks(courseRequest.weeks);
        course.setDepartment(department);
        CourseDTO saved = courseService.saveCourse(course);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseDTO> updateCourse(@PathVariable Integer id, @RequestBody CourseRequest courseRequest) {
        Optional<CourseDTO> courseOpt = courseService.getCourseById(id);
        if (courseOpt.isPresent()) {
            if (courseRequest.department_id == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
            }
            DepartmentDTO department = departmentService.getDepartmentById(courseRequest.department_id).orElse(null);
            if (department == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
            }
            CourseDTO course = courseOpt.get();
            course.setCourse_code(courseRequest.course_code);
            course.setCourse_name(courseRequest.course_name);
            course.setDescription(courseRequest.description);
            course.setCredits(courseRequest.credits);
            course.setWeeks(courseRequest.weeks);
            course.setDepartment(department);
            return ResponseEntity.ok(courseService.saveCourse(course));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Integer id) {
        if (courseService.getCourseById(id).isPresent()) {
            courseService.deleteCourse(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}

class CourseRequest {
    public String course_code;
    public String course_name;
    public String description;
    public Integer credits;
    public Integer weeks;
    public Integer department_id;
}