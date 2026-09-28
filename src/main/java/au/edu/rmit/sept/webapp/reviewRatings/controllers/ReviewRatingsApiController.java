package au.edu.rmit.sept.webapp.reviewRatings.controllers;

import au.edu.rmit.sept.webapp.orderPickup.services.BuyerDashService;
import au.edu.rmit.sept.webapp.userManagement.logIn.ReturningUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
//import au.edu.rmit.sept.webapp.reviewRatings.repositories.*;
import au.edu.rmit.sept.webapp.reviewRatings.services.ReviewRatingService;
import au.edu.rmit.sept.webapp.reviewRatings.repositories.ReviewRatingsRepository;
import org.springframework.web.servlet.ModelAndView;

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


    // delete the review
    @PostMapping("/delete/review/{id}")
    public ModelAndView deleteReview(@PathVariable int id) {
        service.deleteReviewById(id);

        // TODO: change as necessary - idk where to route to
        return new ModelAndView("/buyerDashboard");
    }

    // delete the rating
        // means the entire object gets deleted
    @PostMapping("/delete/rating/{id}")
    public ModelAndView deleteRating(@PathVariable int id) {
        service.deleteRatingById(id);

        // TODO: change as necessary - idk where to route to
        return new ModelAndView("/buyerDashboard");
    }


}
