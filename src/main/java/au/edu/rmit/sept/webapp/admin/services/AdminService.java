package au.edu.rmit.sept.webapp.admin.services;

import au.edu.rmit.sept.webapp.userManagement.models.User;
import java.util.List;

public interface AdminService {
    List<User> findAllUsers();
    User findUserByEmail(String email);
    int deleteUser(int id);
    int addStrike(int id);
    int getStrikes(int id);
}