package au.edu.rmit.sept.webapp.orderPickup.buyerDashboard.controllers;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


import java.math.BigDecimal;
import java.sql.Time;
import java.time.LocalTime;
import java.sql.Date;
import java.util.*;

import au.edu.rmit.sept.webapp.orderPickup.models.OrderItem;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderWithMealCook;
import au.edu.rmit.sept.webapp.userManagement.models.User;
import au.edu.rmit.sept.webapp.userManagement.repositories.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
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
    UserRepository userRepo;

    @Autowired
    @MockBean
    BuyerDashService service;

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
    void shouldCreateNewOrderItem() throws Exception {

        // builds a fake User object
        User buyer = new User();
        buyer.setEmail("buyer@test.com");

        // when findByEmail is called, return the fake object rather than a real user
        // maps to the existing user I believe
        when(userRepo.findByEmail("buyer@test.com")).thenReturn(buyer);

        OrderItem orderItem = new OrderItem(100L, 1010L, 10, "Mango Sticky Rice",
                2, BigDecimal.valueOf(9.00), Date.valueOf("2026-12-31"),
                Time.valueOf("19:00:00"), false, 2);

        mvc.perform(post("/buyerDashboard/order/cart/new")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .param("itemName", "Mango Sticky Rice")
                .param("quantity", "10")
                .param("unitPrice", "9.00")
                .param("datetimePickup", "2026-12-31 19:00:00")
                .param("listingID", "10"));

        // TODO: TEST THAT THE NEW ORDER ITEM CAN BE FOUND BY ID AND ITS DETAILS
                //.andExpect(status().is3xxRedirection())
                //.andExpect(view().name("/search"));
    }

//    @Test
//    @WithMockUser(username = "buyer@test.com", roles="buyer")
//    void shouldListAllCurrentOrderDetails() throws Exception {
//        // builds a fake User object
//        User buyer = new User();
//        buyer.setEmail("buyer@test.com");
//
//        // when findByEmail is called, return the fake object rather than a real user
//        // maps to the user that is inserted through the insert.sql file
//        when(userRepo.findByEmail("buyer@test.com")).thenReturn(buyer);
//
//        LocalTime pickup = LocalTime.of(11, 00);
//        LocalTime placed = LocalTime.of(12, 00);
//
//        Collection<OrderWithMealCook> allOrders = List.of(
//                new OrderWithMealCook(1, "unconfirmed", "newOrder", 2, Date.valueOf("2026-09-15"), Time.valueOf(pickup), Time.valueOf(placed), 30.00, 1, 2,
//                        "Maria", "Santos", "22 Rosewood Street", "Melbourne", "VIC", 3072, 15.00, "Chicken Adobo"),
//                new OrderWithMealCook(2, "accepted", "preparing", 2, Date.valueOf("2026-09-15"), Time.valueOf(pickup), Time.valueOf(placed), 25.00, 2, 2,
//                        "Maria", "Santos", "22 Rosewood Street", "Melbourne", "VIC", 3072, 32.00, "Pork Sinigang"));
//        when(this.service.getAllCurrentOrderDetailsByBuyerID(2L)).thenReturn(allOrders);
//
//        mvc.perform(get(URL)).andExpect(status().isOk())
//                .andExpect(content().string(containsString("Chicken")))             // meal 1
//                .andExpect(content().string(containsString("11:00")))
//                .andExpect(content().string(containsString("Pork")))               // meal 2
//                .andExpect(content().string(containsString("Maria Santos")))
//                .andExpect(content().string(containsString("22 Rosewood Street, Melbourne, VIC 3072")));
//    }

    @Test
    @WithMockUser(username = "buyer@test.com", roles="buyer")
    void shouldListNoOrdersWhenEmpty() throws Exception {
        // builds a fake User object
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