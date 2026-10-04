package au.edu.rmit.sept.webapp.admin.controllers;

import au.edu.rmit.sept.webapp.admin.repositories.AdminRepository;
import au.edu.rmit.sept.webapp.userManagement.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import au.edu.rmit.sept.webapp.mealListing.internal.ListingWithCook;
import au.edu.rmit.sept.webapp.mealListing.internal.SearchFilterSort;
import au.edu.rmit.sept.webapp.mealListing.internal.listingRepository;
import java.util.Optional;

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

    //delete an inappropriate meal listing + strike the cook who posted it
    @PostMapping("/admin/listing/delete/{id}")
    public String deleteListing(@PathVariable int id) {

        //look up the author by listing idn before deleitng
        Optional<Integer> cookId = listingRepository.getCookIdByListingId(id);

        listingRepository.deleteByListingId(id);

        cookId.ifPresent(cook -> adminRepository.addStrike(cook));

        return "redirect:/adminDashboard";
    }

    @PostMapping("/admin/user/delete/{id}")
    public String deleteUser(@PathVariable int id) {
        adminRepository.deleteUser(id);
        return "redirect:/adminDashboard";
    }

    //manually give a user a strike
    @PostMapping("/admin/user/strike/{id}")
    public String strikeUser(@PathVariable int id) {

        //giving admin a strike
        adminRepository.addStrike(id);

        System.out.println("Strike added to id: " + id);

        //getting user strikes
        int strikes = adminRepository.getStrikes(id);

        System.out.println("Number of strikes: " + strikes);

        //if the user hits 3 strikes then they should be deactivated
        if (strikes == 3) {
            adminRepository.deleteUser(id);
        }
        return "redirect:/adminDashboard";
    }

}
