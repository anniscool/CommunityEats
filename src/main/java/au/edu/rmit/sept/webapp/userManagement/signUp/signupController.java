package au.edu.rmit.sept.webapp.userManagement.signUp;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class signupController {
    @GetMapping("/signup")
    public String home(Model model){
        return "user/signUp.html";
    }

}
