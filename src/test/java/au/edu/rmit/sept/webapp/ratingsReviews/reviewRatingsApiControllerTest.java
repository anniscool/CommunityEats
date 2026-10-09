//package au.edu.rmit.sept.webapp.ratingsReviews;
//
//import au.edu.rmit.sept.webapp.mealListing.repositories.listingRepository;
//import au.edu.rmit.sept.webapp.reviewRatings.controllers.ReviewRatingsApiController;
//import au.edu.rmit.sept.webapp.reviewRatings.models.*;
//import au.edu.rmit.sept.webapp.reviewRatings.repositories.ReviewRatingsRepository;
//import au.edu.rmit.sept.webapp.reviewRatings.services.ReviewRatingService;
//import au.edu.rmit.sept.webapp.userManagement.repositories.ReturningUserRepository;
//import au.edu.rmit.sept.webapp.userManagement.models.User;
//import com.fasterxml.jackson.core.JsonProcessingException;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.params.ParameterizedTest;
//import org.junit.jupiter.params.provider.ValueSource;
//import org.mockito.Mockito;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.test.web.servlet.MockMvc;
//
//
//import java.util.Collections;
//
//import static org.junit.jupiter.api.Assertions.assertAll;
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@WebMvcTest(value = ReviewRatingsApiController.class, excludeAutoConfiguration = {SecurityAutoConfiguration.class})
//public class reviewRatingsApiControllerTest {
//
//    @Autowired
//    MockMvc mockMvc;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    @MockBean
//    private listingRepository listingRepository;
//
//    //user
//    @MockBean
//    private ReturningUserRepository userRepo;
//
//    @MockBean
//    private ReviewRatingsRepository reviewRatingsRepository;
//
//    @MockBean
//    private ReviewRatingService service;
//
//    @BeforeEach
//    public void addRepo() {
//        User mockUser = new User();
//        mockUser.setId(3);
//        mockUser.setEmail("buyer@test.com");
//
//        Mockito.when(userRepo.findUserByEmail("buyer@test.com"))
//                .thenReturn(mockUser);
//    }
//
//    //one review rating in the repository at the start
////    @BeforeEach
////    public void addRepo() throws JsonProcessingException {
////        //assign default user
////        User mockUser = new User();
////        mockUser.setId(1);
////        mockUser.setEmail("buyer@test.com");
////        //retrieve userid
////        when(userRepo.findUserByEmail("buyer@test.com")).thenReturn((mockUser));
////
////        //create review
////        ReviewRating test = new ReviewRating();
////        test.setId(1);
////        test.setReview("Test review");
////        test.setRating(5);
////        test.setCookId(2);
////        test.setBuyerId(1);
////        test.setOrderId(1);
////        test.setOrderItemId(1);
////        test.setListingId(1);
////
////        reviewRatingsRepository.addReviewRating(test);
////    }
//
//    //Anna's integration tests for updating a review
////    @Test
////    void reviewUpdated() throws Exception {
////        String newReview = "This was delicious";
////        mockMvc.perform(post("/reviewsApi/review/1")
////                        .param("id", "1")
////                        .param("review", newReview)
////                        .param("rating", "5")
////                        .param("cookId", "2")
////                        .param("buyerId", "1")
////                        .param("orderId", "1")
////                        .param("listingId", "1")
////                )
////                //expect refresh back to search
////                .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/search"));
////    }
////
////    @Test
////    void ratingUpdated() throws Exception {
////        String newRating = "4.5";
////
////        mockMvc.perform(post("/reviewsApi/review/1")
////                        .param("id", "1")
////                        .param("review", "Test review")
////                        .param("rating", newRating)
////                        .param("cookId", "2")
////                        .param("buyerId", "1")
////                        .param("orderId", "1")
////                        .param("listingId", "1")
////                )
////                //expect refresh back to search
////                .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/search"));
////    }
////
////    @Test
////    void reviewUpdatedEmpty() throws Exception {
////        String newReview = "";
////
////        mockMvc.perform(post("/reviewsApi/review/1")
////                        .param("id", "1")
////                        .param("review", newReview)
////                        .param("rating", "5")
////                        .param("cookId", "2")
////                        .param("buyerId", "1")
////                        .param("orderId", "1")
////                        .param("listingId", "1")
////                )
////                //expect okay as reviews are not necessary
////                .andExpect(status().isOk());
////    }
////
////    @Test
////    void reviewRatingEmpty() throws Exception {
////        String newReview = "";
////        String newRating = "";
////        mockMvc.perform(post("/reviewsApi/review/1")
////                        .param("id", "1")
////                        .param("review", "")
////                        .param("rating", "")
////                        .param("cookId", "2")
////                        .param("buyerId", "1")
////                        .param("orderId", "1")
////                        .param("listingId", "1")
////                )
////                //expect error as no review or rating is inputed
////                .andExpect(status().is4xxClientError());
////    }
////
////    @Test
////    void updateOnlyIncludeRating() throws Exception {
////        String newRating = "4";
////        mockMvc.perform(post("/reviewsApi/review/1")
////                        .param("id", "1")
////                        .param("review", "")
////                        .param("rating", newRating)
////                        .param("cookId", "2")
////                        .param("buyerId", "1")
////                        .param("orderId", "1")
////                        .param("listingId", "1")
////                )
////                .andExpect(status().isOk());
////    }
//
//    // fevie's create controller tests
//
//    // mock logged-in buyer authentication
//    private Authentication mockAuthentication() {
//        return new UsernamePasswordAuthenticationToken(
//                "buyer@test.com",
//                "password",
//                Collections.emptyList()
//        );
//    }
//
//    // create ReviewRating successfully
//    @Test
//    void createReviewRatingSuccess() throws Exception {
//        mockMvc.perform(post("/reviewApi/reviewRating")
//                        .principal(mockAuthentication())
//                        .param("orderItemId", "14")
//                        .param("rating", "4.5")
//                        .param("review", "Delicious meal!"))
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrl("/buyerDashboard"));
//
//        verify(service).createReviewRating(
//                3, 14L, 4.5, "Delicious meal!"
//        );
//    }
//
//    // empty review is accepted
//    @Test
//    void createReviewRatingWithNullReviewSuccess() throws Exception {
//        mockMvc.perform(post("/reviewApi/reviewRating")
//                        .principal(mockAuthentication())
//                        .param("orderItemId", "14")
//                        .param("rating", "4.0"))
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrl("/buyerDashboard"));
//
//        verify(service).createReviewRating(
//                3, 14L, 4.0, null
//        );
//    }
//
//    // minimum and maximum rating values are accepted
//    @ParameterizedTest
//    @ValueSource(doubles = {1.0, 5.0})
//    void createReviewRatingWithBoundaryValuesSuccess(double rating)
//            throws Exception {
//
//        mockMvc.perform(post("/reviewApi/reviewRating")
//                        .principal(mockAuthentication())
//                        .param("orderItemId", "14")
//                        .param("rating", String.valueOf(rating))
//                        .param("review", "Good food"))
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrl("/buyerDashboard"));
//
//        verify(service).createReviewRating(
//                3, 14L, rating, "Good food"
//        );
//    }
//
//    // missing rating should fail
//    @Test
//    void createReviewRatingWithMissingRatingShouldFail()
//            throws Exception {
//
//        mockMvc.perform(post("/reviewApi/reviewRating")
//                        .principal(mockAuthentication())
//                        .param("orderItemId", "14")
//                        .param("review", "Delicious meal!"))
//                .andExpect(status().isBadRequest());
//
//        verifyNoInteractions(service);
//    }
//
//    // non-numeric rating should fail
//    @Test
//    void createReviewRatingWithInvalidRatingShouldFail()
//            throws Exception {
//
//        mockMvc.perform(post("/reviewApi/reviewRating")
//                        .principal(mockAuthentication())
//                        .param("orderItemId", "14")
//                        .param("rating", "abc")
//                        .param("review", "Delicious meal!"))
//                .andExpect(status().isBadRequest());
//
//        verifyNoInteractions(service);
//    }
//
//    // missing order item should fail
//    @Test
//    void createReviewRatingWithMissingOrderItemShouldFail()
//            throws Exception {
//
//        mockMvc.perform(post("/reviewApi/reviewRating")
//                        .principal(mockAuthentication())
//                        .param("rating", "4.5")
//                        .param("review", "Delicious meal!"))
//                .andExpect(status().isBadRequest());
//
//        verifyNoInteractions(service);
//    }
//
//    // non-existent logged-in user cannot create review
//    @Test
//    void createReviewRatingWithInvalidUserShouldFail()
//            throws Exception {
//
//        when(userRepo.findUserByEmail("buyer@test.com"))
//                .thenReturn(null);
//
//        mockMvc.perform(post("/reviewApi/reviewRating")
//                        .principal(mockAuthentication())
//                        .param("orderItemId", "14")
//                        .param("rating", "4.5")
//                        .param("review", "Delicious meal!"))
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrl("/login"));
//
//        verifyNoInteractions(service);
//    }
//
//    // unauthenticated user cannot create review
//    @Test
//    void createReviewRatingWithoutAuthenticationShouldFail()
//            throws Exception {
//
//        mockMvc.perform(post("/reviewApi/reviewRating")
//                        .param("orderItemId", "14")
//                        .param("rating", "4.5")
//                        .param("review", "Delicious meal!"))
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrl("/login"));
//
//        verifyNoInteractions(service);
//    }
//
//    // cannot override the logged-in buyer's ID
//    @Test
//    void createReviewRatingUsesAuthenticatedBuyerId()
//            throws Exception {
//
//        mockMvc.perform(post("/reviewApi/reviewRating")
//                        .principal(mockAuthentication())
//                        .param("orderItemId", "14")
//                        .param("rating", "5.0")
//                        .param("review", "Amazing!")
//                        .param("buyerId", "4"))
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrl("/buyerDashboard"));
//
//        verify(service).createReviewRating(
//                3, 14L, 5.0, "Amazing!"
//        );
//    }
//}
