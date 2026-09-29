//package au.edu.rmit.sept.webapp.orderPickup.cookDashboard;
//
//import au.edu.rmit.sept.webapp.orderPickup.models.CookStatus;
//import au.edu.rmit.sept.webapp.orderPickup.models.Order;
//import au.edu.rmit.sept.webapp.orderPickup.services.CookDashboardService;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.test.web.servlet.MockMvc;
//import java.math.BigDecimal;
//import java.sql.Date;
//import java.sql.Time;
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Optional;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
//
//
//@SpringBootTest
//@AutoConfigureMockMvc
//class CookDashboardControllerTests {
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockBean
//    private CookDashboardService cookDashboardService;
//
//    @Test
//    void getActiveOrdersReturnsOk() throws Exception {
//        int cookID = 1;
//
//        when(cookDashboardService.getActiveOrdersByCookID(cookID)).thenReturn(List.of());
//        mockMvc.perform(get("/api/orders/cook/{cookID}/active", cookID))
//                .andExpect(status().isOk()).andExpect(content().json("[]"));
//
//        verify(cookDashboardService).getActiveOrdersByCookID(cookID);
//    }
//
//    @Test
//    void getOrdersByStatusReturnsOk() throws Exception {
//        int cookID = 1;
//        CookStatus status = CookStatus.values()[0];
//
//        when(cookDashboardService.getOrdersByCookIDAndStatus(cookID, status)).thenReturn(List.of());
//        mockMvc.perform(get("/api/orders/cook/{cookID}/status/{status}", cookID,
//                status.name())).andExpect(status().isOk()).andExpect(content().json("[]"));
//
//        verify(cookDashboardService).getOrdersByCookIDAndStatus(cookID, status);
//    }
//
//    @Test
//    void getOrderByIDExistingOrderReturnsOk() throws Exception {
//        long orderID = 1L;
//        Order order = createOrder(orderID);
//
//        when(cookDashboardService.getOrderByID(orderID)).thenReturn(Optional.of(order));
//        mockMvc.perform(get("/api/orders/{orderID}", orderID)).andExpect(status().isOk());
//
//        verify(cookDashboardService).getOrderByID(orderID);
//    }
//
//    @Test
//    void getOrderByIDMissingOrderReturnsNotFound() throws Exception {
//        long orderID = 999L;
//
//        when(cookDashboardService.getOrderByID(orderID)).thenReturn(Optional.empty());
//        mockMvc.perform(get("/api/orders/{orderID}", orderID)).andExpect(status().isNotFound());
//
//        verify(cookDashboardService).getOrderByID(orderID);
//    }
//
//    @Test
//    void getOrderItemsReturnsOk() throws Exception {
//        long orderID = 1L;
//
//        when(cookDashboardService.getItemsByOrderID(orderID)).thenReturn(List.of());
//        mockMvc.perform(get("/api/orders/{orderID}/items", orderID))
//                .andExpect(status().isOk()).andExpect(content().json("[]"));
//
//        verify(cookDashboardService).getItemsByOrderID(orderID);
//    }
//
//    @Test
//    void getActiveOrderCountReturnsCount() throws Exception {
//        int cookID = 1;
//
//        when(cookDashboardService.getActiveOrderCount(cookID)).thenReturn(5L);
//        mockMvc.perform(get("/api/orders/cook/{cookID}/active/count", cookID))
//                .andExpect(status().isOk()).andExpect(content().string("5"));
//
//        verify(cookDashboardService).getActiveOrderCount(cookID);
//    }
//
//    @Test
//    void getOrderCountByStatusReturnsCount() throws Exception {
//        int cookID = 1;
//        CookStatus status = CookStatus.values()[0];
//
//        when(cookDashboardService.getOrderCountByCookStatus(cookID, status)).thenReturn(3L);
//        mockMvc.perform(get("/api/orders/cook/{cookID}/status/{status}/count", cookID,
//                        status.name())).andExpect(status().isOk()).andExpect(content().string("3"));
//
//        verify(cookDashboardService).getOrderCountByCookStatus(cookID, status);
//    }
//
//    @Test
//    void updateCookStatusSuccessfulReturnsNoContent() throws Exception {
//        long orderID = 1L;
//        int cookID = 2;
//        CookStatus status = CookStatus.values()[0];
//
//        when(cookDashboardService.updateCookStatus(orderID, cookID, status)).thenReturn(true);
//        mockMvc.perform(put("/api/orders/{orderID}/cook/{cookID}/status", orderID, cookID)
//                        .param("status", status.name()).with(csrf())).andExpect(status().isNoContent());
//
//        verify(cookDashboardService).updateCookStatus(orderID, cookID, status);
//    }
//
//    @Test
//    void updateCookStatusMissingOrderReturnsNotFound() throws Exception {
//        long orderID = 999L;
//        int cookID = 2;
//        CookStatus status = CookStatus.values()[0];
//
//        when(cookDashboardService.updateCookStatus(orderID, cookID, status)).thenReturn(false);
//        mockMvc.perform(put("/api/orders/{orderID}/cook/{cookID}/status", orderID,
//                        cookID).param("status", status.name()).with(csrf())).andExpect(status().isNotFound());
//    }
//
//    @Test
//    void markAsPickedUpSuccessfulReturnsNoContent() throws Exception {
//        long orderID = 1L;
//        int cookID = 2;
//
//        when(cookDashboardService.markOrderAsPickedUp(orderID, cookID)).thenReturn(true);
//        mockMvc.perform(put("/api/orders/{orderID}/cook/{cookID}/pickup", orderID, cookID).with(csrf()))
//                .andExpect(status().isNoContent());
//
//        verify(cookDashboardService).markOrderAsPickedUp(orderID, cookID);
//    }
//
//    @Test
//    void markAsPickedUpMissingOrderReturnsNotFound() throws Exception {
//        long orderID = 999L;
//        int cookID = 2;
//
//        when(cookDashboardService.markOrderAsPickedUp(orderID, cookID)).thenReturn(false);
//        mockMvc.perform(put("/api/orders/{orderID}/cook/{cookID}/pickup", orderID, cookID).with(csrf()))
//                .andExpect(status().isNotFound());
//    }
//
//    @Test
//    void updateItemPreparedSuccessfulReturnsNoContent() throws Exception {
//        long orderID = 1L;
//        long itemID = 10L;
//
//        when(cookDashboardService.updateItemPrepared(itemID, orderID, true)).thenReturn(true);
//        mockMvc.perform(put("/api/orders/{orderID}/items/{itemID}/prepared", orderID, itemID)
//                        .param("prepared", "true").with(csrf())).andExpect(status().isNoContent());
//
//        verify(cookDashboardService).updateItemPrepared(itemID, orderID, true);
//    }
//
//    @Test
//    void updateItemPreparedMissingItemReturnsNotFound() throws Exception {
//        long orderID = 1L;
//        long itemID = 999L;
//
//        when(cookDashboardService.updateItemPrepared(itemID, orderID, true)).thenReturn(false);
//        mockMvc.perform(put("/api/orders/{orderID}/items/{itemID}/prepared", orderID, itemID)
//                        .param("prepared", "true").with(csrf())).andExpect(status().isNotFound());
//    }
//
//    @Test
//    void getCompletedOrderCountReturnsCount() throws Exception {
//        int cookID = 1;
//        LocalDateTime start = LocalDateTime.of(2026, 9, 1, 0, 0);
//        LocalDateTime end = LocalDateTime.of(2026, 10, 1, 0, 0);
//
//        when(cookDashboardService.getCompletedOrderCountBetween(cookID, start, end)).thenReturn(4L);
//        mockMvc.perform(get("/api/orders/cook/{cookID}/completed/count", cookID)
//                        .param("start", start.toString()).param("end", end.toString()))
//                .andExpect(status().isOk()).andExpect(content().string("4"));
//
//        verify(cookDashboardService).getCompletedOrderCountBetween(cookID, start, end);
//    }
//
//    @Test
//    void getEarningsReturnsAmount() throws Exception {
//        int cookID = 1;
//        LocalDateTime start = LocalDateTime.of(2026, 9, 1, 0, 0);
//        LocalDateTime end = LocalDateTime.of(2026, 10, 1, 0, 0);
//        BigDecimal earnings = new BigDecimal("250.50");
//
//        when(cookDashboardService.getEarningsBetween(cookID, start, end)).thenReturn(earnings);
//        mockMvc.perform(get("/api/orders/cook/{cookID}/earnings", cookID)
//                        .param("start", start.toString()).param("end", end.toString()))
//                .andExpect(status().isOk()).andExpect(content().string("250.50"));
//
//        verify(cookDashboardService).getEarningsBetween(cookID, start, end);
//    }
//
//    @Test
//    void getOrderHistoryReturnsOk() throws Exception {
//        int cookID = 1;
//
//        when(cookDashboardService.getLastTenHistoryOrders(cookID)).thenReturn(List.of());
//        mockMvc.perform(get("/api/orders/cook/{cookID}/history", cookID))
//                .andExpect(status().isOk()).andExpect(content().json("[]"));
//
//        verify(cookDashboardService).getLastTenHistoryOrders(cookID);
//    }
//
//    private Order createOrder(long id) {
//        return new Order(
//                id,
//                "accepted",
//                "newOrder",
//                2,
//                Date.valueOf("2026-09-20"),
//                Time.valueOf("18:00:00"),
//                Time.valueOf("14:00:00"),
//                35.50,
//                1,
//                2,
//                null
//        );
//    }
//}