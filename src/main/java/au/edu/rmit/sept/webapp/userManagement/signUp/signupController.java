package au.edu.rmit.sept.webapp.userManagement.signUp;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class signupController {
    @GetMapping("/signup")
    public String home(Model model){
        model.addAttribute("user", new User());
        return "user/signUp.html";
    }

    @PostMapping("/signup")
    public String submitSignup(@ModelAttribute("user") User user) {
        System.out.println("Received signup: " + user.getFirstName() + " " + user.getLastName() + " (" + user.getEmail() + ") as " + user.getUserType());
        return "user/signUp.html"; //currently doesn't redirect to the login page; just reloads the empty signup page. will fix routing once decided on which page to redirect user to
    }

}
