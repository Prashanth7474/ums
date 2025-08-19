package com.ums.dao;

import com.ums.dto.HODRegistrationRequestDTO;
import java.util.List;

public interface HODDao {
    HODRegistrationRequestDTO saveHOD(HODRegistrationRequestDTO dto);
    List<HODRegistrationRequestDTO> getAllHODs();
    HODRegistrationRequestDTO getHODById(Long id);
    void deleteHOD(Long id);
    
    // ✅ Add these two methods to fix your AdminAuthService errors:
    boolean existsByEmail(String email);
    HODRegistrationRequestDTO findByEmail(String email);
    
}