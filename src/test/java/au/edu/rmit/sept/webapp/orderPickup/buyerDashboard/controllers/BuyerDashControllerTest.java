//package au.edu.rmit.sept.webapp.orderPickup.buyerDashboard.controllers;
//
//import static org.hamcrest.Matchers.containsString;
//import static org.hamcrest.Matchers.not;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//
//import java.math.BigDecimal;
//import java.sql.Time;
//import java.sql.Date;
//import java.util.*;
//
//import au.edu.rmit.sept.webapp.orderPickup.models.*;
//import au.edu.rmit.sept.webapp.userManagement.repositories.UserRepository;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.http.MediaType;
//import org.springframework.security.test.context.support.WithMockUser;
//import org.springframework.test.web.servlet.MockMvc;
//
//import au.edu.rmit.sept.webapp.orderPickup.services.BuyerDashService;
//
//@SpringBootTest
//@AutoConfigureMockMvc
////@WebMvcTest(value = BuyerDashController.class)
//public class BuyerDashControllerTest {
//
//    private static final String URL = "/buyerDashboard";
//
//    @Autowired
//    private MockMvc mvc;
//
//    //@Autowired
//    @MockBean
//    UserRepository userRepo;
//
//    @Autowired
//    @MockBean
//    BuyerDashService service;
//
//    @Test
//    @WithMockUser(username = "buyer@test.com", roles="buyer")
//    // https://docs.spring.io/spring-security/reference/servlet/test/mockmvc/authentication.html
//    void shouldDisplayWelcomeMessage() throws Exception {
//        mvc.perform(get(URL)).andExpect(status().isOk())
//                .andExpect(content().string(containsString("Welcome back, Jack")));
//    }
//
//    @Test
//    @WithMockUser(username = "buyer@test.com", roles="buyer")
//    void shouldDisplayOrderHistoryTab() throws Exception {
//        OrderWithMealCook mock = new OrderWithMealCook(1050L, OrderStatus.rejected.name(), CookStatus.CANCELLED.name(), 2,
//                Date.valueOf("2026-12-31"), Time.valueOf("12:30:00"),
//                Time.valueOf("15:00:00"), 20.00, 3, null);
//
//        mock.setOrderItems(List.of(
//                new OrderItem(100L, 1050L, 10, "Mango Sticky Rice",
//                        2, BigDecimal.valueOf(9.00), Date.valueOf("2026-01-01"),
//                        Time.valueOf("19:00:00"), false, 2)
//        ));
//
//        mock.setPostcode(3098);
//        mock.setStreet("29 The Esplanade");
//        mock.setCity("Melbourne");
//        mock.setState("VIC");
//
//        Collection<OrderWithMealCook> all = List.of(mock);
//
//
//        when(this.service.getOrderDetails(3, false)).thenReturn(all);
//
//        mvc.perform(get(URL)).andExpect(status().isOk())
//                .andExpect(content().string(containsString("Order History")))
//                .andExpect(content().string(containsString("1050")))
//                .andExpect(content().string(containsString("Mango Sticky Rice")))
//                .andExpect(content().string(containsString("Rejected")));
//    }
//
//    @Test
//    @WithMockUser(username = "buyer@test.com", roles="buyer")
//    void shouldDisplayCurrentOrdersTab() throws Exception {
//
//        OrderWithMealCook mock = new OrderWithMealCook(1050L, OrderStatus.accepted.name(), CookStatus.PREPARING.name(), 2,
//                Date.valueOf("2026-12-31"), Time.valueOf("12:30:00"),
//                Time.valueOf("15:00:00"), 20.00, 3, null);
//
//        mock.setOrderItems(List.of(
//                new OrderItem(100L, 1050L, 10, "Mango Sticky Rice",
//                        2, BigDecimal.valueOf(9.00), Date.valueOf("2026-12-31"),
//                        Time.valueOf("19:00:00"), false, 2)
//        ));
//
//        mock.setPostcode(3098);
//        mock.setStreet("29 The Esplanade");
//        mock.setCity("Melbourne");
//        mock.setState("VIC");
//
//        Collection<OrderWithMealCook> all = List.of(mock);
//
//
//        when(this.service.getOrderDetails(3, true)).thenReturn(all);
//
//        mvc.perform(get(URL)).andExpect(status().isOk())
//                .andExpect(content().string(containsString("Current Orders")))
//                .andExpect(content().string(containsString("1050")))
//                .andExpect(content().string(containsString("Mango Sticky Rice")))
//                .andExpect(content().string(containsString("Pickup Location")))
//                .andExpect(content().string(containsString("29 The Esplanade, Melbourne, VIC 3098")))
//                .andExpect(content().string(containsString("Accepted")));
//    }
//
//    @Test
//    @WithMockUser(username = "buyer@test.com", roles="buyer")
//    void shouldCreateNewOrderItem() throws Exception {
//
//        OrderItem orderItem = new OrderItem(100L, 1050L, 10, "Mango Sticky Rice",
//                2, BigDecimal.valueOf(9.00), Date.valueOf("2026-12-31"),
//                Time.valueOf("19:00:00"), false, 3);
//
//        mvc.perform(post(URL + "/order/cart/new").with(csrf())
//                        .contentType(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
//                .param("itemName", "Mango Sticky Rice")
//                .param("quantity", "10")
//                .param("unitPrice", "9.00")
//                .param("datetimePickup", "2026-12-31 19:00:00")
//                .param("listingID", "10"))
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrl("/search"));
//
//        verify(this.service, times(1)).placeOrderItem(any());
//    }
//
//    @Test
//    @WithMockUser(username = "buyer@test.com", roles="buyer")
//    void shouldListNoOrdersWhenEmpty() throws Exception {
//        Collection<Order> allOrders = new ArrayList<Order>();
//        when(this.service.getAllOrders()).thenReturn(allOrders);
//
//        mvc.perform(get(URL)).andExpect(status().isOk())
//                .andExpect(content().string(containsString("No Current Orders")))
//                .andExpect(content().string(containsString("No Previous Orders")));
//    }
//
//
//    @Test
//    @WithMockUser(username = "buyer@test.com", roles="buyer")
//    void shouldCreateSingleOrderWhenSameCook() throws Exception {
//
//        Collection<OrderItem> cartItems = List.of(
//                new OrderItem(1050, 0, 12, "Banh Mi", 2, BigDecimal.valueOf(10.50),
//                        Date.valueOf("2026-12-21"), Time.valueOf("12:30:00"), false, 3),
//                new OrderItem(1051, 0, 15, "Vietnamese Iced Coffee Flan", 3,
//                        BigDecimal.valueOf(8.00), Date.valueOf("2026-12-22"), Time.valueOf("12:30:00"), false, 3)
//        );
//
//        when(this.service.getCartItems(3)).thenReturn(cartItems);
//
//        mvc.perform(post(URL + "/order/new").with(csrf()))
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrl(URL));
//
//        verify(this.service, times(1)).placeOrder(any(), any());
//    }
//
//
//    @Test
//    @WithMockUser(username = "buyer@test.com", roles="buyer")
//    void shouldCreateMultipleOrdersWhenDifferentCooks() throws Exception {
//
//        Collection<OrderItem> cartItems = List.of(
//                new OrderItem(1050, 0, 12, "Banh Mi", 2, BigDecimal.valueOf(10.50),
//                        Date.valueOf("2026-12-21"), Time.valueOf("12:30:00"), false, 3),
//                new OrderItem(1051, 0, 10, "Mango Sticky Rice", 3,
//                        BigDecimal.valueOf(9.00), Date.valueOf("2026-12-22"), Time.valueOf("12:30:00"), false, 3)
//        );
//
//        when(this.service.getCartItems(3)).thenReturn(cartItems);
//
//        mvc.perform(post(URL + "/order/new").with(csrf()))
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrl(URL));
//
//        verify(this.service, times(2)).placeOrder(any(), any());
//    }
//
//
//    @Test
//    @WithMockUser(username = "buyer@test.com", roles="buyer")
//    void shouldDeleteOrder() throws Exception {
//        mvc.perform(post(URL + "/{id}", 1010).with(csrf()))
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrl(URL))
//                // make sure that the order is no longer displayed
//                .andExpect(content().string(not(containsString("ORD-1010"))));
//        verify(this.service, times(1)).cancelOrder(1010);
//    }
//
//    @Test
//    @WithMockUser(username = "buyer@test.com", roles="buyer")
//    void shouldDeleteOrderItem() throws Exception {
//        mvc.perform(post(URL + "/cart/delete/{id}", 26).with(csrf()))
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrl(URL + "/checkout"))
//                .andExpect(content().string(not(containsString("Banh Mi"))));
//        verify(this.service, times(1)).removeFromCart(26);
//    }
//
//}