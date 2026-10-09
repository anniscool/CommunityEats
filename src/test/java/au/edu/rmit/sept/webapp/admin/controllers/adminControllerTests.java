package au.edu.rmit.sept.webapp.admin.controllers;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import au.edu.rmit.sept.webapp.reviewRatings.models.ReviewRating;
import au.edu.rmit.sept.webapp.reviewRatings.repositories.ReviewRatingsRepository;
import au.edu.rmit.sept.webapp.userManagement.models.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import au.edu.rmit.sept.webapp.admin.repositories.AdminRepository;
import au.edu.rmit.sept.webapp.mealListing.models.ListingWithCook;
import au.edu.rmit.sept.webapp.mealListing.models.SearchFilterSort;
import au.edu.rmit.sept.webapp.mealListing.repositories.listingRepository;

import java.util.Optional;

@SpringBootTest
@AutoConfigureMockMvc
public class adminControllerTests {

    //the url path this test is aimed at
    private static final String URL = "/adminDashboard";

    @Autowired
    private MockMvc mvc;

    @MockBean
    private AdminRepository adminRepository;

    @MockBean
    private listingRepository listingRepository;

    @MockBean
    private ReviewRatingsRepository reviewRatingsRepository;

    //helper : builds a listing for card rendering assertions
    private ListingWithCook buildListing(int id, String name) {

        ListingWithCook listing = new ListingWithCook();

        listing.setId(id);
        listing.setName(name);
        listing.setPrice(10.0);

        return listing;
    }

    //testing if admin dashboard is visible
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void shouldDisplayAdminDashboard() throws Exception {
        mvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Welcome Back, Admin!")));
    }

    //testing if users are visible on admin dashboard page
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void shouldDisplayAllUsers() throws Exception {

        User user = new User();
        user.setId(1);
        user.setFirstName("Alice");
        user.setLastName("Smith");
        user.setEmail("test@test.com");
        user.setPhoneNum("0412345678");
        user.setUserType("buyer");
        user.setStrikes(0);

        when(adminRepository.findAllUsers()).thenReturn(Collections.singletonList(user));
        mvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Alice Smith")))
                .andExpect(content().string(containsString("test@test.com")))
                .andExpect(content().string(containsString("0412345678")))
                .andExpect(content().string(containsString("buyer")));
    }

