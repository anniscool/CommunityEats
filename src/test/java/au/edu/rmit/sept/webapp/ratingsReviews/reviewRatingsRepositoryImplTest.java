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
import au.edu.rmit.sept.webapp.reviewRatings.repositories.ReviewRatingsRepositoryImpl;
import org.springframework.jdbc.core.JdbcTemplate;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

@SpringBootTest
@Transactional //reverts database state after each test

public class reviewRatingsRepositoryImplTest {
    @Autowired
    ReviewRatingsRepositoryImpl repo;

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

    //ananya's tests
    @Test
    void shouldDeleteReviewById() {
        assertEquals(13, repo.getAllReviewRatings().size());
        repo.deleteReviewById(13);
        assertNull(repo.getReviewRatingById(13).getReview());
        assertEquals(13, repo.getAllReviewRatings().size());
    }

    @Test
    void shouldNotDeleteReviewByIdOlderThanWeekOld() {
        assertEquals(13, repo.getAllReviewRatings().size());
        assertThrows(RuntimeException.class, () -> repo.deleteReviewById(1));
        assertEquals(13, repo.getAllReviewRatings().size());
    }

    @Test
    void shouldNotDeleteReviewByInvalidId() {
        assertEquals(13, repo.getAllReviewRatings().size());
        assertThrows(RuntimeException.class, () -> repo.deleteReviewById(-200));
        assertEquals(13, repo.getAllReviewRatings().size());
    }

    @Test
    void shouldDeleteRatingById() {
        assertEquals(13, repo.getAllReviewRatings().size());
        repo.deleteRatingById(13);
        assertEquals(12, repo.getAllReviewRatings().size());
    }

    @Test
    void shouldNotDeleteRatingByIdOlderThanWeekOld() {
        assertEquals(13, repo.getAllReviewRatings().size());
        assertThrows(RuntimeException.class, () -> repo.deleteRatingById(1));
        assertEquals(13, repo.getAllReviewRatings().size());
    }

    @Test
    void shouldNotDeleteRatingByInvalidId() {
        assertEquals(13, repo.getAllReviewRatings().size());
        assertThrows(RuntimeException.class, () -> repo.deleteRatingById(-200));
        assertEquals(13, repo.getAllReviewRatings().size());
    }

}
