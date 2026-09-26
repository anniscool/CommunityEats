package au.edu.rmit.sept.webapp.reviewRatings.controllers;

import au.edu.rmit.sept.webapp.orderPickup.services.BuyerDashService;
import au.edu.rmit.sept.webapp.userManagement.logIn.ReturningUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
//import au.edu.rmit.sept.webapp.reviewRatings.repositories.*;
import au.edu.rmit.sept.webapp.reviewRatings.services.ReviewRatingService;
import au.edu.rmit.sept.webapp.reviewRatings.repositories.ReviewRatingsRepository;

@RestController
@RequestMapping("/reviewApi") //needs to have different name than the mealListing api

public class ReviewRatingsApiController {

    private ReviewRatingService service;

    @Autowired
    private ReviewRatingsRepository reviewRepo;

    @Autowired
    public ReviewRatingsApiController(ReviewRatingService service) {
        this.service = service;
    }

    //use service here not repo?


}
