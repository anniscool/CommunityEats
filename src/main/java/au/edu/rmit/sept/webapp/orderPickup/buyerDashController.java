package au.edu.rmit.sept.webapp.orderPickup;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class buyerDashController {
    @GetMapping("/buyerDashboard")
    public String home(Model model){
        return "orderPickup/buyerDashboard.html";
    }
}
