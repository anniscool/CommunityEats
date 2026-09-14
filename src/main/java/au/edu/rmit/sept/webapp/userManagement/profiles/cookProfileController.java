package au.edu.rmit.sept.webapp.userManagement.logIn;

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

    //TODO: replace with actual login logic once login implemented
    //currently cookProfile page will crash upon click if you don't first signup with a user [email must be johndoe@email.com]
    //this is due to email being hardcoded
    //will replace with login logic
    private String getCurrentUserEmail() {
        return "johndoe@email.com";
    }


    @GetMapping("/cookProfile")
    public String home(Model model){
        User cook = userRepository.findByEmail(getCurrentUserEmail());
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

        User cook = userRepository.findByEmail(getCurrentUserEmail());

        boolean hasError = false;

        if (formCook.getFirstName() == null || formCook.getFirstName().isBlank()) {
            model.addAttribute("firstNameError", "First name is required.");
            hasError = true;
        } else if (formCook.getFirstName() != null && formCook.getFirstName().length() > 255) {
            model.addAttribute("firstNameError", "First name is too long.");
            hasError = true;
        } else if (formCook.getFirstName() != null && !formCook.getFirstName().matches("^[A-Za-z\\-' ]+$")) {
            model.addAttribute("firstNameError", "First name must only contain letters.");
            hasError = true;
        }


        if (formCook.getLastName() == null || formCook.getLastName().isBlank()) {
            model.addAttribute("lastNameError", "Last name is required.");
            hasError = true;
        } else if (formCook.getLastName() != null && formCook.getLastName().length() > 255) {
            model.addAttribute("lastNameError", "Last name is too long.");
            hasError = true;
        } else if (formCook.getLastName() != null && !formCook.getLastName().matches("^[A-Za-z\\-' ]+$")) {
            model.addAttribute("lastNameError", "Last name must only contain letters.");
            hasError = true;
        }

        if (formCook.getBio() != null && formCook.getBio().length() > 300) {
            model.addAttribute("bioError", "Bio must be 300 characters or less.");
            hasError = true;
        }

        if (formCook.getCity() != null && formCook.getCity().length() > 255) {
            model.addAttribute("cityError", "City is too long.");
            hasError = true;
        }

        if (formCook.getPhoneNum() == null || formCook.getPhoneNum().isBlank()) {
            model.addAttribute("phoneNumError", "Phone number is required.");
            hasError = true;
        } else if (formCook.getPhoneNum() == null || !formCook.getPhoneNum().matches("^0[0-9]{9}$")) {
            model.addAttribute("phoneNumError", "Enter a valid 10-digit Australian phone number.");
            hasError = true;
        }

        if (formCook.getStreet() == null || formCook.getStreet().isBlank()) {
            model.addAttribute("streetError", "Street address is required.");
            hasError = true;
        } else if (formCook.getStreet().length() > 255) {
            model.addAttribute("streetError", "Street address is too long.");
            hasError = true;
        }

        if (formCook.getPostcode() == null || !formCook.getPostcode().matches("^[0-9]{4}$")) {
            model.addAttribute("postcodeError", "Enter a valid 4-digit postcode.");
            hasError = true;
        }

        if (formCook.getState() == null || formCook.getState().isBlank()) {
            model.addAttribute("stateError", "State is required.");
            hasError = true;
        } else if (!formCook.getState().matches("^[A-Za-z]{2,3}$")) {
            model.addAttribute("stateError", "Enter a valid state abbreviation (e.g. VIC)");
            hasError = true;
        }

        if (hasError) {
            model.addAttribute("cook", formCook);
            return "user/cookProfile.html";
        }

        cook.setFirstName(formCook.getFirstName().trim());
        cook.setLastName(formCook.getLastName().trim());
        cook.setCity(formCook.getCity());
        cook.setPhoneNum(formCook.getPhoneNum().trim());
        cook.setBio(formCook.getBio());
        cook.setStreet(formCook.getStreet().trim());
        cook.setPostcode(formCook.getPostcode().trim());
        cook.setState(formCook.getState().trim().toUpperCase());

        userRepository.updateCookProfile(cook);

        model.addAttribute("cook", cook);
        return "user/cookProfile.html";
    }

}
