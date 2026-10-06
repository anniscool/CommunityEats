package au.edu.rmit.sept.webapp.admin.controllers;

import static org.hamcrest.Matchers.containsString;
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

import java.util.Collections;
import java.util.List;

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

    //helper : builds a listing for card rendering assertions
    private ListingWithCook buildListing(int id, String name) {

        ListingWithCook listing = new ListingWithCook();

        listing.setId(id);
        listing.setName(name);
        listing.setPrice(10.0);

        return listing;
    }

//    //positive test- listings have been made and are visible to admin
//    @Test
//    @WithMockUser(username = "admin@test.com", roles = "admin")
//    void shouldDisplayAllListingsAsCards() throws Exception {
//
//        when(adminRepository.findAllUsers()).thenReturn(Collections.emptyList());
//        when(listingRepository.getListingsAndCooks(any(SearchFilterSort.class)))
//                .thenReturn(List.of(buildListing(1, "Chicken Adobo"), buildListing(2, "Pad Thai")));
//
//        mvc.perform(get(URL))
//                .andExpect(status().isOk())
//                .andExpect(content().string(containsString("Chicken Adobo")))
//                .andExpect(content().string(containsString("Pad Thai")));
//    }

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

    //verify that if a user gets a strike then their number of strikes has been updated
    @Test
    @WithMockUser(username = "admin@test.com", roles = "admin")
    void verifyThatGettingAStrikeIncreasesUserStrikeCount () throws  Exception {
        mvc.perform(post("/admin/user/strike/{id}", 1).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/adminDashboard"));
        verify(adminRepository).addStrike(1);
        verify(adminRepository).getStrikes(1);
    }

    //verify that if a user gets a third strike then their account gets deactivated
//    @Test
//    @WithMockUser(username = "admin@test.com", roles = "admin")
//    void gettingThirdStrikeDeactivatesUser() throws  Exception {
//        mvc.perform(post("/admin/user/strike/{id}", 1).with(csrf()))
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrl("/adminDashboard"));
//        verify(adminRepository).addStrike(1);
//        verify(adminRepository).getStrikes(1);
//        mvc.perform(post("/admin/user/strike/{id}", 1).with(csrf()))
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrl("/adminDashboard"));
//        verify(adminRepository).addStrike(1);
//        verify(adminRepository).getStrikes(1);
//        mvc.perform(post("/admin/user/strike/{id}", 1).with(csrf()))
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrl("/adminDashboard"));
//        verify(adminRepository).addStrike(1);
//        verify(adminRepository).getStrikes(1);
//        verify(adminRepository).deleteUser(1);
//    }



}