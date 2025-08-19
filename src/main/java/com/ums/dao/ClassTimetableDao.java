package com.ums.dao;

import com.ums.dto.ClassTimetableRequestDTO;

import java.util.List;

public interface ClassTimetableDao {
    ClassTimetableRequestDTO save(ClassTimetableRequestDTO timetable);
    ClassTimetableRequestDTO update(ClassTimetableRequestDTO timetable);
    List<ClassTimetableRequestDTO> findBySection(String section);
    List<ClassTimetableRequestDTO> findAll();
    void deleteById(Long id);
    ClassTimetableRequestDTO findById(Long id);

    // ✅ add this
    void saveBulk(List<ClassTimetableRequestDTO> timetableList);
}
