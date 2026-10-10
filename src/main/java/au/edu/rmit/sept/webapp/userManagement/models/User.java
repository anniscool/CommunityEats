package au.edu.rmit.sept.webapp.userManagement.models;

import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.*; //imports the validation rules

import java.util.List;

@Getter
@Setter
public class User {

    // idk whether i need an annotation
    private int id;

    @NotBlank(message = "First name is required.")
    private String firstName;

    @NotBlank(message = "Last name is required.")
    private String lastName;

    @NotBlank(message = "Email is required.")
    @Pattern(regexp = "^$|^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.com$", message = "Must be a valid email.")
    private String email;

    @NotBlank(message = "Password is required.")
    @Size(min = 8, message = "Password must be at least 8 characters.")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[A-Z])(?=.*[^A-Za-z0-9]).*$", message = "Password must contain an uppercase letter, a number, and a special character.")
    private String password;


    @NotBlank(message = "Please confirm your password.")
    private String confirmPassword;

    @NotBlank(message = "Please select an account type.")
    private String userType;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^(?=(?:\\D*\\d){8,10}\\D*$)[0-9 ]+$", message = "Enter a valid phone number (8-10 digits).")
    private String phoneNum;

    //fields for cook profile begin here:
    @Size(max = 300, message = "Bio must be 300 characters or less.")
    private String bio;

    private String city;

    //private String instagramHandle; --could maybe implement this as sprint 2?

    //changing to string so that a user can have multiple cuisine tags
    private List<String> cuisines;

    private float rating;

    private int strikes;

    private String street;

    @Pattern(regexp = "^$|^[0-9]{4}$", message = "Enter a valid 4 digit postcode.")
    private String postcode;

    private String state;

    @AssertTrue(message = "You must agree to terms of service and privacy policy.")
    private boolean agreeTerms;

}