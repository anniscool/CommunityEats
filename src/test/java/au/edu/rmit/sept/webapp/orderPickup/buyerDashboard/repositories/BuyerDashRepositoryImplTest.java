package au.edu.rmit.sept.webapp.orderPickup.buyerDashboard.repositories;

import javax.sql.DataSource;

import au.edu.rmit.sept.webapp.orderPickup.repositories.BuyerDashRepository;
import au.edu.rmit.sept.webapp.orderPickup.repositories.BuyerDashRepositoryImpl;
import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

//import au.edu.rmit.sept.webapp.models.Movie;

@SpringBootTest
public class BuyerDashRepositoryImplTest {

    @Autowired
    private Flyway flyway;

    @Autowired
    DataSource source;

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
        assertEquals(5, orders.size());
    }

    @Test
    void findByBuyerWithoutOrdersShouldBeEmpty() {
        // comes form default values in V1__insert_movies.sql
        var orders = this.repo.findAllByBuyerID(10L);
        assertEquals(0, orders.size());
    }

    @Test
    void findByBuyerWithOrdersShouldDisplay() {
        // comes form default values in V1__insert_movies.sql
        var orders = this.repo.findAllByBuyerID(10L);
        assertEquals(0, orders.size());
    }

//    @Test
//    void findById_should_returnEmptyOptional_when_notAvailable() {
//        // comes form default values in V1__insert_movies.sql
//        Optional<Movie> op = this.repo.findById(10L);
//        assertFalse(op.isPresent());
//    }
//
//    @Test
//    void create_should_addNewMoviesToDB() {
//        assertEquals(3, this.repo.findAll().size());
//        Movie m = this.repo.create(new Movie(-1L, "Goodfellas", 1990));
//
//        assertEquals(4, this.repo.findAll().size());
//        assertEquals(4, m.id());
//        assertEquals("Goodfellas", m.title());
//
//        Movie m2 = this.repo.findById(4L).get();
//        assertEquals("Goodfellas", m2.title());
//    }
//
//    @Test
//    void delete_should_removeMoviesFromDB() {
//        assertEquals(3, this.repo.findAll().size());
//        this.repo.deleteById(3L);
//        assertEquals(2, this.repo.findAll().size());
//    }
}