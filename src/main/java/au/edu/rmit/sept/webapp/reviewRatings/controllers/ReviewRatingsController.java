package au.edu.rmit.sept.webapp.reviewRatings.controllers;

import au.edu.rmit.sept.webapp.reviewRatings.services.ReviewRatingService;
import au.edu.rmit.sept.webapp.reviewRatings.repositories.ReviewRatingsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReviewRatingsController {
    private ReviewRatingService service;

//    @Autowired
//    private ReviewRatingsRepository reviewRepo;

    @Autowired
    public ReviewRatingsController(ReviewRatingService service) {
        this.service = service;
    }

    //use service here not repo?




}
