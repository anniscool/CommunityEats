package au.edu.rmit.sept.webapp.admin.controllers;

import au.edu.rmit.sept.webapp.admin.repositories.AdminRepository;
import au.edu.rmit.sept.webapp.userManagement.signUp.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import au.edu.rmit.sept.webapp.mealListing.internal.ListingWithCook;
import au.edu.rmit.sept.webapp.mealListing.internal.SearchFilterSort;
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

        List<ListingWithCook> listings = listingRepository.getListingsAndCooks(new SearchFilterSort());

        model.addAttribute("users", users);

        model.addAttribute("listings", listings);

        return "admin/adminDashboard.html";
    }

    //delete an inappropriate meal listing
    @PostMapping("/admin/listing/delete/{id}")
    public String deleteListing(@PathVariable int id) {
        listingRepository.deleteByListingId(id);
        return "redirect:/adminDashboard";
    }

    @PostMapping("/admin/user/delete/{id}")
    public String deleteUser(@PathVariable int id) {
        adminRepository.deleteUser(id);
        return "redirect:/adminDashboard";
    }
}
