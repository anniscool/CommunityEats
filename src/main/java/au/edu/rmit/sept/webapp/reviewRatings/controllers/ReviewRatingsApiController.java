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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.swing.text.html.parser.Entity;
import java.net.URI;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import static java.lang.Integer.parseInt;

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
    public ResponseEntity<Void> deleteReview(@PathVariable int id) {

        // get the rating to be deleted
        ReviewRating reviewRating = service.getReviewRatingById(id);

        // check if it exists
        if (reviewRating == null) {
            HttpHeaders headers = new HttpHeaders();
            headers.setLocation(URI.create("/buyerDashboard"));
            return new ResponseEntity<>(headers, HttpStatus.FOUND);
            //return new ModelAndView("/buyerDashboard");
        }

        // make sure that it's been posted within the last week
        LocalDate today = LocalDate.now();
        if (reviewRating.getDatePosted().plusWeeks(1).isBefore(today)) {
            HttpHeaders headers = new HttpHeaders();
            headers.setLocation(URI.create("/buyerDashboard"));
            return new ResponseEntity<>(headers, HttpStatus.FOUND);
            //return new ModelAndView("/buyerDashboard");
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findUserByEmail(email);

        // make sure that only the buyer who posted it, or an admin is deleting it
        if ((user.getUserType().equals("buyer") && user.getId() != reviewRating.getBuyerId())
                || user.getUserType().equals("cook")) {
            HttpHeaders headers = new HttpHeaders();
            headers.setLocation(URI.create("/buyerDashboard"));
            return new ResponseEntity<>(headers, HttpStatus.FOUND);
            //return new ModelAndView("/");
        }

        // delete the review text BUT keep the rating
        service.deleteReviewById(id);

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create("/buyerDashboard"));
        return new ResponseEntity<>(headers, HttpStatus.FOUND);
        //return new ModelAndView("/buyerDashboard");
    }

    // delete the rating
        // means the entire object gets deleted
    @PostMapping("/delete/rating/{id}")
    public ResponseEntity<Void> deleteRating(@PathVariable int id, RedirectAttributes redirectAttributes) {

        // get the rating to be deleted
        ReviewRating reviewRating = service.getReviewRatingById(id);

        // check if it exists
        if (reviewRating == null) {
            HttpHeaders headers = new HttpHeaders();
            headers.setLocation(URI.create("/buyerDashboard"));
            return new ResponseEntity<>(headers, HttpStatus.FOUND);
        }

        // make sure that it's been posted within the last week
        LocalDate today = LocalDate.now();
        if (reviewRating.getDatePosted().plusWeeks(1).isBefore(today)) {
            HttpHeaders headers = new HttpHeaders();
            headers.setLocation(URI.create("/buyerDashboard/fail"));
            return new ResponseEntity<>(headers, HttpStatus.FOUND);
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findUserByEmail(email);

        // make sure that only the buyer who posted it, or an admin is deleting it
        if ((user.getUserType().equals("buyer") && user.getId() != reviewRating.getBuyerId())
                || user.getUserType().equals("cook")) {
            HttpHeaders headers = new HttpHeaders();
            headers.setLocation(URI.create("/buyerDashboard"));
            return new ResponseEntity<>(headers, HttpStatus.FOUND);
        }

        // delete the entire review rating object
        service.deleteRatingById(id);

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create("/buyerDashboard"));
        return new ResponseEntity<>(headers, HttpStatus.FOUND);
    }

    @PostMapping("/reviewRating/{id}")
    public ResponseEntity<Void> updateRating(@PathVariable int id,
                                             @RequestParam("review") String review,
                                             @RequestParam("rating") String rating) {
        //get user id
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User buyer = userRepository.findUserByEmail(email);
        ReviewRating currReviewRating = getReviewRatingById(id);
        //System.out.println("id: " + id);
        //System.out.println("Review: " + review);
        //System.out.println("CURR REVIEW: " + currReviewRating);

        //parse rating
        int newRating = parseInt(rating);

        if (buyer.getId() == currReviewRating.getBuyerId()){
            if (!review.isEmpty()){
                currReviewRating.setReview(review);
                service.updateReviewRating(currReviewRating);
            } else {
                currReviewRating.setReview("");
                service.updateReviewRating(currReviewRating);
            }
            if (newRating > 0 && newRating <= 5){
                currReviewRating.setRating(newRating);
                service.updateReviewRating(currReviewRating);
            }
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
