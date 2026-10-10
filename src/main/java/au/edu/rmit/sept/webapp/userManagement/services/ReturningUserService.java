package au.edu.rmit.sept.webapp.userManagement.services;

import au.edu.rmit.sept.webapp.userManagement.models.ReturningUser;
import au.edu.rmit.sept.webapp.userManagement.models.User;

public interface ReturningUserService {

    User findByEmail(String email);

    int updateProfile(User buyer);

    ReturningUser findExistingByEmail(String email);

    int deleteUser(int id);

}
