package com.ums.controller;

import com.ums.dto.ClassTimetableRequestDTO;
import com.ums.dto.ClassTimetableResponseDTO;
import com.ums.service.ClassTimetableService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/timetable")
public class ClassTimetableController {

    @Autowired
    private ClassTimetableService timetableService;

    // ✅ BULK SAVE - HOD only
    @PostMapping("/save-bulk")
    public List<ClassTimetableResponseDTO> saveBulkTimetable(@RequestBody List<ClassTimetableRequestDTO> timetableList) {
        return timetableService.saveBulkTimetable(timetableList);
    }


    // Update existing timetable entry
    @PutMapping("/update")
    public ClassTimetableResponseDTO updateTimetable(@RequestBody ClassTimetableRequestDTO dto) {
        return timetableService.updateTimetable(dto);
    }

    // Student - get timetable for their section
    @GetMapping("/section/{section}")
    public List<ClassTimetableResponseDTO> getSectionTimetable(@PathVariable String section) {
        return timetableService.getTimetableForSection(section);
    }

    // Admin/Faculty/HOD - get all timetables
    @GetMapping("/all")
    public List<ClassTimetableResponseDTO> getAllTimetables() {
        return timetableService.getAllTimetables();
    }

    // Get timetable by ID
    @GetMapping("/{id}")
    public ClassTimetableResponseDTO getById(@PathVariable Long id) {
        return timetableService.getTimetableById(id);
    }

    // Delete timetable by ID
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        timetableService.deleteTimetable(id);
    }
}
