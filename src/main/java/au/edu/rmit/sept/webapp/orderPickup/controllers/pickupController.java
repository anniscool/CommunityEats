package au.edu.rmit.sept.webapp.orderPickup.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class pickupController {
    @GetMapping("/pickup")
    public String home(Model model){
        return "orderPickup/pickup.html";
    }

}
