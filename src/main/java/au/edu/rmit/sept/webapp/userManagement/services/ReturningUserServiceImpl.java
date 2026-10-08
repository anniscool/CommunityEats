package au.edu.rmit.sept.webapp.userManagement.services;

import au.edu.rmit.sept.webapp.userManagement.models.ReturningUser;
import au.edu.rmit.sept.webapp.userManagement.models.User;
import au.edu.rmit.sept.webapp.userManagement.repositories.ReturningUserRepository;
import au.edu.rmit.sept.webapp.userManagement.repositories.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class ReturningUserServiceImpl implements ReturningUserService {

    private final UserRepository userRepository;

    private final ReturningUserRepository returningUserRepository;

    public ReturningUserServiceImpl(UserRepository userRepository, ReturningUserRepository returningUserRepository) {
        this.userRepository = userRepository;
        this.returningUserRepository = returningUserRepository;
    }

    public User findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public int updateProfile(User buyer) {
        return returningUserRepository.updateBuyerProfile(buyer);
    }

    public ReturningUser findExistingByEmail(String email) {
        return returningUserRepository.findExistingUserByEmail(email);
    }

    public int deleteUser(int id) {
        return returningUserRepository.deactivateUser(id);
    }

}
