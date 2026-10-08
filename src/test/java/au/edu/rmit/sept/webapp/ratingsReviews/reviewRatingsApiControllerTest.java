package au.edu.rmit.sept.webapp.ratingsReviews;

import au.edu.rmit.sept.webapp.mealListing.repositories.listingRepository;
import au.edu.rmit.sept.webapp.reviewRatings.repositories.ReviewRatingsRepository;
import au.edu.rmit.sept.webapp.reviewRatings.services.ReviewRatingService;
import au.edu.rmit.sept.webapp.userManagement.repositories.ReturningUserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;


import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

//@WebMvcTest(value = ReviewRatingsApiController.class, excludeAutoConfiguration = {SecurityAutoConfiguration.class})

@SpringBootTest
@AutoConfigureMockMvc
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

    @MockBean
    @Autowired
    ReviewRatingService service;

    private final String URL = "/reviewApi";

    //one review rating in the repository at the start
//    @BeforeEach
//    public void addRepo() throws JsonProcessingException {
//        //assign default user
//        User mockUser = new User();
//        mockUser.setId(1);
//        mockUser.setEmail("buyer@test.com");
//        //retrieve userid
//        Mockito.when(userRepo.findUserByEmail("buyer@test.com")).thenReturn((mockUser));
//
//        //create review
//        ReviewRating test = new ReviewRating();
//        test.setId(1);
//        test.setReview("Test review");
//        test.setRating(5);
//        test.setCookId(2);
//        test.setBuyerId(1);
//        test.setOrderId(1);
//        test.setOrderItemId(1);
//        test.setListingId(1);
//
//        reviewRatingsRepository.addReviewRating(test);
//    }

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



    // ---------------------- Ananya's Tests ------------------------------------------

    @Test
    @WithMockUser(username = "sylvia@test.com", roles="buyer")
    // should be deleting a review that's been posted within the previous week
    void shouldDeleteRecentReview() throws Exception {
        mockMvc.perform(post(URL + "/delete/review/{id}", 13))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/buyerDashboard"));
        verify(this.service, times(1)).deleteReviewById(13);
    }

    @Test
    @WithMockUser(username = "buyer@test.com", roles="buyer")
    // should not be deleting a review that id older than 1 week old
    void shouldNotDeleteHistoricalReview() throws Exception {
        mockMvc.perform(post("/reviewApi/delete/review/{id}", 2))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/buyerDashboard"));
        verify(this.service, times(1)).deleteReviewById(2);
    }

    @Test
    @WithMockUser(username = "buyer@test.com", roles="buyer")
    // should not delete a review that does not exist
    void shouldNotDeleteFakeReview() throws Exception {
        mockMvc.perform(post("/reviewApi/delete/review/{id}", 0))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/buyerDashboard"));
        verify(this.service, times(1)).deleteReviewById(0);
    }

    @Test
    @WithMockUser(username = "sylvia@test.com", roles="buyer")
        // should be deleting a rating that's been posted within the previous week
    void shouldDeleteRecentRating() throws Exception {
        mockMvc.perform(post(URL + "/delete/rating/{id}", 13))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/buyerDashboard"));
        verify(this.service, times(1)).deleteRatingById(13);
    }

    @Test
    @WithMockUser(username = "buyer@test.com", roles="buyer")
        // should not be deleting a rating that id older than 1 week old
    void shouldNotDeleteHistoricalRating() throws Exception {
        mockMvc.perform(post("/reviewApi/delete/review/{id}", 2))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/buyerDashboard"));
        verify(this.service, times(1)).deleteRatingById(2);
    }

    @Test
    @WithMockUser(username = "buyer@test.com", roles="buyer")
        // should not delete a rating that does not exist
    void shouldNotDeleteFakeRating() throws Exception {
        mockMvc.perform(post("/reviewApi/delete/rating/{id}", 0))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/buyerDashboard"));
        verify(this.service, times(1)).deleteRatingById(0);
    }
}

