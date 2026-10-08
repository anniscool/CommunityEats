package au.edu.rmit.sept.webapp.home;

import au.edu.rmit.sept.webapp.reviewRatings.models.ReviewRating;
import au.edu.rmit.sept.webapp.userManagement.services.*;
import au.edu.rmit.sept.webapp.userManagement.repositories.ReturningUserRepository;
import au.edu.rmit.sept.webapp.userManagement.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import au.edu.rmit.sept.webapp.mealListing.services.*;
import au.edu.rmit.sept.webapp.mealListing.repositories.*;
import au.edu.rmit.sept.webapp.mealListing.models.*;
import au.edu.rmit.sept.webapp.reviewRatings.services.*;
import au.edu.rmit.sept.webapp.reviewRatings.models.*;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class homeController {
    @Autowired
    private listingService listingService;

    @Autowired
    private ReviewRatingService reviewRatingService;

    @Autowired
    private ReturningUserRepository returningUserRepository;

    @Autowired
    private ObjectMapper mapper;

    @GetMapping("/")
    //extension task 2: personalised recommendations
    public String home(Model model){
        //get that buyer's orders. if no orders -> get all listings and display
        //if YES orders, then get the cuisine type of those orders and show on carousel
        //alternative to carousel is to make a separate view
        //grab from database separately using another repo method -> all pages link to search.html

        //carousel refs:
        //https://stackoverflow.com/questions/20007610/bootstrap-carousel-multiple-frames-at-once

        //check if user is logged in
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        //if user is logged in, get details. check if user is buyer. if yes, get relevant data
        if (authentication != null && authentication.isAuthenticated()) {
            String email = authentication.getName();

            //System.out.println("email is " + email);
            if (email != null && !email.equals("") && !email.equals("anonymousUser")) {
                User user = returningUserRepository.findUserByEmail(email);

                if (user != null && user.getUserType().equals("buyer")) {

                    List<ReviewRating> allReviews = reviewRatingService.getAllReviewRatings();
                    Map<Integer, List<ReviewRating>> reviews = allReviews.stream().collect(Collectors.groupingBy(ReviewRating::getListingId));

                    //convert object to json so javascript can parse later
                    Map<Integer, String> reviewsJSON = reviews.entrySet().stream().collect(Collectors.toMap(
                            Map.Entry::getKey,
                            entry -> {
                                try {
                                    return mapper.writeValueAsString(entry.getValue());

                                } catch (Exception e) {
                                    throw new RuntimeException(e);
                                }
                            }
                    ));
                    model.addAttribute("reviews", reviewsJSON);

                    SearchFilterSort dummy = new SearchFilterSort();
                    model.addAttribute("averageCookRatings", reviewRatingService.getAllCookAverageRatings());
                    model.addAttribute("averageMealListings", reviewRatingService.getAllMealListingAverageRatings());
                    //model.addAttribute("recommendedListings", listingService.getListingsAndCooks(dummy));

                    //TODO: implement this and delete getListingsAndCooks
                    model.addAttribute("recommendedListings", listingService.getRecommendedListings(user.getId()));
                }
            }
        }

        return "index.html";
    }

}

