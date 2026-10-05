package au.edu.rmit.sept.webapp.userManagement.repositories;

import au.edu.rmit.sept.webapp.userManagement.models.User;

public interface UserRepository {
    int insertUser(User user);

    boolean searchUserByEmail(String email);

    User findByEmail(String email);

    String updateCookProfile(User user);

}