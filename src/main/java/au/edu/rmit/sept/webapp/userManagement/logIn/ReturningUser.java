package au.edu.rmit.sept.webapp.userManagement.logIn;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Getter
@Setter
public class ReturningUser {
    @NotBlank
    @NonNull
    @Email
    private String email;

    @NotBlank
    @NonNull
    private String password;

    @NonNull
    private String userType;

    public ReturningUser(String email, String password, String userType) {
        this.email = email;
        this.password = password;
        this.userType = userType;
    }
}
