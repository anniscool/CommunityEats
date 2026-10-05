package au.edu.rmit.sept.webapp.mealListing.controllers;

import au.edu.rmit.sept.webapp.userManagement.repositories.ReturningUserRepository;
import au.edu.rmit.sept.webapp.userManagement.models.User;
import au.edu.rmit.sept.webapp.userManagement.repositories.UserRepository;
import au.edu.rmit.sept.webapp.reviewRatings.services.ReviewRatingService;
import au.edu.rmit.sept.webapp.reviewRatings.models.ReviewRating;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import au.edu.rmit.sept.webapp.mealListing.services.listingService;
import au.edu.rmit.sept.webapp.mealListing.models.SearchFilterSort;
import au.edu.rmit.sept.webapp.mealListing.models.ListingWithCook;
import org.springframework.web.bind.annotation.ModelAttribute;
import java.util.*;

import java.util.stream.IntStream;
import java.util.stream.Collectors;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.PageImpl;
import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.databind.ObjectMapper;


@Controller
public class listingController {
//    @Autowired
//    private listingRepository listingRepository;

    @Autowired
    private listingService listingService;

    @Autowired
    private ReturningUserRepository userRepo;

    @Autowired
    private ReviewRatingService reviewRatingService;

    @Autowired
    private ObjectMapper mapper; //convert reviewRatings to JSON

    //routes cooks to their profile page which has their listings

    //routes cooks to 'create meal listing' page
    @GetMapping("/listing")
    public String home(Model model){

        return "mealListing/listing.html";
    }

    @GetMapping("/listing/success")
    public String status(Model model){
        return "mealListing/postStatus/success.html";
    }

    @GetMapping("/cooklisting")
    public String listings(Model model){

        //retrieve userid
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User cook = userRepo.findUserByEmail(email);

        model.addAttribute("cookMealListings", listingService.getListingsByCookId(cook.getId()));
        return "mealListing/cookListings.html";
    }

    @GetMapping("/delete")
    public String deleteListing(Model model){
        //retrieve userid
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User cook = userRepo.findUserByEmail(email);

        model.addAttribute("cookMealListings", listingService.getListingsByCookId(cook.getId()));
        return "fragments/listingDelete.html";
    }

    //https://www.baeldung.com/spring-thymeleaf-pagination
    //helper method for search that paginates the listings
    public Page<ListingWithCook> findPaginated(Pageable pageable, SearchFilterSort userSearch) {
        int pageSize = pageable.getPageSize();
        int currentPage = pageable.getPageNumber();
        int startItem = currentPage * pageSize;

        List<ListingWithCook> allMealListings = listingService.getListingsAndCooks(userSearch);

        List<ListingWithCook> paginatedList;

        if (allMealListings.size() < startItem) {
            paginatedList = Collections.emptyList();
        }
        else {
            int toIndex = Math.min(startItem + pageSize, allMealListings.size());
            paginatedList = allMealListings.subList(startItem, toIndex);
        }

        Page<ListingWithCook> mealListingPage = new PageImpl<ListingWithCook>(paginatedList,
                PageRequest.of(currentPage, pageSize), allMealListings.size());

        return mealListingPage;
    }

    //routes buyers to the search page containing listings
    @GetMapping("/search")
    @RequestMapping(value = "/search", method = RequestMethod.GET)
    public String search(Model model, @ModelAttribute("userSearch") SearchFilterSort userSearch,
                         @RequestParam("page") Optional<Integer> page,
                         @RequestParam("size") Optional<Integer> size) {

        //pagination stuff
        int currentPage = page.orElse(1);
        int pageSize = size.orElse(12);

        Page<ListingWithCook> mealListingPage = findPaginated(PageRequest.of(currentPage -1, pageSize), userSearch);
        model.addAttribute("pagedMealListings", mealListingPage);

        int totalPages = mealListingPage.getTotalPages();
        if (totalPages > 0) {
            List<Integer> pageNumbers = IntStream.rangeClosed(1, totalPages)
                .boxed().collect(Collectors.toList());
            model.addAttribute("pageNumbers", pageNumbers);
        }

        //this is the data the user submits
        model.addAttribute("userSearch", userSearch);
        model.addAttribute("listingSuburbs", listingService.getListingSuburbs());

        //pain
        //https://stackoverflow.com/questions/51500043/mapping-list-of-objects-which-has-a-id-as-a-property-with-a-list-of-ids-lets
        //https://stackoverflow.com/questions/15786129/converting-java-objects-to-json-with-jackson
        //pair the listing id's to a list of all reviews for that listing
        List<ReviewRating> allReviews = reviewRatingService.getAllReviewRatings();
        Map<Integer, List<ReviewRating>> reviews = allReviews.stream().collect(Collectors.groupingBy(ReviewRating::getListingId));

        //convert object to json so javascript can parse later
        Map<Integer, String> reviewsJSON = reviews.entrySet().stream().collect(Collectors.toMap(
            Map.Entry::getKey,
                entry -> {
                    try {
                        return mapper.writeValueAsString(entry.getValue());

                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
        ));
        model.addAttribute("reviews", reviewsJSON);

        //search data returns here and is used to populate listings. this is used to get the numbers of meal listings
        model.addAttribute("averageCookRatings", reviewRatingService.getAllCookAverageRatings());
        model.addAttribute("averageMealListings", reviewRatingService.getAllMealListingAverageRatings());
        model.addAttribute("allMealListings", listingService.getListingsAndCooks(userSearch));


        return "mealListing/search.html";
    }

}