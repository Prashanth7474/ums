package com.ums.service;

import com.ums.dao.FacultyQualificationDao;
import com.ums.dto.FacultyQualification;
import com.ums.dto.FacultyQualificationDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FacultyQualificationService {
    @Autowired
    private FacultyQualificationDao dao;

    private FacultyQualificationDTO toDTO(FacultyQualification entity) {
        FacultyQualificationDTO dto = new FacultyQualificationDTO();
        dto.setId(entity.getId());
        dto.setFacultyId(entity.getFacultyId());
        dto.setQualification(entity.getQualification());
        dto.setBranchOrSpecialization(entity.getBranchOrSpecialization());
        dto.setLevel(entity.getLevel());
        dto.setInstitution(entity.getInstitution());
        dto.setUniversity(entity.getUniversity());
        dto.setPlace(entity.getPlace());
        dto.setPercentage(entity.getPercentage());
        dto.setYop(entity.getYop());
        return dto;
    }

    private FacultyQualification toEntity(FacultyQualificationDTO dto) {
        FacultyQualification entity = new FacultyQualification();
        entity.setId(dto.getId());
        entity.setFacultyId(dto.getFacultyId());
        entity.setQualification(dto.getQualification());
        entity.setBranchOrSpecialization(dto.getBranchOrSpecialization());
        entity.setLevel(dto.getLevel());
        entity.setInstitution(dto.getInstitution());
        entity.setUniversity(dto.getUniversity());
        entity.setPlace(dto.getPlace());
        entity.setPercentage(dto.getPercentage());
        entity.setYop(dto.getYop());
        return entity;
    }

    public FacultyQualificationDTO save(FacultyQualificationDTO dto) {
        FacultyQualification entity = toEntity(dto);
        FacultyQualification saved = dao.save(entity);
        return toDTO(saved);
    }

    public List<FacultyQualificationDTO> findAll() {
        return dao.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public Optional<FacultyQualificationDTO> findById(Long id) {
        FacultyQualification entity = dao.findById(id);
        return entity != null ? Optional.of(toDTO(entity)) : Optional.empty();
    }

    public FacultyQualificationDTO update(Long id, FacultyQualificationDTO dto) {
        FacultyQualification entity = toEntity(dto);
        entity.setId(id);
        FacultyQualification updated = dao.update(entity);
        return toDTO(updated);
    }

    public void delete(Long id) {
        dao.delete(id);
    }

    public List<FacultyQualificationDTO> findByFacultyId(String facultyId) {
        return dao.findByFacultyId(facultyId).stream().map(this::toDTO).collect(Collectors.toList());
    }
} 