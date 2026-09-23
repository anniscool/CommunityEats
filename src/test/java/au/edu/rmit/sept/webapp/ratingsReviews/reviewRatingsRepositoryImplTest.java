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
import java.time.LocalDate;

@SpringBootTest
@Transactional //reverts database state after each test

public class reviewRatingsRepositoryImplTest {
    @Autowired
    reviewRatingsRepositoryImpl repo;

    //hannah's tests (for 'get' methods - ie, grabbing values from database)
    @Test
    void shouldReturnOneReviewById() {
        ReviewRating test = repo.getReviewRatingById(1);

        assertEquals(test.getReview(), "Absolutely delicious! The chicken was tender and full of flavour.");
        assertEquals(test.getRating(), 5);
        assertEquals(test.getDatePosted(), LocalDate.of(2026, 9, 11));
        assertEquals(test.getOrderId(), 1001);
    }

    @Test
    void shouldReturnAllReviews() {
        var reviews = repo.getAllReviewRatings();
        assertEquals(13, reviews.size());
    }

    @Test
    void shouldReturnAllReviewsForOneListing() {
        List<ReviewRating> results = repo.getReviewRatingsByMealId(1);
        assertEquals(results.size(), 2);
        assertEquals(results.get(0).getListingId(), 1);
        assertEquals(results.get(1).getListingId(), 1);

    }

    @Test
    void shouldReturnAllReviewsForOneCook() {
        List<ReviewRating> results = repo.getReviewRatingByCookId(1);
        assertEquals(results.size(), 10);

        for (int i = 0 ; i < results.size(); i++) {
            assertEquals(results.get(i).getCookId(), 1);
        }
    }

    @Test
    void shouldReturnAllReviewsFromOneBuyer() {
        List<ReviewRating> results = repo.getReviewRatingByBuyerId(2);
        assertEquals(results.size(), 7);

        for (int i = 0 ; i < results.size(); i++) {
            assertEquals(results.get(i).getBuyerId(), 2);
        }
    }

}
