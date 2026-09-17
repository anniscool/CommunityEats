package au.edu.rmit.sept.webapp.mealListing;

import org.springframework.beans.factory.annotation.Autowired;
import java.util.Optional;
import javax.sql.DataSource;

import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import au.edu.rmit.sept.webapp.mealListing.internal.*;
import au.edu.rmit.sept.webapp.mealListing.internal.listingRepositoryImpl;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.springframework.dao.EmptyResultDataAccessException;

@SpringBootTest
public class ListingRepositoryImplTest {

//    @Autowired
//    DataSource source;

    @Autowired
    listingRepositoryImpl repo;

//    @BeforeEach
//    private void setUp() {
//        repo = new listingRepositoryImpl(source);
//    }

    //some of these tests are adapted from seb's web app coding notes
    @Test
    void getAllListingsShouldHaveDefaultValues() {
        var listings = repo.getAllListings();
        assertEquals(15, listings.size());
    }

    @Test
    void getAllListingsWithCooksShouldHaveDefaultValues() {

        SearchFilterSort dummy = new SearchFilterSort();
        var listings = repo.getListingsAndCooks(dummy);
        assertEquals(15, listings.size());
    }

    @Test
    void findByIdShouldReturnListing() throws Exception {
        Listing l = this.repo.getListingById(1);
        assertNotNull(l);
        assertEquals("Chicken Adobo", l.getName());
    }

    @Test
    void findByIdShouldThrowExceptionWithNonExistentId() throws Exception {
        assertThrows(EmptyResultDataAccessException.class, () -> {
            Listing l = this.repo.getListingById(10000);
        });
    }

//    @Test
//    void findListingByCookIdShouldReturnListing() throws Exception {
//        Listing l = this.repo.getListingsByCookId()
//    }

    //TODO: add new listing, update it, delete it

}
