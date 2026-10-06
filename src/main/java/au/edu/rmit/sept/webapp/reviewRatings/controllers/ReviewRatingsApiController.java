package au.edu.rmit.sept.webapp.reviewRatings.controllers;

import au.edu.rmit.sept.webapp.mealListing.internal.Listing;
import au.edu.rmit.sept.webapp.orderPickup.services.BuyerDashService;
import au.edu.rmit.sept.webapp.reviewRatings.models.ReviewRating;
import au.edu.rmit.sept.webapp.userManagement.logIn.ReturningUserRepository;
import au.edu.rmit.sept.webapp.userManagement.signUp.User;
import au.edu.rmit.sept.webapp.userManagement.repositories.ReturningUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
//import au.edu.rmit.sept.webapp.reviewRatings.repositories.*;
import au.edu.rmit.sept.webapp.reviewRatings.services.ReviewRatingService;
import au.edu.rmit.sept.webapp.reviewRatings.repositories.ReviewRatingsRepository;
import org.springframework.web.servlet.ModelAndView;

import javax.swing.text.html.parser.Entity;
import java.net.URI;

@RestController
@RequestMapping("/reviewApi")

public class ReviewRatingsApiController {

    private ReviewRatingService service;

    //change to service
    @Autowired
    private ReturningUserRepository userRepository;

    @Autowired
    private ReviewRatingsRepository reviewRepo;

    @Autowired
    public ReviewRatingsApiController(ReviewRatingService service) {
        this.service = service;
    }

    //use service here not repo?

    @GetMapping("/listings/{id}")
    public ReviewRating getReviewRatingById(@PathVariable("id") int id){
        return service.getReviewRatingById(id);
    }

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

    @PostMapping("/reviewRating/{id}")
    public ResponseEntity<Void> updateRating(@ModelAttribute ReviewRating reviewRating) {
        //get user id
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User buyer = userRepository.findUserByEmail(email);
        int id = reviewRating.getId();
        ReviewRating currReviewRating = getReviewRatingById(id);

        if (buyer.getId() == currReviewRating.getBuyerId()){
            currReviewRating.setReview(reviewRating.getReview());
            currReviewRating.setRating(reviewRating.getRating());
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create("/search"));
        return new ResponseEntity<>(headers, HttpStatus.FOUND);
    }


}
