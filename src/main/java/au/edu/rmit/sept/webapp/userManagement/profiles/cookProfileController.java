package au.edu.rmit.sept.webapp.userManagement.logIn;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class cookProfileController {
    @GetMapping("/cookProfile")
    public String home(Model model){
        return "user/cookProfile.html";
    }

}