    //testing if no users are visible
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void shouldDisplayThatNoUsersAreAvailable() throws Exception {
        when(adminRepository.findAllUsers()).thenReturn(Collections.emptyList());
        mvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("No Current Users")));
    }

    //testing if delete user button is visible for buyer users
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void shouldDisplayDeactiveUserButtonForBuyer() throws Exception {

        User user = new User();
        user.setId(1);
        user.setFirstName("Alice");
        user.setLastName("Smith");
        user.setEmail("test@test.com");
        user.setPhoneNum("0412345678");
        user.setUserType("buyer");
        user.setStrikes(0);

        when(adminRepository.findAllUsers()).thenReturn(Collections.singletonList(user));
        mvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Deactivate User")));
    }

    //testing if delete user button is visible for cook users
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void shouldDisplayDeactiveUserButtonForCook() throws Exception {

        User user = new User();
        user.setId(1);
        user.setFirstName("Alice");
        user.setLastName("Smith");
        user.setEmail("test@test.com");
        user.setPhoneNum("0412345678");
        user.setUserType("cook");
        user.setStrikes(0);

        when(adminRepository.findAllUsers()).thenReturn(Collections.singletonList(user));
        mvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Deactivate User")));
    }

    //testing that deactivate user button is not visible for admin users
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void shouldNotDisplayDeactiveUserButtonForAdmin() throws Exception {

        User user = new User();
        user.setId(1);
        user.setFirstName("Alice");
        user.setLastName("Smith");
        user.setEmail("test@test.com");
        user.setPhoneNum("0412345678");
        user.setUserType("admin");

        when(adminRepository.findAllUsers()).thenReturn(Collections.singletonList(user));
        mvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(content().string(not(containsString("Deactivate User"))));
    }

    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void shouldDeactivateUser() throws Exception {
        mvc.perform(post("/admin/user/delete/{id}", 1).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/adminDashboard"));
        verify(adminRepository).deleteUser(1);
    }

    //testing display all users, deactivate users and display no users found altogether
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void shouldDisplayUserAndThenAfterDeactivateShouldShowNoUsers() throws Exception {

        User user = new User();
        user.setId(1);
        user.setFirstName("Alice");
        user.setLastName("Smith");
        user.setEmail("test@test.com");
        user.setPhoneNum("0412345678");
        user.setUserType("buyer");
        user.setStrikes(0);

        when(adminRepository.findAllUsers()).thenReturn(Collections.singletonList(user));
        mvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Alice Smith")))
                .andExpect(content().string(containsString("test@test.com")))
                .andExpect(content().string(containsString("0412345678")))
                .andExpect(content().string(containsString("buyer")));

        mvc.perform(post("/admin/user/delete/{id}", 1).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/adminDashboard"));
        verify(adminRepository).deleteUser(1);

        when(adminRepository.findAllUsers()).thenReturn(Collections.emptyList());
        mvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("No Current Users")));
    }

    //positive test- listings have been made and are visible to admin
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void shouldDisplayAllListingsAsCards() throws Exception {

        when(adminRepository.findAllUsers()).thenReturn(Collections.emptyList());
        when(listingRepository.getListingsAndCooks(any(SearchFilterSort.class)))
                .thenReturn(List.of(buildListing(1, "Chicken Adobo"), buildListing(2, "Pad Thai")));

        mvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Chicken Adobo")))
                .andExpect(content().string(containsString("Pad Thai")));
    }

    //no listings have been made, admin sees 'No listings' message
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void shouldDisplayNoListingsMessageWhenEmpty() throws Exception {

        when(adminRepository.findAllUsers()).thenReturn(Collections.emptyList());
        when(listingRepository.getListingsAndCooks(any(SearchFilterSort.class)))
                .thenReturn(Collections.emptyList());

        mvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("No meal listings have been made yet.")));
    }

    //negative test case - users who aren't logged in can't be shown admin dashboard
    @Test
    void anonUserRedirectedToLogin() throws Exception {
        mvc.perform(get(URL))
                .andExpect(status().is3xxRedirection());
    }

    //buyer shouldn't be allowed to view admin dashboard
    @Test
    @WithMockUser(username = "buyer@test.com", roles = "buyer")
    void buyerCantAccessAdminDash() throws Exception {
        mvc.perform(get(URL))
                .andExpect(status().isForbidden());
    }

    //cook can't access admin dashboard
    @Test
    @WithMockUser(username = "cook@test.com", roles = "cook")
    void cookCantAccessAdminDash() throws Exception {
        mvc.perform(get(URL))
                .andExpect(status().isForbidden());
    }

    //positive - admin deleting a listing calls repo and redirects back to dashboard
    //FLAG: potentially may want to refactor this behaviour [is it annoying if u keep getting redirected after deleting a listing..]
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void shouldDeleteListing() throws Exception {

        mvc.perform(post("/admin/listing/delete/{id}", 1).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/adminDashboard"));
        verify(listingRepository).deleteByListingId(1);
    }

    //negative - buyers shouldn't be allowed to delete a listing
    @Test
    @WithMockUser(username = "buyer@test.com", roles = "buyer")
    void buyerCantDeleteListing() throws Exception {

        mvc.perform(post("/admin/listing/delete/{id}", 1).with(csrf()))
                .andExpect(status().isForbidden());
        verify(listingRepository, never()).deleteByListingId(anyInt());
    }

    //negative - anon users shouldn't be allowed to delete a listing
    @Test
    void anonCantDeleteListing() throws Exception {
        mvc.perform(post("/admin/listing/delete/{id}", 1).with(csrf()))
                .andExpect(status().is3xxRedirection());
        verify(listingRepository, never()).deleteByListingId(anyInt());
    }


    //ADMIN STRIKES TESTCASES

    //testing that strike button is visible for buyer users
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void shouldDisplayStrikeButtonForBuyer() throws Exception {
        User user = new User();
        user.setId(1);
        user.setFirstName("Alice");
        user.setLastName("Smith");
        user.setEmail("test@test.com");
        user.setPhoneNum("0412345678");
        user.setUserType("buyer");
        user.setStrikes(0);

        when(adminRepository.findAllUsers()).thenReturn(Collections.singletonList(user));
        mvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Give Strike")));

    }

    //testing that strike btton is visible for cook users
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void shouldDisplayStrikeButtonForCook() throws Exception {
        User user = new User();
        user.setId(1);
        user.setFirstName("Alice");
        user.setLastName("Smith");
        user.setEmail("test@test.com");
        user.setPhoneNum("0412345678");
        user.setUserType("cook");
        user.setStrikes(0);

        when(adminRepository.findAllUsers()).thenReturn(Collections.singletonList(user));
        mvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Give Strike")));
    }

    //testing that strike button is not visible for admin users
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void shouldNotDisplayStrikeButtonForAdmin() throws Exception {
        User user = new User();
        user.setId(1);
        user.setFirstName("Alice");
        user.setLastName("Smith");
        user.setEmail("test@test.com");
        user.setPhoneNum("0412345678");
        user.setUserType("admin");
        user.setStrikes(0);

        when(adminRepository.findAllUsers()).thenReturn(Collections.singletonList(user));
        mvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(content().string(not(containsString("Give Strike"))));
    }

    //positive test case; admin giving a strike calls repo and redirects
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void shouldAddStrikeToUser() throws Exception {

        mvc.perform(post("/admin/user/strike/{id}", 1).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/adminDashboard"));
        verify(adminRepository).addStrike(1);
    }

    //negative - buyers cant give strikes
    @Test
    @WithMockUser(username = "buyer@test.com", roles = "buyer")
    void buyersCantStrike() throws Exception {

        mvc.perform(post("/admin/user/strike/{id}", 1).with(csrf()))
                .andExpect(status().isForbidden());
        verify(adminRepository, never()).addStrike(anyInt());
    }

    //negative - cooks can't strike users
    @Test
    @WithMockUser(username = "cook@test.com", roles = "cook")
    void cooksCantStrike() throws Exception {

        mvc.perform(post("/admin/user/strike/{id}", 1).with(csrf()))
                .andExpect(status().isForbidden());
        verify(adminRepository, never()).addStrike(anyInt());
    }

    //negative - anon cant strike users
    @Test
    void anonCantStrike() throws Exception {

        mvc.perform(post("/admin/user/strike/{id}", 1).with(csrf()))
                .andExpect(status().is3xxRedirection());
        verify(adminRepository, never()).addStrike(anyInt());
    }

    //deleting a listing should also strike the cook who posted it
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void deletingListStrikesCook() throws Exception {


        //get listing #1 and make the author cook #42
        when(listingRepository.getCookIdByListingId(1)).thenReturn(Optional.of(42));

        mvc.perform(post("/admin/listing/delete/{id}", 1).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/adminDashboard"));

        verify(listingRepository).deleteByListingId(1);
        verify(adminRepository).addStrike(42);
    }


    //deleting a non existent meal listing id doesn't throw an error
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void deletingNonExistentListingStillRedirects() throws Exception {

        mvc.perform(post("/admin/listing/delete/{id}", 9999).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/adminDashboard"));
        verify(listingRepository).deleteByListingId(9999);
        verify(adminRepository, never()).addStrike(anyInt());
    }

    //verify that if a user gets a strike then their account is not deactivated
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void verifyThatGettingAStrikeIncreasesUserStrikeCount () throws  Exception {

        //when the number of strikes for user id 1 is checked then it is 1
        when(adminRepository.getStrikes(1)).thenReturn(1);

        mvc.perform(post("/admin/user/strike/{id}", 1).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/adminDashboard"));
        //verifying that the strike is added to user with id 1 and the user account is not deactivated
        verify(adminRepository).addStrike(1);
        verify(adminRepository).getStrikes(1);
        verify(adminRepository, never()).deleteUser(1);
    }

    //verify that if a user gets a third strike then their account gets deactivated
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void gettingThirdStrikeDeactivatesUser() throws  Exception {

        //when the number of strikes for user id 1 is checked then it is 3
        when(adminRepository.getStrikes(1)).thenReturn(3);

        mvc.perform(post("/admin/user/strike/{id}", 1).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/adminDashboard"));
        //verifying that the strike is added and the user account is deactivated
        verify(adminRepository).addStrike(1);
        verify(adminRepository).getStrikes(1);
        verify(adminRepository).deleteUser(1);
    }


    //TESTS FOR REVIEWS

    //testing that all reviews are visible on admin dashboard
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void shouldDisplayAllReviews() throws Exception {

        ReviewRating review = new ReviewRating();
        review.setId(1);
        review.setReview("Amazing food! Really Yummy!");
        review.setRating(5);
        review.setCookId(1);
        review.setBuyerId(4);
        review.setOrderItemId(1);
        review.setListingId(1);
        review.setDatePosted(LocalDate.parse("2026-09-11"));
        review.setBuyerFirstName("Alice");
        review.setBuyerLastName("Smith");

        when(reviewRatingsRepository.getAllReviewRatings()).thenReturn(Collections.singletonList(review));
        mvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Alice")))
                .andExpect(content().string(containsString("Smith")))
                .andExpect(content().string(containsString("Amazing food! Really Yummy!")))
                .andExpect(content().string(containsString("2026-09-11")));
    }

    //testing if no reviews are posted
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void shouldDisplayThatNoReviewsAreAvailable() throws Exception {
        when(reviewRatingsRepository.getAllReviewRatings()).thenReturn(Collections.emptyList());
        mvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("No Reviews Posted")));
    }

    //deleting a review should strike the buyer who posted it
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void deleteReviewStrikesBuyer() throws Exception {

        //review 1 is deleted by buyer 4
        when(reviewRatingsRepository.getBuyerIdByReviewId(1)).thenReturn(Optional.of(4));

        mvc.perform(post("/admin/review/delete/{id}", 1).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/adminDashboard"));

        verify(reviewRatingsRepository).deleteReviewById(1);
        verify(adminRepository).addStrike(4);
    }

    //deleting a review that doesnt exist will not strike anyone
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void deletingNonExistentReviewNotStrikes() throws Exception {

        when(reviewRatingsRepository.getBuyerIdByReviewId(9999)).thenReturn(Optional.empty());

        mvc.perform(post("/admin/review/delete/{id}", 9999).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/adminDashboard"));

        verify(adminRepository, never()).addStrike(anyInt());
    }

    //buyer on their first strike remains active (account is not deleted)
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void firstStrikeAccountNotDeleted() throws Exception {

        when(reviewRatingsRepository.getBuyerIdByReviewId(1)).thenReturn(Optional.of(4));
        when(adminRepository.getStrikes(4)).thenReturn(1);

        mvc.perform(post("/admin/review/delete/{id}", 1).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/adminDashboard"));

        verify(adminRepository).addStrike(4);
        verify(adminRepository, never()).deleteUser(anyInt());
    }

    //buyer hitting their 3rd strike gets deactivated
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void thirdStrikeBuyerDeactivated() throws Exception {

        when(reviewRatingsRepository.getBuyerIdByReviewId(1)).thenReturn(Optional.of(4));
        when(adminRepository.getStrikes(4)).thenReturn(3);

        mvc.perform(post("/admin/review/delete/{id}", 1).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/adminDashboard"));

        verify(adminRepository).addStrike(4);
        verify(adminRepository).deleteUser(4);
    }

}