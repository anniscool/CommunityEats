package au.edu.rmit.sept.webapp.userManagement.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;

import au.edu.rmit.sept.webapp.userManagement.services.UserService;
import au.edu.rmit.sept.webapp.userManagement.models.User;

@Controller
public class signupController {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;


    //when /signup is visited,
    @GetMapping("/signup")
    public String home(Model model){
        model.addAttribute("user", new User());     //creates a blank User object and attatches it to page
        return "user/signUp.html";              //upon visiting /signup, the empty signup form is shown
    }

    @PostMapping("/signup")     //runs when user hits 'submit', ie a POST request
    public String submitSignup(@Valid @ModelAttribute("user") User user, BindingResult result) {

        if (!user.getPassword().equals(user.getConfirmPassword())) {
            result.rejectValue("confirmPassword", "error.user", "Passwords do not match.");
        }

        if ("cook".equals(user.getUserType())) {
            if (user.getStreet() == null || user.getStreet().isBlank()) {
                result.rejectValue("street", "error.user", "Street address is required for cooks.");
            }
            if (user.getPostcode() == null || user.getPostcode().isBlank()) {
                result.rejectValue("postcode", "error.user", "Postcode is required for cooks.");
            }
            if (user.getState() == null || user.getState().isBlank()) {
                result.rejectValue("state", "error.user", "State is required for cooks.");
            }
        }

        if (userService.emailExists(user.getEmail())) {
            result.rejectValue("email", "error.user", "An account with this email already exists.");
        }

        if (result.hasErrors()) {
            return "user/signUp.html";
        }

        user.setPassword(passwordEncoder.encode(user.getPassword())); //hashes password before saving to db

        userService.registerUser(user);

        return "redirect:/login";
    }

}
