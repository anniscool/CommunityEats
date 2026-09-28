package au.edu.rmit.sept.webapp.orderPickup.buyerDashboard.repositories;

import au.edu.rmit.sept.webapp.orderPickup.models.OrderItem;
import au.edu.rmit.sept.webapp.orderPickup.repositories.BuyerDashRepositoryImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
@Transactional
public class BuyerDashRepositoryImplTest {

//    @Autowired
//    DataSource source;

//    @Autowired
//    JdbcTemplate jdbcTemplate;

    @Autowired
    private BuyerDashRepositoryImpl repo;


    /**
     * The default values are based on the items in the insert.sql file
     */

//    @BeforeEach
//    public void setUp() {
//        //flyway.migrate();
//        //jdbcTemplate.update("DELETE FROM Orders WHERE id=1001");
//        repo = new BuyerDashRepositoryImpl(source);
//    }

//    @AfterEach
//    public void tearDown() {
//        //flyway.clean();
//    }

    @Test
    void findAllShouldGetAllDefaultOrders() {
        var orders = repo.findAll();
        assertEquals(20, orders.size());
    }

    @Test
    void findByBuyerWithOrdersShouldGetAllOrders() {
        var orders = repo.findAllByBuyerID(2L);
        assertEquals(10, orders.size());
    }

    @Test
    void findByFakeBuyerWithoutOrdersShouldBeEmpty() {
        var orders = this.repo.findAllByBuyerID(10L);
        assertEquals(0, orders.size());
    }

    @Test
    void shouldFindOrderByID() {
        var order = repo.findById(1001L);
        assertNotNull(order);
    }

    @Test
    void shouldNotFindOrderByFakeID() {
        var order = repo.findById(1L);
        assertSame(Optional.empty(), order);
    }

    @Test
    void shouldCreateOrderItem() {
        assertEquals(2, repo.getAllCartItemsByBuyerID(2).size());
        OrderItem orderItem = new OrderItem(2000L, 2L, 1, "mock meal", 3, BigDecimal.valueOf(20.00),
                Date.valueOf("2026-12-31"), Time.valueOf("12:30:00"), false, 2);

        repo.createOrderItem(orderItem);
        assertEquals(3, repo.getAllCartItemsByBuyerID(2).size());
    }

    @Test
    // trigger a foreign key exception - Users Table
    void shouldNotCreateOrderItemWithFakeBuyerID() {
        assertEquals(0, repo.getAllCartItemsByBuyerID(1000).size());
        OrderItem orderItem = new OrderItem(2000L, 2L, 1, "mock meal", 3, BigDecimal.valueOf(20.00),
                Date.valueOf("2026-12-31"), Time.valueOf("12:30:00"), false, 1000);

        assertThrows(RuntimeException.class, () -> repo.createOrderItem(orderItem));
        assertEquals(0, repo.getAllCartItemsByBuyerID(1000).size());
    }

    @Test
    // trigger a foreign key exception - Listings Table
    void shouldNotCreateOrderItemWithFakeListingID() {
        assertEquals(2, repo.getAllCartItemsByBuyerID(2).size());
        OrderItem orderItem = new OrderItem(2000L, 2L, 1000, "mock meal", 3, BigDecimal.valueOf(20.00),
                Date.valueOf("2026-12-31"), Time.valueOf("12:30:00"), false, 2);

        assertThrows(RuntimeException.class, () -> repo.createOrderItem(orderItem));
        assertEquals(2, repo.getAllCartItemsByBuyerID(2).size());
    }

    @Test
    void shouldGetAllCartItemsByValidBuyerID() {
        assertEquals(2, repo.getAllCartItemsByBuyerID(2).size());
    }

    @Test
    void shouldGetNoCartItemsByInvalidBuyerID() {
        assertEquals(0, repo.getAllCartItemsByBuyerID(1000).size());
    }

//    @Test
//    void getAllCurrentOrderDetailsShouldReturnUpcomingOrdersOnly() {
//        var orders = repo.getAllCurrentOrderData(2L);
//        assertEquals(2, orders.size());
//    }
//
//    @Test
//    void getAllPastOrderDetailsShouldReturnUpcomingOrdersOnly() {
//        var orders = repo.getAllPastOrderData(2L);
//        assertEquals(4, orders.size());
//    }
//
//    @Test
//    void shouldCreateOrder() {
//        assertEquals(12, this.repo.findAll().size());
//        var order = new Order(-1L, OrderStatus.valueOf("unconfirmed").name(),
//                CookStatus.NEW_ORDER.getDatabaseValue(), Date.valueOf("2026-09-17"),
//                Time.valueOf(LocalTime.of(11, 0)), Time.valueOf(LocalTime.of(13, 45)),
//                30.00, 1, 2);
//        this.repo.create(order);
//        assertEquals(13, this.repo.findAll().size());
//    }

    @Test
    void shouldDeleteValidOrder() {
        assertEquals(20, repo.findAll().size());
        repo.delete(1002L);
        assertEquals(19, repo.findAll().size());
    }

    @Test
    void shouldNotDeleteInvalidOrder() {
        assertEquals(20, repo.findAll().size());
        repo.delete(1000L);
        assertEquals(20, repo.findAll().size());
    }
}