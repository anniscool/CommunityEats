package au.edu.rmit.sept.webapp.ratingsReviews;

import au.edu.rmit.sept.webapp.mealListing.internal.ListingWithCook;
import au.edu.rmit.sept.webapp.mealListing.web.listingController;
import au.edu.rmit.sept.webapp.mealListing.internal.SearchFilterSort;
import au.edu.rmit.sept.webapp.mealListing.internal.listingRepository;
import au.edu.rmit.sept.webapp.reviewRatings.services.ReviewRatingService;
import au.edu.rmit.sept.webapp.reviewRatings.models.*;
import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.Mockito.mock;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.hamcrest.Matchers.*;

import java.sql.Time;
import java.time.LocalTime;
import java.sql.Date;
import java.time.LocalDate;
import java.util.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.ArgumentMatchers.any;

@SpringBootTest
@AutoConfigureMockMvc
public class reviewRatingsControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockBean
    ReviewRatingService service;

    @MockBean //mock the listing repository as well since reviews are shown there
    listingRepository listingRepository;


    //sprint 2 tests for viewing meal listings (tests for hannah's functionalities)
    @Test
    void shouldAddReviewsToModel() throws Exception {
        List<ListingWithCook> listings = List.of();
        when(this.listingRepository.getListingsAndCooks(any(SearchFilterSort.class))).thenReturn(listings);

        List<String> suburbs = List.of();
        when(this.listingRepository.getListingSuburbs()).thenReturn(suburbs);

        List<ReviewRating> reviews = List.of();
        when(this.service.getReviewRatingsByMealId(1)).thenReturn(reviews);

        mvc.perform(get("/search")).andExpect(status().isOk())
                .andExpect(model().attributeExists("reviews"))
                .andExpect(model().attribute("reviews", reviews))
                .andExpect(view().name("mealListing/search.html"));
    }

    @Test
    void shouldDisplayNoReviewsIfNone() throws Exception {
        List<ReviewRating> reviews = List.of();

        when(this.service.getReviewRatingsByMealId(1)).thenReturn(reviews);

        mvc.perform(get("/search")).andExpect(status().isOk())
                .andExpect(content().string(containsString("There are no reviews for this meal listing..")));
    }

    @Test
    void shouldDisplayReviewsIfInDatabase() throws Exception {
        //create review
        ReviewRating test = new ReviewRating();

        test.setId(1);
        test.setReview("Test review");
        test.setRating(5);
        test.setCookId(2);
        test.setBuyerId(1);
        test.setOrderId(1);
        test.setOrderItemId(1);
        test.setListingId(1);

        List<ReviewRating> reviews = List.of(test);

        when(this.service.getReviewRatingsByMealId(1))
                .thenReturn(reviews);

        mvc.perform(get("/search")).andExpect(status().isOk())
                .andExpect(content().string(containsString("Test review")))
                //.andExpect(content().string(containsString("$15.95")))
                .andExpect(content().string(containsString("5")))
        ;

    }

    @Test
    void shouldDisplayRatingToOneDecimalPlaceIfNeeded() throws Exception {
        //create a random listing
        ListingWithCook listing = new ListingWithCook();
        listing.setRating(4.2);

        List<ListingWithCook> listings = List.of(listing);

        when(this.listingRepository.getListingsAndCooks(any(SearchFilterSort.class)))
                .thenReturn(listings);

        mvc.perform(get("/search")).andExpect(status().isOk())
                .andExpect(content().string(containsString("4.2")))
        ;

    }

    @Test
    void shouldDisplayRatingWithNoDecimalPlacesIfNotNeeded() throws Exception {
        //create a random listing
        ListingWithCook listing = new ListingWithCook();
        listing.setRating(4);

        List<ListingWithCook> listings = List.of(listing);

        when(this.listingRepository.getListingsAndCooks(any(SearchFilterSort.class)))
                .thenReturn(listings);

        mvc.perform(get("/search")).andExpect(status().isOk())
                .andExpect(content().string(containsString("4")))
        ;
    }

}
