package au.edu.rmit.sept.webapp.userManagement.repositories;

import au.edu.rmit.sept.webapp.userManagement.models.User;
import au.edu.rmit.sept.webapp.userManagement.models.ReturningUser;

public interface ReturningUserRepository {

    User findUserByEmail(String email);

    int updateBuyerProfile (User buyer);

    ReturningUser findExistingUserByEmail(String email);

    int deactivateUser(int id);

}
