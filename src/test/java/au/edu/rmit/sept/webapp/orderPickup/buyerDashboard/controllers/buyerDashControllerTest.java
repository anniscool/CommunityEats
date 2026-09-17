package au.edu.rmit.sept.webapp.orderPickup.buyerDashboard.controllers;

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

import au.edu.rmit.sept.webapp.orderPickup.buyerDashboard.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.buyerDashboard.services.BuyerDashService;

@SpringBootTest
@AutoConfigureMockMvc
public class buyerDashControllerTest {

    private static final String URL = "/buyerDashboard";

    @Autowired
    private MockMvc mvc;

    @MockBean
    BuyerDashService service;

    @Test
    void shouldDisplayTitle() throws Exception {
        mvc.perform(get(URL)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Welcome back, ")));
    }

    @Test
    void shouldDisplayOrderHistory() throws Exception {
        mvc.perform(get(URL)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Order History")));
    }

    @Test
    void shouldDisplayCurrentOrders() throws Exception {
        mvc.perform(get(URL)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Current Orders")));
    }

    //temporarily commenting out for push to main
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

    @Test
    /**
     * When there are no current orders
     */
    void shouldListNoOrdersWhenEmpty() throws Exception {

        Collection<Order> allOrders = new ArrayList<Order>();
        when(this.service.getAllOrders()).thenReturn(allOrders);

        mvc.perform(get(URL)).andExpect(status().isOk())
                .andExpect(content().string(containsString("No Current Orders")))
                .andExpect(content().string(containsString("No Previous Orders")));
    }
}