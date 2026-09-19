package au.edu.rmit.sept.webapp.mealListing.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import au.edu.rmit.sept.webapp.mealListing.internal.listingRepository;
import au.edu.rmit.sept.webapp.mealListing.internal.SearchFilterSort;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.ArrayList;
import java.util.List;


@Controller
public class listingController {
    @Autowired
    private listingRepository listingRepository;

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
        //TODO: change in the future int, but since we just have one cook we use 1
        model.addAttribute("cookMealListings", listingRepository.getListingsByCookId(1));
        return "mealListing/cookListings.html";
    }

    //routes buyers to the search page containing listings
    @GetMapping("/search")
    public String search(Model model, @ModelAttribute("userSearch") SearchFilterSort userSearch) {

        //this is the data the user submits
        model.addAttribute("userSearch", userSearch);

        //search data returns here and is used to populate listings
        model.addAttribute("allMealListings", listingRepository.getListingsAndCooks(userSearch));
        model.addAttribute("listingSuburbs", listingRepository.getListingSuburbs());
        return "mealListing/search.html";
    }

}