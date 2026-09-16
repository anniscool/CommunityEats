package au.edu.rmit.sept.webapp.userManagement.profiles;

import au.edu.rmit.sept.webapp.userManagement.logIn.ReturningUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import au.edu.rmit.sept.webapp.userManagement.signUp.User;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class buyerProfileController {

    @Autowired
    private ReturningUserRepository returningUserRepository;

    @GetMapping("/buyerProfile")
    public String home(Model model){
        //retrieving the email of the current logged in user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User buyer = returningUserRepository.findUserByEmail(email);
        model.addAttribute("buyer", buyer);
        return "user/buyerProfile.html";
    }

    @PostMapping("/buyerProfile")
    public String updateProfile(@ModelAttribute User user, Model model) {
        //retrieving the email of the current logged in user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User buyer = returningUserRepository.findUserByEmail(email);

        boolean error = false;

        //checking if first name is blank or empty
        if (user.getFirstName() == null || user.getFirstName().isBlank()) {
            model.addAttribute("firstNameBlankError", "First name is a required field");
            error = true;
        }

        //checking if first name contains any digits or whitespace
        if (user.getFirstName().matches(".*\\d.*") || user.getFirstName().matches(".*\\\\s.*")) {
            model.addAttribute("firstNameInvalidError", "First name cannot include any digits or whitespace");
            error = true;
        }

        //checking if last name is blank or empty
        if (user.getLastName() == null || user.getLastName().isBlank()) {
            model.addAttribute("lastNameBlankError", "Last name is a required field");
            error = true;
        }

        //checking if last name contains any digits or whitespace
        if (user.getLastName().matches(".*\\d.*") || user.getLastName().matches(".*\\\\s.*")) {
            model.addAttribute("lastNameInvalidError", "Last name cannot include any digits or whitespace");
            error = true;
        }

        //checking if email is blank or empty
        if (user.getEmail() == null || user.getEmail().isBlank()) {
            model.addAttribute("emailBlankError", "Email is a required field");
            error = true;
        }

        //checking if email does not include '@' symbol
        if (!user.getEmail().contains("@") || !user.getEmail().contains(".")) {
            model.addAttribute("emailInvalidError", "Email needs to include '@' and '.'.");
            error = true;
        }

        //checking if phone number is blank
        if (user.getPhoneNum() == null || user.getPhoneNum().isBlank()) {
            model.addAttribute("phoneNumBlankError", "Phone number is a required field");
            error = true;
        }

        //checking if phone number is all digits, number is 10 digits in length and does not include any white spaces
        if (!user.getPhoneNum().matches(".*\\d.*") || !user.getPhoneNum().matches("\\d{10}") || user.getPhoneNum().matches(".*\\s.*")) {
            model.addAttribute("phoneNumInvalidError", "Phone number must only include digits, must be 10 digits in length and cannot include white spaces");
            error = true;
        }

        if (error) {
            model.addAttribute("buyer", user);
            return "user/buyerProfile.html";
        }

        buyer.setFirstName(user.getFirstName());
        buyer.setLastName(user.getLastName());
        buyer.setPhoneNum(user.getPhoneNum());

        returningUserRepository.updateBuyerProfile(buyer);

        model.addAttribute("buyer", buyer);
        return "user/buyerProfile.html";
    }
}
