package com.ums.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ums.repository.SuperAdminRepository;

@Repository
public class SuperAdminDaoImpl implements SuperAdminDao {

    @Autowired
    private SuperAdminRepository superAdminRepository;

    @Override
    public String getEmail() { return superAdminRepository.getEmail(); }

    @Override
    public String getPassword() { return superAdminRepository.getPassword(); }

    @Override
    public void updatePassword(String newPassword) { superAdminRepository.updatePassword(newPassword); }
}
