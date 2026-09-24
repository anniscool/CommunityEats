package au.edu.rmit.sept.webapp.admin.controllers;

import static org.hamcrest.Matchers.containsString;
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
import au.edu.rmit.sept.webapp.mealListing.internal.ListingWithCook;
import au.edu.rmit.sept.webapp.mealListing.internal.SearchFilterSort;
import au.edu.rmit.sept.webapp.mealListing.internal.listingRepository;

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

//    @Test
//    @WithMockUser(username = "admin@test.com", roles = "admin")
//    void shouldDisplayAllListingsAsCards() throws Exception {
//
//        when(adminRepository.findAllUsers()).thenReturn(Collections.emptyList());
//        when(listingRepository.getListingsAndCooks(any(SearchFilterSort.class)))
//    }

}