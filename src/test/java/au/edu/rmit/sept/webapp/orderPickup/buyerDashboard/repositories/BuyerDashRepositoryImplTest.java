package au.edu.rmit.sept.webapp.orderPickup.buyerDashboard.repositories;

import javax.sql.DataSource;

import au.edu.rmit.sept.webapp.orderPickup.models.CookStatus;
import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderStatus;
import au.edu.rmit.sept.webapp.orderPickup.repositories.BuyerDashRepository;
import au.edu.rmit.sept.webapp.orderPickup.repositories.BuyerDashRepositoryImpl;
import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.sql.Time;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
public class BuyerDashRepositoryImplTest {

    @Autowired
    private Flyway flyway;

    @Autowired
    DataSource source;

    //@MockBean
    BuyerDashRepository repo;


    /**
     * The default values are based on the items in the insert.sql file
     */

    @BeforeEach
    public void setUp() {
        flyway.migrate();
        repo = new BuyerDashRepositoryImpl(source);
    }

    @AfterEach
    public void tearDown() {
        flyway.clean();
    }

    @Test
    void findAllShouldGetAllDefaultOrders() {
        var orders = repo.findAll();
        assertEquals(14, orders.size());
    }

    @Test
    void findByBuyerWithoutOrdersShouldBeEmpty() {
        var orders = this.repo.findAllByBuyerID(10L);
        assertEquals(0, orders.size());
    }

    @Test
    void findByBuyerWithOrdersShouldGetAllOrders() {
        var orders = repo.findAllByBuyerID(2L);
        assertEquals(7, orders.size());
    }

    @Test
    void getAllCurrentOrderDetailsShouldReturnUpcomingOrdersOnly() {
        var orders = repo.getAllCurrentOrderData(2L);
        assertEquals(2, orders.size());
    }

    @Test
    void getAllPastOrderDetailsShouldReturnUpcomingOrdersOnly() {
        var orders = repo.getAllPastOrderData(2L);
        assertEquals(5, orders.size());
    }

//    @Test
//    void shouldCreateOrder() {
//        assertEquals(14, this.repo.findAll().size());
//        var order = new Order(-1L, OrderStatus.valueOf("unconfirmed").name(),
//                CookStatus.NEW_ORDER.getDatabaseValue(), 2, Date.valueOf("2026-09-17"),
//                Time.valueOf(LocalTime.of(11, 0)), Time.valueOf(LocalTime.of(13, 45)),
//                30.00, 1, 2);
//        this.repo.create(order);
//        assertEquals(15, this.repo.findAll().size());
//    }

    @Test
    void shouldDeleteOrder() {
        assertEquals(14, repo.findAll().size());
        repo.delete(1001L);
        assertEquals(13, repo.findAll().size());
    }
}