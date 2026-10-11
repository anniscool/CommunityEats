package au.edu.rmit.sept.webapp.admin.services;

import java.util.List;

import au.edu.rmit.sept.webapp.admin.repositories.AdminRepository;
import au.edu.rmit.sept.webapp.userManagement.models.User;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AdminServiceImpl implements AdminService {

    private final AdminRepository adminRepository;

    public AdminServiceImpl(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    public List<User> findAllUsers() {
        return adminRepository.findAllUsers();
    }

    public User findUserByEmail(String email) {
        return adminRepository.findUserByEmail(email);
    }

    public int deleteUser(int id) {
        return adminRepository.deleteUser(id);
    }

    public int addStrike(int id) {
        return adminRepository.addStrike(id);
    }

    public int getStrikes(int id) {
        return adminRepository.getStrikes(id);
    }

    public Optional<Integer> getBuyerIdByReviewId(int id) {
        return adminRepository.getBuyerIdByReviewId(id);
    }

    public int adminClearReviewById(int id) {
        return adminRepository.adminClearReviewById(id);
    }
}