package au.edu.rmit.sept.webapp.userManagement.controllers;

import au.edu.rmit.sept.webapp.userManagement.repositories.ReturningUserRepository;
import au.edu.rmit.sept.webapp.userManagement.services.ReturningUserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import au.edu.rmit.sept.webapp.userManagement.models.User;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class buyerProfileController {

    @Autowired
    private ReturningUserRepository returningUserRepository;

    @Autowired
    private ReturningUserService returningUserService;

    @GetMapping("/buyerProfile")
    public String home(Model model){
        //retrieving the email of the current logged in user
        //These next 2 lines are needed to get the information based on the logged in user
        //checks for which users have been authenticated
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        //gets the username or in our case the email of that user
        String email = authentication.getName();
        //use that email and pass it to a query in ur repository that will retrieve all the information of that user
        User buyer = returningUserService.findByEmail(email);
        model.addAttribute("buyer", buyer);
        return "user/buyerProfile.html";
    }

    @PostMapping("/buyerProfile")
    public String updateProfile(@ModelAttribute User user, Model model) {
        //retrieving the email of the current logged in user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User buyer = returningUserService.findByEmail(email);

        boolean error = false;

        //checking if first name is blank or empty
        if (user.getFirstName() == null || user.getFirstName().isBlank()) {
            model.addAttribute("firstNameError", "First name is a required field");
            error = true;
        }

        //checking if first name contains any digits or whitespace
        if (user.getFirstName().matches(".*\\d.*") || user.getFirstName().matches(".*\\s.*")) {
            model.addAttribute("firstNameError", "First name cannot include any digits or whitespace");
            error = true;
        }

        //checking if last name is blank or empty
        if (user.getLastName() == null || user.getLastName().isBlank()) {
            model.addAttribute("lastNameError", "Last name is a required field");
            error = true;
        }

        //checking if last name contains any digits or whitespace
        if (user.getLastName().matches(".*\\d.*") || user.getLastName().matches(".*\\s.*")) {
            model.addAttribute("lastNameError", "Last name cannot include any digits or whitespace");
            error = true;
        }

        //checking if phone number is blank
        if (user.getPhoneNum() == null || user.getPhoneNum().isBlank()) {
            model.addAttribute("phoneNumError", "Phone number is a required field");
            error = true;
        }

        //checking if phone number is all digits, number is 10 digits in length and does not include any white spaces
        if (!user.getPhoneNum().matches(".*\\d.*") || !user.getPhoneNum().matches("\\d{10}") || user.getPhoneNum().matches(".*\\s.*")) {
            model.addAttribute("phoneNumError", "Phone number must only include digits, must be 10 digits in length and cannot include white spaces");
            error = true;
        }

        if (error) {
            model.addAttribute("buyer", user);
            return "user/buyerProfile.html";
        }

        buyer.setFirstName(user.getFirstName());
        buyer.setLastName(user.getLastName());
        buyer.setPhoneNum(user.getPhoneNum());

        returningUserService.updateProfile(buyer);

        model.addAttribute("buyer", buyer);
        return "user/buyerProfile.html";
    }

    @PostMapping("buyerProfile/deactivate/{id}")
    public String deactivateUser(@PathVariable int id, HttpServletRequest request) throws ServletException {
        //checks for which users have been authenticated
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        //gets the username or in our case the email of that user
        String email = authentication.getName();
        //use that email and pass it to a query in ur repository that will retrieve all the information of that user
        User buyer = returningUserService.findByEmail(email);

        returningUserService.deleteUser(buyer.getId());

        SecurityContextHolder.clearContext();

        request.getSession().invalidate();

        return "redirect:/login?logout";
    }
}
