package au.edu.rmit.sept.webapp.userManagement.models;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import org.springframework.security.core.userdetails.UserDetails;

@Getter
@Setter
public class ReturningUser {
    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String password;

    private String userType;

    public ReturningUser(String email, String password, String userType) {
        this.email = email;
        this.password = password;
        this.userType = userType;
    }
}
