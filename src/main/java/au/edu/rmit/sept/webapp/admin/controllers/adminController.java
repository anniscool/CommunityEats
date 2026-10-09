package au.edu.rmit.sept.webapp.admin.controllers;


import au.edu.rmit.sept.webapp.reviewRatings.models.ReviewRating;
import au.edu.rmit.sept.webapp.reviewRatings.repositories.ReviewRatingsRepository;
import au.edu.rmit.sept.webapp.reviewRatings.services.ReviewRatingService;
import au.edu.rmit.sept.webapp.userManagement.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import au.edu.rmit.sept.webapp.mealListing.models.ListingWithCook;
import au.edu.rmit.sept.webapp.mealListing.models.SearchFilterSort;
import au.edu.rmit.sept.webapp.mealListing.repositories.listingRepository;
import java.util.Optional;

import au.edu.rmit.sept.webapp.admin.services.AdminService;


@Controller
public class adminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private listingRepository listingRepository;

    @Autowired
    private ReviewRatingsRepository reviewRatingsRepository;

    @Autowired
    private ReviewRatingService reviewRatingService;


    @GetMapping("/adminDashboard")
    public String home(Model model){

        List<User> users = adminService.findAllUsers();

        List<ListingWithCook> listings = listingRepository.getListingsAndCooks(new SearchFilterSort());

        List<ReviewRating> reviews = reviewRatingService.getAllReviewRatings();

        model.addAttribute("users", users);

        model.addAttribute("listings", listings);

        model.addAttribute("reviews", reviews);

        return "admin/adminDashboard.html";
    }

    //delete an inappropriate meal listing + strike the cook who posted it
    @PostMapping("/admin/listing/delete/{id}")
    public String deleteListing(@PathVariable int id) {

        //look up the author by listing idn before deleitng
        Optional<Integer> cookId = listingRepository.getCookIdByListingId(id);

        listingRepository.deleteByListingId(id);

        cookId.ifPresent(cook -> adminService.addStrike(cook));

        return "redirect:/adminDashboard";
    }

    @PostMapping("/admin/user/delete/{id}")
    public String deleteUser(@PathVariable int id) {
        adminService.deleteUser(id);
        return "redirect:/adminDashboard";
    }

    //manually give a user a strike
    @PostMapping("/admin/user/strike/{id}")
    public String strikeUser(@PathVariable int id) {

        //giving admin a strike
        adminService.addStrike(id);

        System.out.println("Strike added to id: " + id);

        //getting user strikes
        int strikes = adminService.getStrikes(id);

        System.out.println("Number of strikes: " + strikes);

        //if the user hits 3 strikes then they should be deactivated
        if (strikes == 3) {
            adminService.deleteUser(id);
        }
        return "redirect:/adminDashboard";
    }

    @PostMapping("/admin/review/delete/{id}")
    public String deleteReview(@PathVariable int id) {
        reviewRatingsRepository.deleteReviewById(id);
        return "redirect:/adminDashboard";
    }

}
