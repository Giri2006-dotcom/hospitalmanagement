package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Admin;
import com.examly.springapp.repository.AdminRepository;

@Service
public class AdminServiceImpl implements AdminService {
    
    @Autowired
    private AdminRepository adminRepository;
    
    @Override
    public Admin saveAdmin(Admin admin) {
        return adminRepository.save(admin);
    }
    
    @Override
    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }
    
    @Override
    public Admin getAdminById(Long id) {
        return adminRepository.findById(id).orElse(null);
    }
    
    @Override
    public Admin updateAdmin(Long id, Admin admin) {
        if (adminRepository.existsById(id)) {
            admin.setAdminId(id);
            return adminRepository.save(admin);
        }
        return null;
    }
    
    @Override
    public void deleteAdmin(Long id) {
        adminRepository.deleteById(id);
    }
}
