package au.edu.rmit.sept.webapp.mealListing.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class listingController {
    @GetMapping("/listing")
    public String home(Model model){
        return "mealListing/listing.html";
    }

}