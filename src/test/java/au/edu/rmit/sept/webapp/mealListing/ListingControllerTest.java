package au.edu.rmit.sept.webapp.mealListing;

import au.edu.rmit.sept.webapp.mealListing.web.listingController;
import au.edu.rmit.sept.webapp.mealListing.internal.*;
import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.sql.Time;
import java.time.LocalTime;
import java.sql.Date;
import java.util.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
public class ListingControllerTest {

    @Autowired
    private MockMvc mvc;

    /*
    @MockBean
    ListingServiceImpl service;
    */


    //SEARCH.HTML TESTS: testing the frontend contains expected sections
    @Test
    void shouldDisplaySearchBar() throws Exception {
        mvc.perform(get("/search")).andExpect(status().isOk())
                .andExpect(content().string(containsString("Search meal listings...")))
        ;
    }

    @Test
    void shouldDisplayFilteringOptions() throws Exception {
        mvc.perform(get("/search")).andExpect(status().isOk())
                .andExpect(content().string(containsString("Filters")))
                .andExpect(content().string(containsString("Reset")))
                .andExpect(content().string(containsString("Show listings with pickup distance under:")))
        ;
    }

    @Test
    void shouldDisplaySortOptions() throws Exception {
        mvc.perform(get("/search")).andExpect(status().isOk())
                .andExpect(content().string(containsString("Sort")))
                .andExpect(content().string(containsString("Remove Sort")))
                .andExpect(content().string(containsString("Date Posted")))
                .andExpect(content().string(containsString("Distance")))
                .andExpect(content().string(containsString("Price")))
        ;
    }

    @Test
    void shouldDisplaySearchResults() throws Exception {
        mvc.perform(get("/search")).andExpect(status().isOk())
                .andExpect(content().string(containsString("results found")));
    }

    //should dsiplay search results if content is found
    //should display no results found

    //buyer dashboard copy paste
//    @Test
//    /**
//     * idk if this puts in the dynamic thymeleaf stuff bc it isn't replacing the meal orders which is why it's failing :'(
//     */
//    void shouldListAllOrders() throws Exception {
//
//        LocalTime startTime = LocalTime.of(11, 00);
//        LocalTime endTime = LocalTime.of(12, 00);
//
//        Collection<Order> allOrders = List.of(
//                new Order(1, "unconfirmed", 2, Date.valueOf("2026-09-15"), Time.valueOf(startTime),
//                        Time.valueOf(endTime), 14.50, 1, 2),
//                new Order(1, "unconfirmed", 2, Date.valueOf("2026-09-19"), Time.valueOf(startTime),
//                        Time.valueOf(endTime), 14.50, 2, 1));
//        when(this.service.getAllOrders()).thenReturn(allOrders);
//
//        mvc.perform(get(URL)).andExpect(status().isOk())
//                .andExpect(content().string(containsString("Chicken")))             // meal 1
//                .andExpect(content().string(containsString("Pork")));               // meal 2
//    }

//    @Test
//    /**
//     * When there are no current orders
//     */
//    void shouldListNoOrdersWhenEmpty() throws Exception {
//
//        Collection<Order> allOrders = new ArrayList<Order>();
//        when(this.service.getAllOrders()).thenReturn(allOrders);
//
//        mvc.perform(get(URL)).andExpect(status().isOk())
//                .andExpect(content().string(containsString("No Current Orders")))
//                .andExpect(content().string(containsString("No Previous Orders")));
//    }
}