package au.edu.rmit.sept.webapp.userManagement.signUp;

public interface UserRepository {
    int insertUser(User user);
    User findByEmail(String email);
    int updateCookProfile(User user);
}