package au.edu.rmit.sept.webapp.mealListing.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class listingController {

    //routes cooks to their profile page which has their listings

    //routes cooks to 'create meal listing' page
    @GetMapping("/listing")
    public String home(Model model){

        return "mealListing/listing.html";
    }

    @GetMapping("/listing/success")
    public String status(Model model){
        return "mealListing/postStatus/success.html";
    }

    @GetMapping("/cooklisting")
    public String listings(Model model){
        return "mealListing/cookListings.html";
    }

    //routes buyers to the search page containing listings
    @GetMapping("/search")
    public String search(Model model) {
        return "mealListing/search.html";
    }

    //route buyers to specific meal listing

}