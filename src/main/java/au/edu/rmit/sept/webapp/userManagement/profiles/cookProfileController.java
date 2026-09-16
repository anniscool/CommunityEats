package au.edu.rmit.sept.webapp.userManagement.logIn;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import au.edu.rmit.sept.webapp.userManagement.signUp.User;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import org.springframework.beans.factory.annotation.Autowired;
import au.edu.rmit.sept.webapp.userManagement.signUp.UserRepository;

@Controller
public class cookProfileController {

    @Autowired
    private UserRepository userRepository;


    @GetMapping("/cookProfile")
    public String home(Model model){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User cook = userRepository.findByEmail(email);
        model.addAttribute("cook", cook);
        return "user/cookProfile.html";
//        cook.setFirstName("John");
//        cook.setLastName("Doe");
//        cook.setEmail("johndoe@email.com");
//        cook.setUserType("cook");
//        cook.setPhoneNum("0403899672");
//        cook.setCity("Melbourne");
//        cook.setBio("Delicious home made Italian food, made with love");
//        cook.setCuisines("[\"Italian\"]");
//        cook.setRating(4.8f);
    }

    @PostMapping("/cookProfile")
    public String saveProfile(@ModelAttribute User formCook, Model model) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User cook = userRepository.findByEmail(email);

        boolean hasError = false;

        //checking if first name is null or empty
        if (formCook.getFirstName() == null || formCook.getFirstName().isBlank()) {
            model.addAttribute("firstNameError", "First name is required.");
            hasError = true;
        }

        //checking if first name contains any digits or whitespace
        if (formCook.getFirstName().matches(".*\\d.*") || formCook.getFirstName().matches(".*\\\\s.*")) {
            model.addAttribute("firstNameError", "First name cannot include any digits or whitespace");
            hasError = true;
        }

        //checking if last name is null or empty
        if (formCook.getLastName() == null || formCook.getLastName().isBlank()) {
            model.addAttribute("lastNameError", "Last name is required.");
            hasError = true;
        }

        //checking if last name contains digits or whitespace
        if (formCook.getLastName().matches(".*\\d.*") || formCook.getLastName().matches(".*\\\\s.*")) {
            model.addAttribute("lastNameError", "Last name cannot include any digits or whitespace");
            hasError = true;
        }

        //checking if phone number is null or empty
        if (formCook.getPhoneNum() == null || formCook.getPhoneNum().isBlank()) {
            model.addAttribute("phoneNumError", "Phone number is required.");
            hasError = true;
        }

        //checking that phone number is a 10 digit number
        if (formCook.getPhoneNum() == null || !formCook.getPhoneNum().matches("^0[0-9]{9}$")) {
            model.addAttribute("phoneNumError", "Enter a valid 10-digit Australian phone number.");
            hasError = true;
        }

        if (hasError) {
            model.addAttribute("cook", formCook);
            return "user/cookProfile.html";
        }

        cook.setFirstName(formCook.getFirstName());
        cook.setLastName(formCook.getLastName());
        cook.setCity(formCook.getCity());
        cook.setPhoneNum(formCook.getPhoneNum());
        cook.setBio(formCook.getBio());

        userRepository.updateCookProfile(cook);

        model.addAttribute("cook", cook);
        return "user/cookProfile.html";
    }

}
