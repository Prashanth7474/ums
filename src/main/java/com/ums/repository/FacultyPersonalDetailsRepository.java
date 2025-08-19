package com.ums.repository;

import com.ums.dto.FacultyPersonalDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FacultyPersonalDetailsRepository extends JpaRepository<FacultyPersonalDetails, Long> {
} 