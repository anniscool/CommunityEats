package au.edu.rmit.sept.webapp.reviewRatings.controllers;

import au.edu.rmit.sept.webapp.reviewRatings.repositories.ReviewRatingsRepository;
import au.edu.rmit.sept.webapp.reviewRatings.services.ReviewRatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class ReviewRatingsController {
    private ReviewRatingService service;

    @Autowired
    private ReviewRatingsRepository reviewRepo;

    @Autowired
    public ReviewRatingsController(ReviewRatingService service) {
        this.service = service;
    }

    //use service here not repo?
}
