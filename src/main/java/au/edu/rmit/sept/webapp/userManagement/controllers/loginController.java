package au.edu.rmit.sept.webapp.userManagement.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class loginController {
    @GetMapping("/login")
    public String home(Model model){
        return "user/logIn.html";
    }

}
