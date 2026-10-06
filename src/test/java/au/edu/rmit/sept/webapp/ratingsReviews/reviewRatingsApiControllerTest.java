package au.edu.rmit.sept.webapp.ratingsReviews;

import au.edu.rmit.sept.webapp.mealListing.api.ListingApiController;
import au.edu.rmit.sept.webapp.mealListing.internal.CuisineType;
import au.edu.rmit.sept.webapp.mealListing.internal.Listing;
import au.edu.rmit.sept.webapp.mealListing.internal.ListingWithCook;
import au.edu.rmit.sept.webapp.mealListing.internal.listingRepository;
import au.edu.rmit.sept.webapp.reviewRatings.controllers.ReviewRatingsApiController;
import au.edu.rmit.sept.webapp.reviewRatings.models.*;
import au.edu.rmit.sept.webapp.reviewRatings.repositories.ReviewRatingsRepository;
import au.edu.rmit.sept.webapp.reviewRatings.services.ReviewRatingService;
import au.edu.rmit.sept.webapp.userManagement.repositories.ReturningUserRepository;
import au.edu.rmit.sept.webapp.userManagement.models.User;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;


import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(value = ReviewRatingsApiController.class, excludeAutoConfiguration = {SecurityAutoConfiguration.class})
public class reviewRatingsApiControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private listingRepository listingRepository;

    //user
    @MockBean
    private ReturningUserRepository userRepo;

    @MockBean
    private ReviewRatingsRepository reviewRatingsRepository;

    //one review rating in the repository at the start
    @BeforeEach
    public void addRepo() throws JsonProcessingException {
        //assign default user
        User mockUser = new User();
        mockUser.setId(1);
        mockUser.setEmail("buyer@test.com");
        //retrieve userid
        Mockito.when(userRepo.findUserByEmail("buyer@test.com")).thenReturn((mockUser));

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

        reviewRatingsRepository.addReviewRating(test);
    }

    //Anna's integration tests for updating a review
//    @Test
//    void reviewUpdated() throws Exception {
//        String newReview = "This was delicious";
//        mockMvc.perform(post("/reviewsApi/review/1")
//                        .param("id", "1")
//                        .param("review", newReview)
//                        .param("rating", "5")
//                        .param("cookId", "2")
//                        .param("buyerId", "1")
//                        .param("orderId", "1")
//                        .param("listingId", "1")
//                )
//                //expect refresh back to search
//                .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/search"));
//    }
//
//    @Test
//    void ratingUpdated() throws Exception {
//        String newRating = "4.5";
//
//        mockMvc.perform(post("/reviewsApi/review/1")
//                        .param("id", "1")
//                        .param("review", "Test review")
//                        .param("rating", newRating)
//                        .param("cookId", "2")
//                        .param("buyerId", "1")
//                        .param("orderId", "1")
//                        .param("listingId", "1")
//                )
//                //expect refresh back to search
//                .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/search"));
//    }
//
//    @Test
//    void reviewUpdatedEmpty() throws Exception {
//        String newReview = "";
//
//        mockMvc.perform(post("/reviewsApi/review/1")
//                        .param("id", "1")
//                        .param("review", newReview)
//                        .param("rating", "5")
//                        .param("cookId", "2")
//                        .param("buyerId", "1")
//                        .param("orderId", "1")
//                        .param("listingId", "1")
//                )
//                //expect okay as reviews are not necessary
//                .andExpect(status().isOk());
//    }
//
//    @Test
//    void reviewRatingEmpty() throws Exception {
//        String newReview = "";
//        String newRating = "";
//        mockMvc.perform(post("/reviewsApi/review/1")
//                        .param("id", "1")
//                        .param("review", "")
//                        .param("rating", "")
//                        .param("cookId", "2")
//                        .param("buyerId", "1")
//                        .param("orderId", "1")
//                        .param("listingId", "1")
//                )
//                //expect error as no review or rating is inputed
//                .andExpect(status().is4xxClientError());
//    }
//
//    @Test
//    void updateOnlyIncludeRating() throws Exception {
//        String newRating = "4";
//        mockMvc.perform(post("/reviewsApi/review/1")
//                        .param("id", "1")
//                        .param("review", "")
//                        .param("rating", newRating)
//                        .param("cookId", "2")
//                        .param("buyerId", "1")
//                        .param("orderId", "1")
//                        .param("listingId", "1")
//                )
//                .andExpect(status().isOk());
//    }
}

