//package au.edu.rmit.sept.webapp.orderPickup.cookDashboard;
//
//import au.edu.rmit.sept.webapp.orderPickup.models.CookStatus;
//import au.edu.rmit.sept.webapp.orderPickup.models.Order;
//import au.edu.rmit.sept.webapp.orderPickup.models.OrderItem;
//
//import au.edu.rmit.sept.webapp.orderPickup.repositories.CookDashboardRepository;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.jdbc.core.JdbcTemplate;
//
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//import java.util.Arrays;
//import java.util.List;
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//@SpringBootTest
//class CookDashboardRepositoryTests {
//
//    @Autowired
//    private CookDashboardRepository repo;
//
//    @Autowired
//    private JdbcTemplate jdbcTemplate;
//
//    @BeforeEach
//    void resetTestData() {
//        jdbcTemplate.update("""
//            UPDATE Orders
//            SET cookStatus = 'newOrder',
//                completedAt = NULL
//            WHERE id = 1004
//        """);
//
//        jdbcTemplate.update("""
//            UPDATE OrderItems
//            SET prepared = FALSE
//            WHERE orderID = 1003
//        """);
//    }
//
//    @Test
//    void findByIdShouldReturnOrder() {
//        Order order = repo.findById(1001L).orElse(null);
//
//        assertNotNull(order);
//        assertEquals(1001L, order.getId());
//    }
//
//    @Test
//    void findByIdShouldReturnEmptyWhenOrderDoesNotExist() {
//        Optional<Order> order = repo.findById(99999L);
//
//        assertTrue(order.isEmpty());
//    }
//
//    @Test
//    void findActiveOrdersByCookIDShouldReturnOrders() {
//        List<Order> orders = repo.findActiveOrdersByCookID(1);
//
//        assertNotNull(orders);
//        assertFalse(orders.isEmpty());
//
//        // current seed data:
//        // 1001, 1002, 1004, 1006, 1007, 1008, 1010
//        assertEquals(7, orders.size());
//    }
//
//    @Test
//    void findActiveOrdersByInvalidCookIDShouldReturnEmptyList() {
//        List<Order> orders = repo.findActiveOrdersByCookID(999);
//
//        assertNotNull(orders);
//        assertTrue(orders.isEmpty());
//    }
//
//    @Test
//    void findByCookIDAndStatusShouldReturnPreparingOrders() {
//        CookStatus preparing = getStatus("preparing");
//        List<Order> orders = repo.findByCookIDAndStatus(1, preparing);
//
//        assertNotNull(orders);
//        // 1001, 1006 and 1010 are preparing
//        assertEquals(3, orders.size());
//    }
//
//    @Test
//    void findByCookIDAndStatusShouldReturnEmptyForInvalidCook() {
//        CookStatus preparing = getStatus("preparing");
//        List<Order> orders = repo.findByCookIDAndStatus(999, preparing);
//
//        assertTrue(orders.isEmpty());
//    }
//
//    @Test
//    void findItemsByOrderIDShouldReturnItems() {
//        List<OrderItem> items = repo.findItemsByOrderID(1003L);
//
//        assertNotNull(items);
//        assertEquals(1, items.size());
//    }
//
//    @Test
//    void findItemsByInvalidOrderIDShouldReturnEmptyList() {
//        List<OrderItem> items = repo.findItemsByOrderID(99999L);
//
//        assertNotNull(items);
//        assertTrue(items.isEmpty());
//    }
//
//    @Test
//    void countActiveOrdersShouldReturnCorrectCount() {
//        long count = repo.countActiveOrders(1);
//
//        assertEquals(7L, count);
//    }
//
//    @Test
//    void countActiveOrdersShouldReturnZeroForInvalidCook() {
//        long count = repo.countActiveOrders(999);
//
//        assertEquals(0L, count);
//    }
//
//    @Test
//    void countByCookStatusShouldReturnCorrectCount() {
//        CookStatus preparing = getStatus("preparing");
//        long count = repo.countByCookStatus(1, preparing);
//
//        assertEquals(3L, count);
//    }
//
//    @Test
//    void countPickedUpOrdersShouldReturnCorrectCount() {
//        CookStatus pickedUp = getStatus("pickedUp");
//        long count = repo.countByCookStatus(1, pickedUp);
//
//        assertEquals(2L, count);
//    }
//
//    @Test
//    void updateCookStatusShouldUpdateOrder() {
//        CookStatus preparing = getStatus("preparing");
//        int updated = repo.updateCookStatus(1004L, 1, preparing);
//
//        assertEquals(1, updated);
//
//        Order order = repo.findById(1004L).orElse(null);
//
//        assertNotNull(order);
//        assertEquals("PREPARING", order.getCookStatus());
//    }
//
//    @Test
//    void updateCookStatusShouldReturnZeroForInvalidOrder() {
//        CookStatus preparing = getStatus("preparing");
//        int updated = repo.updateCookStatus(99999L, 1, preparing);
//
//        assertEquals(0, updated);
//    }
//
//    @Test
//    void updateCookStatusShouldReturnZeroForWrongCook() {
//        CookStatus preparing = getStatus("preparing");
//        int updated = repo.updateCookStatus(1004L, 999, preparing);
//
//        assertEquals(0, updated);
//    }
//
//    @Test
//    void updateItemPreparedShouldUpdateItem() {
//        List<OrderItem> items = repo.findItemsByOrderID(1003L);
//
//        assertFalse(items.isEmpty());
//
//        OrderItem item = items.get(0);
//        int updated = repo.updateItemPrepared(item.getId(), 1003L, true);
//
//        assertEquals(1, updated);
//
//        List<OrderItem> updatedItems = repo.findItemsByOrderID(1003L);
//        OrderItem updatedItem = updatedItems.stream()
//                .filter(i -> i.getId() == item.getId())
//                .findFirst()
//                .orElse(null);
//
//        assertNotNull(updatedItem);
//        assertTrue(updatedItem.isPrepared());
//    }
//
//    @Test
//    void updateItemPreparedShouldReturnZeroForInvalidItem() {
//        int updated = repo.updateItemPrepared(99999L, 1003L, true);
//
//        assertEquals(0, updated);
//    }
//
//    @Test
//    void countCompletedBetweenShouldReturnCorrectCount() {
//        LocalDateTime start = LocalDateTime.of(2026, 9, 16, 0, 0);
//        LocalDateTime end = LocalDateTime.of(2026, 9, 18, 0, 0);
//        long count = repo.countCompletedBetween(1, start, end);
//
//        assertEquals(2L, count);
//    }
//
//    @Test
//    void countCompletedBetweenShouldReturnZeroWhenNoneFound() {
//        LocalDateTime start = LocalDateTime.of(2020, 1, 1, 0, 0);
//        LocalDateTime end = LocalDateTime.of(2020, 2, 1, 0, 0);
//        long count = repo.countCompletedBetween(1, start, end);
//
//        assertEquals(0L, count);
//    }
//
//    @Test
//    void getEarningsBetweenShouldReturnCorrectAmount() {
//        LocalDateTime start = LocalDateTime.of(2026, 9, 16, 0, 0);
//        LocalDateTime end = LocalDateTime.of(2026, 9, 18, 0, 0);
//        BigDecimal earnings = repo.getEarningsBetween(1, start, end);
//
//        // 1003 = $39
//        // 1009 = $25
//        assertEquals(0, new BigDecimal("64.00").compareTo(earnings));
//    }
//
//    @Test
//    void getEarningsBetweenShouldReturnZeroWhenNoOrdersFound() {
//        LocalDateTime start = LocalDateTime.of(2020, 1, 1, 0, 0);
//        LocalDateTime end = LocalDateTime.of(2020, 2, 1, 0, 0);
//        BigDecimal earnings = repo.getEarningsBetween(1, start, end);
//
//        assertEquals(0, BigDecimal.ZERO.compareTo(earnings));
//    }
//
//    @Test
//    void findLastTenHistoryOrdersShouldReturnHistory() {
//        List<Order> orders = repo.findLastTenHistoryOrders(1);
//
//        assertNotNull(orders);
//        assertFalse(orders.isEmpty());
//
//        assertEquals(3, orders.size());
//    }
//
//    @Test
//    void findLastTenHistoryOrdersShouldReturnEmptyForInvalidCook() {
//        List<Order> orders = repo.findLastTenHistoryOrders(999);
//
//        assertNotNull(orders);
//        assertTrue(orders.isEmpty());
//    }
//
//    @Test
//    void markAsPickedUpShouldUpdateOrder() {
//        LocalDateTime completedAt = LocalDateTime.of(2026, 9, 20, 15, 0);
//        int updated = repo.markAsPickedUp(1004L, 1, completedAt);
//
//        assertEquals(1, updated);
//
//        Order order = repo.findById(1004L).orElse(null);
//
//        assertNotNull(order);
//        assertEquals("PICKED_UP", order.getCookStatus());
//    }
//
//    private CookStatus getStatus(String databaseValue) {
//        return Arrays.stream(CookStatus.values())
//                .filter(status -> status.getDatabaseValue().equals(databaseValue))
//                .findFirst()
//                .orElseThrow();
//    }
//}