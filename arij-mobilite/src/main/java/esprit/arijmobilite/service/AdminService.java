package esprit.arijmobilite.service;

import esprit.arijmobilite.entity.Admin;
import esprit.arijmobilite.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {
    @Autowired
    private AdminRepository adminRepository;

    public List<Admin> findAll() {
        return adminRepository.findAll();
    }

    public Admin save(Admin admin) {
        return adminRepository.save(admin);
    }

    public Admin findById(Long id) {
        return adminRepository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        adminRepository.deleteById(id);
    }
    public Admin login(String email, String motPasse) {
        return adminRepository.findByEmailAndMotPasse(email, motPasse).orElse(null);
    }
}
