package com.ums.dao;

import com.ums.dto.HODRegistrationRequestDTO;
import com.ums.repository.HODRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class HODDaoImpl implements HODDao {

    @Autowired
    private HODRepository hodRepository;

    @Override
    public HODRegistrationRequestDTO saveHOD(HODRegistrationRequestDTO dto) {
        return hodRepository.save(dto);
    }

    @Override
    public List<HODRegistrationRequestDTO> getAllHODs() {
        return hodRepository.findAll();
    }

    @Override
    public HODRegistrationRequestDTO getHODById(Long id) {
        return hodRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteHOD(Long id) {
        hodRepository.deleteById(id);
    }

    // ✅ Implement added methods:

    @Override
    public boolean existsByEmail(String email) {
        return hodRepository.existsByEmail(email);
    }

    @Override
    public HODRegistrationRequestDTO findByEmail(String email) {
        return hodRepository.findByEmail(email);
    }
}