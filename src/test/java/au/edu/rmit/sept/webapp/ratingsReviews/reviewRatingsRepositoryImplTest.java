package au.edu.rmit.sept.webapp.ratingsReviews;

import au.edu.rmit.sept.webapp.reviewRatings.models.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.Optional;
import javax.sql.DataSource;

import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import au.edu.rmit.sept.webapp.mealListing.internal.*;
import au.edu.rmit.sept.webapp.reviewRatings.repositories.reviewRatingsRepositoryImpl;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.transaction.annotation.Transactional;

import static org.mockito.ArgumentMatchers.any;
import java.util.ArrayList;
import java.util.List;

@SpringBootTest
@Transactional //reverts database state after each test

public class reviewRatingsRepositoryImplTest {
    @Autowired
    reviewRatingsRepositoryImpl repo;

    //hannah's tests (for 'get' methods - ie, grabbing values from database)
    @Test
    void shouldReturnOneReviewById() {

    }

    @Test
    void shouldReturnAllReviews() {
        var reviews = repo.getAllReviewRatings();
        assertEquals(13, reviews.size());
    }

    @Test
    void shouldReturnAllReviewsForOneListing() {

    }

    @Test
    void shouldReturnAllReviewsForOneCook() {

    }

    @Test
    void shouldReturnAllReviewsFromOneBuyer() {

    }

}
