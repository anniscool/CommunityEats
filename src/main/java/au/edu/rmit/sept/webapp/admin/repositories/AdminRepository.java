package au.edu.rmit.sept.webapp.admin.repositories;

import au.edu.rmit.sept.webapp.userManagement.signUp.User;

import java.util.List;

public interface AdminRepository {

    List<User> findAllUsers();

    User findUserByEmail(String email);

    int deleteUser(int id);

    int addStrike(int id);

    int getStrikes(int id);
}
