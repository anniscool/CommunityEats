package au.edu.rmit.sept.webapp.userManagement.services;

import au.edu.rmit.sept.webapp.userManagement.models.User;
import au.edu.rmit.sept.webapp.userManagement.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean emailExists(String email) {
        return userRepository.searchUserByEmail(email);
    }

    public void registerUser(User user) {
        userRepository.insertUser(user);
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public void updateCookProfile(User user) {
        userRepository.updateCookProfile(user);
    }

    public User findUserById(int id) {
        return userRepository.findById(id);
    }
}