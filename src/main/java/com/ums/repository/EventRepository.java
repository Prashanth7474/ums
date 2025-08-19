package com.ums.repository;

import com.ums.dto.EventRequestDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<EventRequestDto, Long> {

    // ✅ This enables department filtering
    List<EventRequestDto> findByDepartmentId(Integer departmentId);
}
