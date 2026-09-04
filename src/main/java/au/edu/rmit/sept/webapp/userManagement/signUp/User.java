package au.edu.rmit.sept.webapp.userManagement.signUp;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class User {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String confirmPassword;
    private String userType;
    private String phoneNum;
}