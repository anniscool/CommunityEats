package au.edu.rmit.sept.webapp.admin.controllers;

import au.edu.rmit.sept.webapp.admin.repositories.AdminRepository;
import au.edu.rmit.sept.webapp.userManagement.signUp.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import au.edu.rmit.sept.webapp.mealListing.internal.Listing;
import au.edu.rmit.sept.webapp.mealListing.internal.listingRepository;

@Controller
public class adminController {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private listingRepository listingRepository;


    @GetMapping("/adminDashboard")
    public String home(Model model){

        List<User> users = adminRepository.findAllUsers();

        List<Listing> listings = listingRepository.getAllListings();

        model.addAttribute("users", users);

        model.addAttribute("listings", listings);

        return "admin/adminDashboard.html";
    }
}
