package au.edu.rmit.sept.webapp.userManagement.logIn;

import au.edu.rmit.sept.webapp.userManagement.logIn.ReturningUser;

public interface ExistingUserRepository {

    ReturningUser findUserByEmail(String email);
}
