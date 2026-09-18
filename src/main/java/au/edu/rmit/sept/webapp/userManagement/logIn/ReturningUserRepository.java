package au.edu.rmit.sept.webapp.userManagement.logIn;

import au.edu.rmit.sept.webapp.userManagement.signUp.User;

public interface ReturningUserRepository {

    User findUserByEmail(String email);

    int updateBuyerProfile (User buyer);

    int updateCuisineSpeciality(User buyer);
}
