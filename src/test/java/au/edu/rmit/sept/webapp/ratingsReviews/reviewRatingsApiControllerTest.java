package au.edu.rmit.sept.webapp.ratingsReviews;

import au.edu.rmit.sept.webapp.mealListing.repositories.listingRepository;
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
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;


import java.time.LocalDate;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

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

    @MockBean
    private ReviewRatingService service;
/*
    @BeforeEach
    public void addRepo() {
        User mockUser = new User();
        mockUser.setId(3);
        mockUser.setEmail("buyer@test.com");

        Mockito.when(userRepo.findUserByEmail("buyer@test.com"))
                .thenReturn(mockUser);
    }
*/
    //one review rating in the repository at the start
    @BeforeEach
    public void addRepo() throws JsonProcessingException {
        //assign default user
        User mockUser = new User();
        mockUser.setId(1);
        mockUser.setEmail("buyer@test.com");
        //retrieve userid
        when(userRepo.findUserByEmail("buyer@test.com")).thenReturn((mockUser));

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

        when(service.getReviewRatingById(1)).thenReturn(test);
        //reviewRatingsRepository.addReviewRating(test);
    }

    //Anna's integration tests for updating a review
    @Test
    @WithMockUser(username = "buyer@test.com", roles = "buyer")
    void reviewUpdated() throws Exception {
        String newReview = "This was delicious";
        mockMvc.perform(post("/reviewApi/reviewRating/1")
                        .param("id", "1")
                        .param("review", newReview)
                        .param("rating", "5")
                        .param("cookId", "2")
                        .param("buyerId", "1")
                        .param("orderId", "1")
                        .param("listingId", "1")
                )
                //expect refresh back to search
                .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/buyerDashboard"));
    }

    @Test
    @WithMockUser(username = "buyer@test.com", roles = "buyer")
    void ratingUpdated() throws Exception {
        String newRating = "4";
        mockMvc.perform(post("/reviewApi/reviewRating/1")
                        .param("id", "1")
                        .param("review", "Test review")
                        .param("rating", newRating)
                        .param("cookId", "2")
                        .param("buyerId", "1")
                        .param("orderId", "1")
                        .param("listingId", "1")
                )
                //expect refresh back to search
                .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/buyerDashboard"));
    }

    @Test
    @WithMockUser(username = "buyer@test.com", roles = "buyer")
    void reviewUpdatedEmpty() throws Exception {
        String newReview = "";

        mockMvc.perform(post("/reviewApi/reviewRating/1")
                        .param("id", "1")
                        .param("review", newReview)
                        .param("rating", "5")
                        .param("cookId", "2")
                        .param("buyerId", "1")
                        .param("orderId", "1")
                        .param("listingId", "1")
                )
                //expect okay as reviews are not necessary
                .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/buyerDashboard"));
    }

    @Test
    @WithMockUser(username = "buyer@test.com", roles = "buyer")
    void reviewRatingEmpty() throws Exception {
        String newReview = "";
        String newRating = "";
        mockMvc.perform(post("/reviewApi/reviewRating/1")
                        .param("id", "1")
                        .param("review", "")
                        .param("rating", "")
                        .param("cookId", "2")
                        .param("buyerId", "1")
                        .param("orderId", "1")
                        .param("listingId", "1")
                )
                //expect error as no review or rating is inputed
                .andExpect(status().is4xxClientError());
    }

    @Test
    @WithMockUser(username = "buyer@test.com", roles = "buyer")
    void updateOnlyIncludeRating() throws Exception {
        String newRating = "4";
        mockMvc.perform(post("/reviewApi/reviewRating/1")
                        .param("id", "1")
                        .param("review", "")
                        .param("rating", newRating)
                        .param("cookId", "2")
                        .param("buyerId", "1")
                        .param("orderId", "1")
                        .param("listingId", "1")
                )
                .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/buyerDashboard"));
    }

    // fevie's create controller tests

    // mock logged-in buyer authentication
    private Authentication mockAuthentication() {
        return new UsernamePasswordAuthenticationToken(
                "buyer@test.com",
                "password",
                Collections.emptyList()
        );
    }

    // create ReviewRating successfully
    @Test
    void createReviewRatingSuccess() throws Exception {
        mockMvc.perform(post("/reviewApi/reviewRating")
                        .principal(mockAuthentication())
                        .param("orderItemId", "14")
                        .param("rating", "4.5")
                        .param("review", "Delicious meal!"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/buyerDashboard"));

        verify(service).createReviewRating(
                3, 14L, 4.5, "Delicious meal!"
        );
    }

    // empty review is accepted
    @Test
    void createReviewRatingWithNullReviewSuccess() throws Exception {
        mockMvc.perform(post("/reviewApi/reviewRating")
                        .principal(mockAuthentication())
                        .param("orderItemId", "14")
                        .param("rating", "4.0"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/buyerDashboard"));

        verify(service).createReviewRating(
                3, 14L, 4.0, null
        );
    }

    // minimum and maximum rating values are accepted
    @ParameterizedTest
    @ValueSource(doubles = {1.0, 5.0})
    void createReviewRatingWithBoundaryValuesSuccess(double rating)
            throws Exception {

        mockMvc.perform(post("/reviewApi/reviewRating")
                        .principal(mockAuthentication())
                        .param("orderItemId", "14")
                        .param("rating", String.valueOf(rating))
                        .param("review", "Good food"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/buyerDashboard"));

        verify(service).createReviewRating(
                3, 14L, rating, "Good food"
        );
    }

    // missing rating should fail
    @Test
    void createReviewRatingWithMissingRatingShouldFail()
            throws Exception {

        mockMvc.perform(post("/reviewApi/reviewRating")
                        .principal(mockAuthentication())
                        .param("orderItemId", "14")
                        .param("review", "Delicious meal!"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(service);
    }

    // non-numeric rating should fail
    @Test
    void createReviewRatingWithInvalidRatingShouldFail()
            throws Exception {

        mockMvc.perform(post("/reviewApi/reviewRating")
                        .principal(mockAuthentication())
                        .param("orderItemId", "14")
                        .param("rating", "abc")
                        .param("review", "Delicious meal!"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(service);
    }

    // missing order item should fail
    @Test
    void createReviewRatingWithMissingOrderItemShouldFail()
            throws Exception {

        mockMvc.perform(post("/reviewApi/reviewRating")
                        .principal(mockAuthentication())
                        .param("rating", "4.5")
                        .param("review", "Delicious meal!"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(service);
    }

    // non-existent logged-in user cannot create review
    @Test
    void createReviewRatingWithInvalidUserShouldFail()
            throws Exception {

        when(userRepo.findUserByEmail("buyer@test.com"))
                .thenReturn(null);

        mockMvc.perform(post("/reviewApi/reviewRating")
                        .principal(mockAuthentication())
                        .param("orderItemId", "14")
                        .param("rating", "4.5")
                        .param("review", "Delicious meal!"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));

        verifyNoInteractions(service);
    }

    // unauthenticated user cannot create review
    @Test
    void createReviewRatingWithoutAuthenticationShouldFail()
            throws Exception {

        mockMvc.perform(post("/reviewApi/reviewRating")
                        .param("orderItemId", "14")
                        .param("rating", "4.5")
                        .param("review", "Delicious meal!"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));

        verifyNoInteractions(service);
    }

    // cannot override the logged-in buyer's ID
    @Test
    void createReviewRatingUsesAuthenticatedBuyerId()
            throws Exception {

        mockMvc.perform(post("/reviewApi/reviewRating")
                        .principal(mockAuthentication())
                        .param("orderItemId", "14")
                        .param("rating", "5.0")
                        .param("review", "Amazing!")
                        .param("buyerId", "4"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/buyerDashboard"));

        verify(service).createReviewRating(
                3, 14L, 5.0, "Amazing!"
        );
    }


    // ---------------------- Ananya's Tests ------------------------------------------

    @Test
    @WithMockUser(username = "sylvia@test.com", roles="buyer")
        // should be deleting a review that's been posted within the previous week
    void shouldDeleteRecentReview() throws Exception {

        ReviewRating mock = new ReviewRating();
        mock.setId(13);
        mock.setRating(5);
        mock.setReview("delectable");
        mock.setDatePosted(LocalDate.now());
        mock.setBuyerId(4);

        User mockUser = new User();
        mockUser.setId(4);
        mockUser.setEmail("sylvia@test.com");
        mockUser.setUserType("buyer");

        when(this.service.getReviewRatingById(13)).thenReturn(mock);
        when(userRepo.findUserByEmail("sylvia@test.com")).thenReturn(mockUser);

        mockMvc.perform(post("/reviewApi/delete/review/{id}", 13).with(csrf()))
                .andExpect(status().isOk())
                .andExpect(redirectedUrl("/buyerDashboard"));
        verify(this.service, times(1)).getReviewRatingById(13);
        verify(this.service, times(1)).deleteReviewById(13);
    }

    @Test
    @WithMockUser(username = "buyer@test.com", roles="buyer")
        // should not be deleting a review that id older than 1 week old
    void shouldNotDeleteHistoricalReview() throws Exception {

        ReviewRating mock = new ReviewRating();
        mock.setId(2);
        mock.setRating(5);
        mock.setReview("delectable");
        mock.setDatePosted(LocalDate.now().minusMonths(1));
        mock.setBuyerId(3);

        User mockUser = new User();
        mockUser.setId(3);
        mockUser.setEmail("buyer@test.com");
        mockUser.setUserType("buyer");

        when(this.service.getReviewRatingById(2)).thenReturn(mock);
        when(userRepo.findUserByEmail("buyer@test.com")).thenReturn(mockUser);

        mockMvc.perform(post("/reviewApi/delete/review/{id}", 2).with(csrf()))
                .andExpect(status().isNotAcceptable())
                .andExpect(redirectedUrl("/buyerDashboard"));
        verify(this.service, times(1)).getReviewRatingById(2);
        verify(this.service, times(0)).deleteReviewById(2);
    }

    @Test
    @WithMockUser(username = "buyer@test.com", roles="buyer")
        // should not delete a review that does not exist
    void shouldNotDeleteFakeReview() throws Exception {

        ReviewRating mock = new ReviewRating();
        when(this.service.getReviewRatingById(2)).thenReturn(mock);

        mockMvc.perform(post("/reviewApi/delete/review/{id}", 0).with(csrf()))
                .andExpect(status().isNotFound())
                .andExpect(redirectedUrl("/buyerDashboard"));
        verify(this.service, times(1)).getReviewRatingById(0);
        verify(this.service, times(0)).deleteReviewById(0);
    }

    @Test
    @WithMockUser(username = "cook@test.com", roles="cook")
        // a cook should not be able to delete a review
    void cookShouldNotBeAbleToDeleteReview() throws Exception {

        ReviewRating mock = new ReviewRating();
        mock.setId(2);
        mock.setRating(5);
        mock.setReview("delectable");
        mock.setDatePosted(LocalDate.now());
        mock.setBuyerId(3);

        User mockUser = new User();
        mockUser.setId(3);
        mockUser.setEmail("cook@test.com");
        mockUser.setUserType("cook");

        when(this.service.getReviewRatingById(2)).thenReturn(mock);
        when(userRepo.findUserByEmail("cook@test.com")).thenReturn(mockUser);

        mockMvc.perform(post("/reviewApi/delete/review/{id}", 2).with(csrf()))
                .andExpect(status().isForbidden())
                .andExpect(redirectedUrl("/buyerDashboard"));
        verify(this.service, times(1)).getReviewRatingById(2);
        verify(this.service, times(0)).deleteReviewById(2);
    }

    @Test
    @WithMockUser(username = "admin@test.com", roles="admin")
        // an admin should be able to delete a review
    void adminShouldBeAbleToDeleteReview() throws Exception {

        ReviewRating mock = new ReviewRating();
        mock.setId(2);
        mock.setRating(5);
        mock.setReview("delectable");
        mock.setDatePosted(LocalDate.now());
        mock.setBuyerId(3);

        User mockUser = new User();
        mockUser.setId(5);
        mockUser.setEmail("admin@test.com");
        mockUser.setUserType("admin");

        when(this.service.getReviewRatingById(2)).thenReturn(mock);
        when(userRepo.findUserByEmail("admin@test.com")).thenReturn(mockUser);

        mockMvc.perform(post("/reviewApi/delete/review/{id}", 2).with(csrf()))
                .andExpect(status().isOk())
                .andExpect(redirectedUrl("/buyerDashboard"));
        verify(this.service, times(1)).getReviewRatingById(2);
        verify(this.service, times(1)).deleteReviewById(2);
    }

    @Test
    @WithMockUser(username = "sylvia@test.com", roles="buyer")
        // one buyer shouldn't be able to delete a review posted by another buyer
    void otherBuyerShouldNotBeAbleToDeleteReview() throws Exception {

        ReviewRating mock = new ReviewRating();
        mock.setId(2);
        mock.setRating(5);
        mock.setReview("delectable");
        mock.setDatePosted(LocalDate.now());
        mock.setBuyerId(3);

        User mockUser = new User();
        mockUser.setId(4);
        mockUser.setEmail("sylvia@test.com");
        mockUser.setUserType("buyer");

        when(this.service.getReviewRatingById(2)).thenReturn(mock);
        when(userRepo.findUserByEmail("sylvia@test.com")).thenReturn(mockUser);

        mockMvc.perform(post("/reviewApi/delete/review/{id}", 2).with(csrf()))
                .andExpect(status().isForbidden())
                .andExpect(redirectedUrl("/buyerDashboard"));
        verify(this.service, times(1)).getReviewRatingById(2);
        verify(this.service, times(0)).deleteReviewById(2);
    }

    @Test
    @WithMockUser(username = "sylvia@test.com", roles="buyer")
        // should be deleting a rating that's been posted within the previous week
    void shouldDeleteRecentRating() throws Exception {

        ReviewRating mock = new ReviewRating();
        mock.setId(13);
        mock.setRating(5);
        mock.setReview("delectable");
        mock.setDatePosted(LocalDate.now());
        mock.setBuyerId(4);

        User mockUser = new User();
        mockUser.setId(4);
        mockUser.setEmail("sylvia@test.com");
        mockUser.setUserType("buyer");

        when(this.service.getReviewRatingById(13)).thenReturn(mock);
        when(userRepo.findUserByEmail("sylvia@test.com")).thenReturn(mockUser);

        mockMvc.perform(post("/reviewApi/delete/rating/{id}", 13).with(csrf()))
                .andExpect(status().isOk())
                .andExpect(redirectedUrl("/buyerDashboard"));
        verify(this.service, times(1)).getReviewRatingById(13);
        verify(this.service, times(1)).deleteRatingById(13);
    }

    @Test
    @WithMockUser(username = "buyer@test.com", roles="buyer")
        // should not be deleting a rating that id older than 1 week old
    void shouldNotDeleteHistoricalRating() throws Exception {

        ReviewRating mock = new ReviewRating();
        mock.setId(2);
        mock.setRating(5);
        mock.setReview("delectable");
        mock.setDatePosted(LocalDate.now().minusMonths(1));
        mock.setBuyerId(3);

        User mockUser = new User();
        mockUser.setId(3);
        mockUser.setEmail("buyer@test.com");
        mockUser.setUserType("buyer");

        when(this.service.getReviewRatingById(2)).thenReturn(mock);
        when(userRepo.findUserByEmail("buyer@test.com")).thenReturn(mockUser);

        mockMvc.perform(post("/reviewApi/delete/rating/{id}", 2).with(csrf()))
                .andExpect(status().isNotAcceptable())
                .andExpect(redirectedUrl("/buyerDashboard"));
        verify(this.service, times(1)).getReviewRatingById(2);
        verify(this.service, times(0)).deleteRatingById(2);
    }

    @Test
    @WithMockUser(username = "buyer@test.com", roles="buyer")
        // should not delete a rating that does not exist
    void shouldNotDeleteFakeRating() throws Exception {

        User mockUser = new User();
        mockUser.setId(3);
        mockUser.setEmail("buyer@test.com");
        mockUser.setUserType("buyer");

        when(this.service.getReviewRatingById(2)).thenReturn(new ReviewRating());
        when(userRepo.findUserByEmail("buyer@test.com")).thenReturn(mockUser);

        mockMvc.perform(post("/reviewApi/delete/rating/{id}", 0).with(csrf()))
                .andExpect(status().isNotFound())
                .andExpect(redirectedUrl("/buyerDashboard"));
        verify(this.service, times(1)).getReviewRatingById(0);
        verify(this.service, times(0)).deleteRatingById(0);
    }

    @Test
    @WithMockUser(username = "cook@test.com", roles="cook")
        // a cook should not be able to delete a rating
    void cookShouldNotBeAbleToDeleteRating() throws Exception {

        ReviewRating mock = new ReviewRating();
        mock.setId(2);
        mock.setRating(5);
        mock.setReview("delectable");
        mock.setDatePosted(LocalDate.now());
        mock.setBuyerId(3);

        User mockUser = new User();
        mockUser.setId(3);
        mockUser.setEmail("cook@test.com");
        mockUser.setUserType("cook");

        when(this.service.getReviewRatingById(2)).thenReturn(mock);
        when(userRepo.findUserByEmail("cook@test.com")).thenReturn(mockUser);

        mockMvc.perform(post("/reviewApi/delete/rating/{id}", 2).with(csrf()))
                .andExpect(status().isForbidden())
                .andExpect(redirectedUrl("/buyerDashboard"));
        verify(this.service, times(1)).getReviewRatingById(2);
        verify(this.service, times(0)).deleteRatingById(2);
    }

    @Test
    @WithMockUser(username = "admin@test.com", roles="admin")
        // an admin should be able to delete a rating
    void adminShouldBeAbleToDeleteRating() throws Exception {

        ReviewRating mock = new ReviewRating();
        mock.setId(2);
        mock.setRating(5);
        mock.setReview("delectable");
        mock.setDatePosted(LocalDate.now());
        mock.setBuyerId(3);

        User mockUser = new User();
        mockUser.setId(5);
        mockUser.setEmail("admin@test.com");
        mockUser.setUserType("admin");

        when(this.service.getReviewRatingById(2)).thenReturn(mock);
        when(userRepo.findUserByEmail("admin@test.com")).thenReturn(mockUser);

        mockMvc.perform(post("/reviewApi/delete/rating/{id}", 2).with(csrf()))
                .andExpect(status().isOk())
                .andExpect(redirectedUrl("/buyerDashboard"));
        verify(this.service, times(1)).getReviewRatingById(2);
        verify(this.service, times(1)).deleteRatingById(2);
    }

    @Test
    @WithMockUser(username = "sylvia@test.com", roles="buyer")
        // one buyer shouldn't be able to delete a rating posted by another buyer
    void otherBuyerShouldNotBeAbleToDeleteRating() throws Exception {

        ReviewRating mock = new ReviewRating();
        mock.setId(2);
        mock.setRating(5);
        mock.setReview("delectable");
        mock.setDatePosted(LocalDate.now());
        mock.setBuyerId(3);

        User mockUser = new User();
        mockUser.setId(4);
        mockUser.setEmail("sylvia@test.com");
        mockUser.setUserType("buyer");

        when(this.service.getReviewRatingById(2)).thenReturn(mock);
        when(userRepo.findUserByEmail("sylvia@test.com")).thenReturn(mockUser);

        mockMvc.perform(post("/reviewApi/delete/rating/{id}", 2).with(csrf()))
                .andExpect(status().isForbidden())
                .andExpect(redirectedUrl("/buyerDashboard"));
        verify(this.service, times(1)).getReviewRatingById(2);
        verify(this.service, times(0)).deleteRatingById(2);
    }

}
