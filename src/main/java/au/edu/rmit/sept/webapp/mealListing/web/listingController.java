package au.edu.rmit.sept.webapp.mealListing.web;

import au.edu.rmit.sept.webapp.mealListing.internal.Listing;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class listingController {
    @GetMapping("/listing")
    public String home(Model model){
        Listing listing = new Listing();
        model.addAttribute("listing", listing);

        return "mealListing/listing.html";
    }

    @GetMapping("listing/success")
    public String success(){
        return "mealListing/success.html";
    }


}