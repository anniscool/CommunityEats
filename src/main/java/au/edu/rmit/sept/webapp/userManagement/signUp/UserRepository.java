package au.edu.rmit.sept.webapp.userManagement.signUp;

public interface UserRepository {
    int insertUser(User user);

    boolean searchUserByEmail(String email);

    User findByEmail(String email);

    User findById(int id);

    String updateCookProfile(User user);

}