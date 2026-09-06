package au.edu.rmit.sept.webapp.userManagement.profiles;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class buyerProfileController {
    @GetMapping("/buyerProfile")
    public String home(Model model){
        return "user/buyerProfile.html";
    }
}
