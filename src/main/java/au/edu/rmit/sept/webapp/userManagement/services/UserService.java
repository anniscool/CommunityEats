package au.edu.rmit.sept.webapp.userManagement.services;

import au.edu.rmit.sept.webapp.userManagement.models.User;
import au.edu.rmit.sept.webapp.userManagement.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;

@Service
public interface UserService {
    boolean emailExists(String email);
    void registerUser(User user);
    User getUserByEmail(String email);
    void updateCookProfile(User user);
    User findUserById(int id);
}