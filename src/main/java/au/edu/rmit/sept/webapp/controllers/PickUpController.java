package au.edu.rmit.sept.webapp.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

import java.util.Arrays;

@Controller
public class PickUpController {
    @GetMapping("/pickup")
    public String home(Model model){
        return "pickup/pickup.html";
    }

}
