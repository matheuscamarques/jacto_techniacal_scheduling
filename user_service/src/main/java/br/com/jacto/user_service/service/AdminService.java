package br.com.jacto.user_service.service;

import br.com.jacto.user_service.dto.AdminCreateDTO;
import br.com.jacto.user_service.model.Admin;
import br.com.jacto.user_service.repository.AdminRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AdminService {
    private final AdminRepository adminRepository;

    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    public Optional<Admin> getAdminById(UUID id) {
        return adminRepository.findById(id);
    }

    public Admin createAdmin(AdminCreateDTO adminCreateDTO) {
        Admin admin = new Admin();
        admin.setFullName(adminCreateDTO.getFullName());
        admin.setEmail(adminCreateDTO.getEmail());
        admin.setPhoneNumber(adminCreateDTO.getPhoneNumber());
        admin.setAddress(adminCreateDTO.getAddress());
        return adminRepository.save(admin);
    }

    public Admin createAdmin(Admin admin) {
        return adminRepository.save(admin);
    }

    public Optional<Admin> updateAdmin(UUID id, Admin adminDetails) {
        return adminRepository.findById(id).map(admin -> {
            admin.setFullName(adminDetails.getFullName());
            admin.setEmail(adminDetails.getEmail());
            admin.setPhoneNumber(adminDetails.getPhoneNumber());
            admin.setAddress(adminDetails.getAddress());
            return adminRepository.save(admin);
        });
    }

    public void deleteAdmin(UUID id) {
        adminRepository.deleteById(id);
    }
}
