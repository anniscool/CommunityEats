package au.edu.rmit.sept.webapp.orderPickup.buyerDashboard.controllers;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


import java.sql.Time;
import java.time.LocalTime;
import java.sql.Date;
import java.util.*;

import au.edu.rmit.sept.webapp.orderPickup.models.OrderWithMealCook;
import au.edu.rmit.sept.webapp.userManagement.signUp.User;
import au.edu.rmit.sept.webapp.userManagement.signUp.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.services.BuyerDashService;

@SpringBootTest
@AutoConfigureMockMvc
//@WebMvcTest(value = BuyerDashController.class)
public class BuyerDashControllerTest {

    private static final String URL = "/buyerDashboard";
    private static final String URL_CREATE = "/buyerDashboard/order/new";
    private static final String URL_DELETE = "/buyerDashboard/${1013}";

    @Autowired
    private MockMvc mvc;

    //@Autowired
    @MockBean
    private UserRepository userRepo;

    @Autowired
    @MockBean
    private BuyerDashService service;

    @Test
    @WithMockUser(username = "buyer@test.com", roles="buyer")
    // https://docs.spring.io/spring-security/reference/servlet/test/mockmvc/authentication.html
    void shouldDisplayWelcomeMessage() throws Exception {
        //builds a fake User object
        User buyer = new User();
        buyer.setEmail("buyer@test.com");

        // when findByEmail is called, return the fake object rather than a real user
        // maps to the existing user I believe
        when(userRepo.findByEmail("buyer@test.com")).thenReturn(buyer);

        mvc.perform(get(URL)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Welcome back, Jack")));
    }

    @Test
    @WithMockUser(username = "buyer@test.com", roles="buyer")
    void shouldDisplayOrderHistoryTab() throws Exception {
        mvc.perform(get(URL)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Order History")));
    }

    @Test
    @WithMockUser(username = "buyer@test.com", roles="buyer")
    void shouldDisplayCurrentOrdersTab() throws Exception {
        mvc.perform(get(URL)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Current Orders")));
    }

    @Test
    @WithMockUser(username = "buyer@test.com", roles="buyer")
    void shouldListAllCurrentOrderDetails() throws Exception {

<<<<<<< HEAD
        LocalTime startTime = LocalTime.of(11, 00);
        LocalTime endTime = LocalTime.of(12, 00);
        LocalTime nowTime = LocalTime.now();

        Collection<Order> allOrders = List.of(
                new Order(1, "unconfirmed", "newOrder", 2, Date.valueOf("2026-09-15"), Time.valueOf(startTime),
                        Time.valueOf(endTime), 14.50, 1, 2, Time.valueOf(nowTime)),
                new Order(1, "unconfirmed", "newOrder", 2, Date.valueOf("2026-09-19"), Time.valueOf(startTime),
                        Time.valueOf(endTime), 14.50, 2, 1, Time.valueOf(nowTime)));
        when(this.service.getAllOrders()).thenReturn(allOrders);
=======
        // builds a fake User object
        User buyer = new User();
        buyer.setEmail("buyer@test.com");

        // when findByEmail is called, return the fake object rather than a real user
        // maps to the user that is inserted through the insert.sql file
        when(userRepo.findByEmail("buyer@test.com")).thenReturn(buyer);

        LocalTime pickup = LocalTime.of(11, 00);
        LocalTime placed = LocalTime.of(12, 00);

        Collection<OrderWithMealCook> allOrders = List.of(
                new OrderWithMealCook(1, "unconfirmed", "newOrder", 2, Date.valueOf("2026-09-15"), Time.valueOf(pickup), Time.valueOf(placed), 30.00, 1, 2,
                        "Maria", "Santos", "22 Rosewood Street", "Melbourne", "VIC", 3072, 15.00, "Chicken Adobo"),
                new OrderWithMealCook(2, "accepted", "preparing", 2, Date.valueOf("2026-09-15"), Time.valueOf(pickup), Time.valueOf(placed), 25.00, 2, 2,
                        "Maria", "Santos", "22 Rosewood Street", "Melbourne", "VIC", 3072, 32.00, "Pork Sinigang"));
        when(this.service.getAllCurrentOrderDetailsByBuyerID(2L)).thenReturn(allOrders);
>>>>>>> 13853952adfa33dc1c1c6147bb64faeb03eef0c4

        mvc.perform(get(URL)).andExpect(status().isOk())
                .andExpect(content().string(containsString("Chicken")))             // meal 1
                .andExpect(content().string(containsString("11:00")))
                .andExpect(content().string(containsString("Pork")))               // meal 2
                .andExpect(content().string(containsString("Maria Santos")))
                .andExpect(content().string(containsString("22 Rosewood Street, Melbourne, VIC 3072")));
    }

    @Test
    @WithMockUser(username = "buyer@test.com", roles="buyer")
    void shouldListNoOrdersWhenEmpty() throws Exception {
        //builds a fake User object
        User buyer = new User();
        buyer.setEmail("buyer@test.com");

        // when findByEmail is called, return the fake object rather than a real user
        // maps to the existing user I believe
        when(userRepo.findByEmail("buyer@test.com")).thenReturn(buyer);

        Collection<Order> allOrders = new ArrayList<Order>();
        when(this.service.getAllOrders()).thenReturn(allOrders);

        mvc.perform(get(URL)).andExpect(status().isOk())
                .andExpect(content().string(containsString("No Current Orders")))
                .andExpect(content().string(containsString("No Previous Orders")));
    }


//    @Test
//    @WithMockUser(username = "buyer@test.com", roles="buyer")
//     // cannot test due to the csrf params
//    void shouldCreateOrder() throws Exception {
//        //builds a fake User object
//        User buyer = new User();
//        buyer.setEmail("buyer@test.com");
//
//        // when findByEmail is called, return the fake object rather than a real user
//        // maps to the existing user I believe
//        when(userRepo.findByEmail("buyer@test.com")).thenReturn(buyer);
////
////        Collection<Order> allOrders = new ArrayList<Order>();
////        when(this.service.getAllOrders()).thenReturn(allOrders);
////
////        mvc.perform(get(URL)).andExpect(status().isOk())
////                .andExpect(content().string(containsString("No Current Orders")));
//
//        LocalTime pickup = LocalTime.of(11, 00);
//        LocalTime placed = LocalTime.of(12, 00);
//        Order order = new Order(1, "unconfirmed", "newOrder", 2, Date.valueOf("2026-09-15"),
//                Time.valueOf(pickup), Time.valueOf(placed), 30.00, 1, 2);
//
//        mvc.perform(post(URL_CREATE)
//                .contentType(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
//                .content(order.toString()))
//                .andExpect(redirectedUrl(URL));;
//
//        mvc.perform(get(URL)).andExpect(status().isOk())
//                .andExpect(content().string(containsString("Chicken Adobo")));
//    }


//    @Test
//    @WithMockUser(username = "buyer@test.com", roles="buyer")
//    void shouldDeleteOrder() throws Exception {
//        //builds a fake User object
//        User buyer = new User();
//        buyer.setEmail("buyer@test.com");
//
//        // when findByEmail is called, return the fake object rather than a real user
//        // maps to the existing user I believe
//        when(userRepo.findByEmail("buyer@test.com")).thenReturn(buyer);
//
//        mvc.perform(post(URL_DELETE)).andExpect(status().isOk())
//                .andExpect(content().string(containsString("No Current Orders")));
//    }
}