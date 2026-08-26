package au.edu.rmit.sept.webapp.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

import java.util.Arrays;

@Controller
public class MealController {
    @GetMapping("/listing")
    public String home(Model model){
        return "mealListing/listing.html";
    }

}
