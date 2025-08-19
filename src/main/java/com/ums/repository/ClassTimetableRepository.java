package com.ums.repository;

import com.ums.dto.ClassTimetableRequestDTO;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClassTimetableRepository extends JpaRepository<ClassTimetableRequestDTO, Long> {
    List<ClassTimetableRequestDTO> findBySectionOrderByDayOfWeekAscPeriodNumberAsc(String section);
}
