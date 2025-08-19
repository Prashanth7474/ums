package com.ums.service;

import com.ums.dao.ClassTimetableDao;
import com.ums.dto.ClassTimetableRequestDTO;
import com.ums.dto.ClassTimetableResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClassTimetableService {

    @Autowired
    private ClassTimetableDao timetableDao;

    // mapper functionality inlined
    private ClassTimetableResponseDTO toResponseDTO(ClassTimetableRequestDTO dto) {
        ClassTimetableResponseDTO response = new ClassTimetableResponseDTO();
        response.setId(dto.getId());
        response.setSection(dto.getSection());
        response.setDayOfWeek(dto.getDayOfWeek());
        response.setPeriodNumber(dto.getPeriodNumber());
        response.setSubjectName(dto.getSubjectName());
        response.setSubjectCode(dto.getSubjectCode());
        response.setStartTime(dto.getStartTime());
        response.setEndTime(dto.getEndTime());
        response.setRoomNumber(dto.getRoomNumber());
        response.setSemester(dto.getSemester());
        response.setDepartment(dto.getDepartment());
        response.setAcademicYear(dto.getAcademicYear());
        return response;
    }

    // removed single save - no longer needed for controller
    // only used in bulk if you wish to re-add later
    
    
    public ClassTimetableResponseDTO saveTimetable(ClassTimetableRequestDTO requestDTO) {
        var saved = timetableDao.save(requestDTO);
        return toResponseDTO(saved);
    }

    public List<ClassTimetableResponseDTO> saveBulkTimetable(List<ClassTimetableRequestDTO> timetableList) {
        List<ClassTimetableResponseDTO> responses = new ArrayList<>();
        for (ClassTimetableRequestDTO dto : timetableList) {
            responses.add(saveTimetable(dto));  // this returns ClassTimetableResponseDTO
        }
        return responses;
    }


    public ClassTimetableResponseDTO updateTimetable(ClassTimetableRequestDTO requestDTO) {
        var updated = timetableDao.update(requestDTO);
        return updated != null ? toResponseDTO(updated) : null;
    }

    public List<ClassTimetableResponseDTO> getTimetableForSection(String section) {
        return timetableDao.findBySection(section).stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public List<ClassTimetableResponseDTO> getAllTimetables() {
        return timetableDao.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public void deleteTimetable(Long id) {
        timetableDao.deleteById(id);
    }

    public ClassTimetableResponseDTO getTimetableById(Long id) {
        var timetable = timetableDao.findById(id);
        return timetable != null ? toResponseDTO(timetable) : null;
    }
}
