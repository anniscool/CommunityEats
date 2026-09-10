package au.edu.rmit.sept.webapp.userManagement.logIn;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import au.edu.rmit.sept.webapp.userManagement.signUp.User;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class cookProfileController {
    @GetMapping("/cookProfile")
    public String home(Model model){

        //TODO: replace wiht actual logged in logic/data once login functionaity built
        User cook = new User();

        cook.setFirstName("John");
        cook.setLastName("Doe");
        cook.setEmail("johndoe@email.com");
        cook.setUserType("cook");
        cook.setPhoneNum("0403899672");
        cook.setCity("Melbourne");
        cook.setBio("Delicious home made Italian food, made with love");
        cook.setCuisines("[\"Italian\"]");
        cook.setRating(4.8f);

        model.addAttribute("cook", cook);
        return "user/cookProfile.html";
    }

    @PostMapping("/cookProfile")
    public String saveProfile(@ModelAttribute User cook, Model model) {
        //TODO: need to create proper function here to properly persist 'cook'
        //as of now, submitted form data just gets recieved and re-rendered. nothing saved yet
        model.addAttribute("cook", cook);
        return "user/cookProfile.html";
    }

}
