package au.edu.rmit.sept.webapp.home;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class aboutUsController {
    @GetMapping("/aboutUs")
    public String home(Model model){
        return "aboutUs.html";
    }

}
