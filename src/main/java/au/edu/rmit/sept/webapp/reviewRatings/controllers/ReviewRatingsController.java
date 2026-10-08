package au.edu.rmit.sept.webapp.reviewRatings.controllers;

import au.edu.rmit.sept.webapp.mealListing.services.listingService;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderItem;
import au.edu.rmit.sept.webapp.orderPickup.services.BuyerDashService;
import au.edu.rmit.sept.webapp.reviewRatings.services.ReviewRatingService;
import au.edu.rmit.sept.webapp.reviewRatings.repositories.ReviewRatingsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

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

    @Autowired
    BuyerDashService buyerDashService;

    @Autowired
    listingService ListingService;

    //inject data into the modal
    @GetMapping("/reviews/order/{orderItemId}")
    public String reviewOrderModal(@PathVariable int orderItemId, Model model){
        //look up the order item data
        OrderItem orderItem = buyerDashService.getOrderItemById(orderItemId);
        System.out.println("finding order item: " + orderItem);
        //Optional<Integer> cookId = ListingService.getCookIdByListingId(orderItem.getListingID());

        //look up listing item
        model.addAttribute("prevOrderItem", 1);
        //model.addAttribute("cookId", cookId);
        return "fragments/reviewRatingModal :: reviewRatingModal";
    }


}
