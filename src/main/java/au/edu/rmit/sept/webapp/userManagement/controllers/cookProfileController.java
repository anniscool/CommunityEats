package au.edu.rmit.sept.webapp.userManagement.controllers;

import au.edu.rmit.sept.webapp.mealListing.models.Listing;
import au.edu.rmit.sept.webapp.mealListing.repositories.listingRepository;
import au.edu.rmit.sept.webapp.reviewRatings.models.ReviewRating;
import au.edu.rmit.sept.webapp.reviewRatings.services.ReviewRatingService;
import au.edu.rmit.sept.webapp.orderPickup.services.CookDashboardService;

import au.edu.rmit.sept.webapp.userManagement.repositories.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.beans.factory.annotation.Autowired;
import au.edu.rmit.sept.webapp.userManagement.models.User;
import au.edu.rmit.sept.webapp.userManagement.services.UserService;
import au.edu.rmit.sept.webapp.admin.services.AdminService;

import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

@Controller
public class cookProfileController {

    @Autowired
    private UserService userService;

    @Autowired
    private AdminService adminService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private listingRepository listingRepository;

    @Autowired
    private ReviewRatingService reviewRatingService;

    @Autowired
    private CookDashboardService cookDashboardService;

    @GetMapping("/cookProfile")
    public String home(Model model){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User cook = userService.getUserByEmail(email);
        model.addAttribute("cook", cook);
        return "user/cookProfile.html";
    }

    // public view of the cook's profile
    @GetMapping("/cookProfile/view/{cookID}")
    public String viewCookProfile(@PathVariable int cookID, Model model) {

        User cook = userService.findUserById(cookID);

        // gatekeeps the strikes for cook's view only (the owner of the profile)
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        boolean showStrikes = cook != null
                && authentication != null
                && authentication.isAuthenticated()
                && !"anonymousUser".equals(authentication.getName())
                && cook.getEmail() != null
                && cook.getEmail().equalsIgnoreCase(authentication.getName());

        model.addAttribute("showStrikes", showStrikes);

        if (showStrikes) {
            model.addAttribute(
                    "strikeCount",
                    userRepository.getStrikeCountByCookId(cookID)
            );
        }

        if (cook == null) {
            return "redirect:/search";
        }

        List<Listing> dishes = listingRepository.getListingsByCookId(cookID);

        List<ReviewRating> reviews = reviewRatingService.getReviewRatingByCookId(cookID);

        double averageRating = reviews.stream()
                .mapToDouble(ReviewRating::getRating)
                .average()
                .orElse(0.0);

        long orderCount = cookDashboardService.getActiveOrderCount(cookID);

        model.addAttribute("cook", cook);
        model.addAttribute("dishes", dishes);
        model.addAttribute("reviews", reviews);
        model.addAttribute("averageRating", averageRating);
        model.addAttribute("orderCount", orderCount);

        return "user/cookProfileView.html";
    }

    // for cook profile navbar
    @GetMapping("/cookProfile/view")
    public String viewOwnCookProfile() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User cook = userRepository.findByEmail(email);

        return "redirect:/cookProfile/view/" + cook.getId();
    }

    @PostMapping("/cookProfile")
    public String saveProfile(@ModelAttribute User formCook, Model model) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User cook = userService.getUserByEmail(email);
        System.out.println("C: " + cook.getCuisines());

        boolean hasError = false;

        if (formCook.getFirstName() == null || formCook.getFirstName().isBlank()) {
            model.addAttribute("firstNameError", "First name is required.");
            hasError = true;
        }

        if (formCook.getLastName() == null || formCook.getLastName().isBlank()) {
            model.addAttribute("lastNameError", "Last name is required.");
            hasError = true;
        }

        if (formCook.getPhoneNum() == null || formCook.getPhoneNum().isBlank()) {
            model.addAttribute("phoneNumError", "Phone number is required.");
            hasError = true;
        } else if (!formCook.getPhoneNum().matches("^(?=(?:\\D*\\d){8,10}\\D*$)[0-9 ]+$")) {
            model.addAttribute("phoneNumError", "Enter a valid phone number (8 to 10 digits).");
            hasError = true;
        }

        if (formCook.getPostcode() != null && !formCook.getPostcode().matches("^$|^[0-9]{4}$")) {
            model.addAttribute("postcodeError", "Enter a valid 4 digit postcode.");
            hasError = true;
        }

        if (formCook.getBio() != null && formCook.getBio().length() > 300) {
            model.addAttribute("bioError", "Bio must be 300 characters or less.");
            hasError = true;
        }

        if (hasError) {
            model.addAttribute("cook", formCook);
            return "user/cookProfile.html";
        }

        cook.setFirstName(formCook.getFirstName());
        cook.setLastName(formCook.getLastName());
        cook.setCity(formCook.getCity());
        cook.setPhoneNum(formCook.getPhoneNum());
        cook.setBio(formCook.getBio());
        cook.setStreet(formCook.getStreet());
        cook.setPostcode(formCook.getPostcode());
        cook.setState(formCook.getState());
        System.out.println("Form Cook: " + formCook.getCuisines());
        if (formCook.getCuisines() != null) {
            cook.setCuisines(formCook.getCuisines());
        }
        System.out.println("Cook: " + cook.getCuisines());

        userService.updateCookProfile(cook);

        model.addAttribute("cook", cook);
        System.out.println("Cook2: " + cook.getCuisines());
        return "user/cookProfile.html";
    }

    @PostMapping("/cookProfile/deactivate")
    //httpServletRequest allows access to current session
    public String deactivateAccount(HttpServletRequest request) {

        //ask spring security who is currenly logged in
        //using this instead of an id, so a cook can only ever delete their own account.
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        //name = logged in user's email
        User cook = userService.getUserByEmail(authentication.getName());

        //reuses admin delete account method, to remove this user from the table
        adminService.deleteUser(cook.getId());

        //clears session so they get logged out
        SecurityContextHolder.clearContext();

        //invalidates the current session, so the login cookie is rendered useless
        request.getSession().invalidate();

        return "redirect:/login";
    }

}
