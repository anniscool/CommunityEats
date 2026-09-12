package au.edu.rmit.sept.webapp.userManagement.signUp;

public interface UserRepository {
    int insertUser(User user);
    boolean searchUserByEmail(String email);
}