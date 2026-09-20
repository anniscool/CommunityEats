package au.edu.rmit.sept.webapp.userManagement.logIn;

import au.edu.rmit.sept.webapp.userManagement.signUp.User;
import au.edu.rmit.sept.webapp.userManagement.logIn.ReturningUser;

public interface ReturningUserRepository {

    User findUserByEmail(String email);

    int updateBuyerProfile (User buyer);

    ReturningUser findExistingUserByEmail(String email);

}
