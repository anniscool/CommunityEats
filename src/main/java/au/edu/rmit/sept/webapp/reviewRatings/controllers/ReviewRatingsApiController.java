package au.edu.rmit.sept.webapp.reviewRatings.controllers;

import au.edu.rmit.sept.webapp.mealListing.models.Listing;
import au.edu.rmit.sept.webapp.orderPickup.services.BuyerDashService;
import au.edu.rmit.sept.webapp.reviewRatings.models.ReviewRating;
import au.edu.rmit.sept.webapp.userManagement.models.User;
import au.edu.rmit.sept.webapp.userManagement.repositories.ReturningUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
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
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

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

    //fetch all reviews
    @GetMapping("reviewRating")
    public List<ReviewRating> getAllReviewRatings(){
        return service.getAllReviewRatings();
    }

    @GetMapping("/reviewRating/{id}")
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
    public ResponseEntity<Void> updateRating(@PathVariable int id,
                                             @RequestParam("review") String review,
                                             @RequestParam("rating") int rating) {
        //get user id
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User buyer = userRepository.findUserByEmail(email);
        ReviewRating currReviewRating = getReviewRatingById(id);
        //System.out.println("id: " + id);
        //System.out.println("Review: " + review);
        //System.out.println("CURR REVIEW: " + currReviewRating);

        if (buyer.getId() == currReviewRating.getBuyerId()){
            currReviewRating.setReview(review);
            currReviewRating.setRating(rating);
            service.updateReviewRating(currReviewRating);
            service.updateReviewRating(currReviewRating);
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create("/buyerDashboard"));
        return new ResponseEntity<>(headers, HttpStatus.FOUND);
    }

    //if there is a review for an order item and listing
    @GetMapping("/reviewRating/{orderId}/{listingId}")
    public ReviewRating getReviewByOrderIdAndListingId(@PathVariable long orderId, @PathVariable long listingId){
        return service.getReviewByOrderIdAndListingId(orderId, listingId);
    }
    // create a new review and rating
    @PostMapping("/reviewRating")
    public ModelAndView createReviewRating(
            @RequestParam long orderItemId,
            @RequestParam double rating,
            @RequestParam(required = false) String review,
            Authentication authentication) {

        // get logged-in user
        if (authentication == null ||
                !authentication.isAuthenticated() ||
                authentication instanceof
                        org.springframework.security.authentication.AnonymousAuthenticationToken) {
            return new ModelAndView("redirect:/login");
        }

        String email = authentication.getName();
        User buyer = userRepository.findUserByEmail(email);

        if (buyer == null) {
            return new ModelAndView("redirect:/login");
        }

        // create review through service
        service.createReviewRating(
                buyer.getId(),
                orderItemId,
                rating,
                review
        );

        return new ModelAndView("redirect:/buyerDashboard");
    }
}
