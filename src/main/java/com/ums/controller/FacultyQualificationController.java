package com.ums.controller;

import com.ums.dto.FacultyQualificationDTO;
import com.ums.service.FacultyQualificationService;
import com.ums.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/faculty-qualification")
public class FacultyQualificationController {
    @Autowired
    private FacultyQualificationService service;
    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody FacultyQualificationDTO dto, HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Missing or invalid Authorization header");
        }
        String token = authHeader.substring(7);
        String role = jwtUtil.extractRole(token);
        String designation = (String) jwtUtil.extractAllClaims(token).get("designation");
        if (role == null || designation == null ||
            !role.equalsIgnoreCase("NON_FACULTY") ||
            !designation.equalsIgnoreCase("Office-Assistent")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied: Only Office-Assistent (NON_FACULTY) can insert qualifications");
        }
        FacultyQualificationDTO saved = service.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<?> getAll(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Missing or invalid Authorization header");
        }
        String token = authHeader.substring(7);
        String role = jwtUtil.extractRole(token);
        if (role == null ||
            !(role.equalsIgnoreCase("ADMIN") || role.equalsIgnoreCase("FACULTY") || role.equalsIgnoreCase("HOD") || role.equalsIgnoreCase("SUPERADMIN"))) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied: Only ADMIN, FACULTY, HOD, or SUPERADMIN can view qualifications");
        }
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id, HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Missing or invalid Authorization header");
        }
        String token = authHeader.substring(7);
        String role = jwtUtil.extractRole(token);
        if (role == null ||
            !(role.equalsIgnoreCase("ADMIN") || role.equalsIgnoreCase("FACULTY") || role.equalsIgnoreCase("HOD") || role.equalsIgnoreCase("SUPERADMIN"))) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied: Only ADMIN, FACULTY, HOD, or SUPERADMIN can view qualifications");
        }
        Optional<FacultyQualificationDTO> details = service.findById(id);
        if (details.isPresent()) {
            return ResponseEntity.ok(details.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not found");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody FacultyQualificationDTO dto, HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Missing or invalid Authorization header");
        }
        String token = authHeader.substring(7);
        String role = jwtUtil.extractRole(token);
        if (role == null || !role.equalsIgnoreCase("FACULTY")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied: Only FACULTY can update qualifications");
        }
        FacultyQualificationDTO updated = service.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id, HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Missing or invalid Authorization header");
        }
        String token = authHeader.substring(7);
        String role = jwtUtil.extractRole(token);
        if (role == null || !role.equalsIgnoreCase("SUPERADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied: Only SUPERADMIN can delete qualifications");
        }
        service.delete(id);
        return ResponseEntity.ok("Deleted");
    }
} 