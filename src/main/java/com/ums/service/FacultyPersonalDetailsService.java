package com.ums.service;

import com.ums.dto.FacultyPersonalDetails;
import com.ums.dto.FacultyPersonalDetailsDTO;
import com.ums.repository.FacultyPersonalDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FacultyPersonalDetailsService {
    @Autowired
    private FacultyPersonalDetailsRepository repository;

    // Mapping methods
    private FacultyPersonalDetailsDTO toDTO(FacultyPersonalDetails entity) {
        FacultyPersonalDetailsDTO dto = new FacultyPersonalDetailsDTO();
        dto.setId(entity.getId());
        dto.setFullname(entity.getFullname());
        dto.setPhn_no(entity.getPhn_no());
        dto.setAnother_phn_no(entity.getAnother_phn_no());
        dto.setDob(entity.getDob());
        dto.setGender(entity.getGender());
        dto.setFatherOrHusbandName(entity.getFatherOrHusbandName());
        dto.setNationality(entity.getNationality());
        dto.setReligion(entity.getReligion());
        dto.setCaste(entity.getCaste());
        dto.setMotherTongue(entity.getMotherTongue());
        dto.setIsPhysicallyChallenged(entity.getIsPhysicallyChallenged());
        dto.setAadharNo(entity.getAadharNo());
        return dto;
    }

    private FacultyPersonalDetails toEntity(FacultyPersonalDetailsDTO dto) {
        FacultyPersonalDetails entity = new FacultyPersonalDetails();
        entity.setId(dto.getId());
        entity.setFullname(dto.getFullname());
        entity.setPhn_no(dto.getPhn_no());
        entity.setAnother_phn_no(dto.getAnother_phn_no());
        entity.setDob(dto.getDob());
        entity.setGender(dto.getGender());
        entity.setFatherOrHusbandName(dto.getFatherOrHusbandName());
        entity.setNationality(dto.getNationality());
        entity.setReligion(dto.getReligion());
        entity.setCaste(dto.getCaste());
        entity.setMotherTongue(dto.getMotherTongue());
        entity.setIsPhysicallyChallenged(dto.getIsPhysicallyChallenged());
        entity.setAadharNo(dto.getAadharNo());
        return entity;
    }

    public FacultyPersonalDetailsDTO save(FacultyPersonalDetailsDTO dto) {
        FacultyPersonalDetails entity = toEntity(dto);
        FacultyPersonalDetails saved = repository.save(entity);
        return toDTO(saved);
    }

    public List<FacultyPersonalDetailsDTO> findAll() {
        return repository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public Optional<FacultyPersonalDetailsDTO> findById(Long id) {
        return repository.findById(id).map(this::toDTO);
    }

    public FacultyPersonalDetailsDTO update(Long id, FacultyPersonalDetailsDTO dto) {
        FacultyPersonalDetails entity = toEntity(dto);
        entity.setId(id);
        FacultyPersonalDetails updated = repository.save(entity);
        return toDTO(updated);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
} 