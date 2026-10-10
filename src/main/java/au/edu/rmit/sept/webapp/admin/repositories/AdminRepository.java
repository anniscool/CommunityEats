package au.edu.rmit.sept.webapp.admin.repositories;

import au.edu.rmit.sept.webapp.userManagement.models.User;

import java.util.List;

import java.util.Optional;

public interface AdminRepository {

    List<User> findAllUsers();

    User findUserByEmail(String email);

    int deleteUser(int id);

    int addStrike(int id);

    int getStrikes(int id);

    Optional<Integer> getBuyerIdByReviewId(int id);

    int adminClearReviewById(int id);
}
