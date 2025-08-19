// ✅ AdminDao.java
package com.ums.dao;

import com.ums.dto.AdminRegistrationRequestDTO;
import java.util.List;

public interface AdminDao {
    int registerAdmin(AdminRegistrationRequestDTO dto);
    List<AdminRegistrationRequestDTO> getAllAdmins();
    AdminRegistrationRequestDTO getAdminById(Long id);
    int updateAdmin(AdminRegistrationRequestDTO dto);
    int deleteAdmin(Long id);
}