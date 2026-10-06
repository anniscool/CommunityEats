package au.edu.rmit.sept.webapp.ratingsReviews;

import au.edu.rmit.sept.webapp.reviewRatings.models.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Date;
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

        assertEquals("Absolutely delicious! The chicken was tender and full of flavour.", test.getReview());
        assertEquals(5, test.getRating());
        assertEquals(LocalDate.of(2026, 9, 11), test.getDatePosted());
        assertEquals(1001, test.getOrderId());
    }

    @Test
    void shouldReturnAllReviews() {
        var reviews = repo.getAllReviewRatings();
        assertEquals(19, reviews.size());
    }

    @Test
    void shouldReturnAllReviewsForOneListing() {
        List<ReviewRating> results = repo.getReviewRatingsByMealId(1);
        assertEquals(2, results.size());
        assertEquals(1, results.get(0).getListingId());
        assertEquals(1, results.get(1).getListingId());

    }

    @Test
    void shouldReturnAllReviewsForOneCook() {
        List<ReviewRating> results = repo.getReviewRatingByCookId(1);
        assertEquals(15, results.size());

        for (int i = 0 ; i < results.size(); i++) {
            assertEquals(1, results.get(i).getCookId());
        }
    }

    @Test
    void shouldReturnAllReviewsFromOneBuyer() {
        List<ReviewRating> results = repo.getReviewRatingByBuyerId(3);
        assertEquals(10, results.size());

        for (int i = 0 ; i < results.size(); i++) {
            assertEquals(3, results.get(i).getBuyerId());
        }
    }

    // ananya's tests  -----------------------------------------------------------------
    @Test
    void shouldDeleteReviewById() {
        assertEquals(19, repo.getAllReviewRatings().size());
        repo.deleteReviewById(13);
        assertNull(repo.getReviewRatingById(13).getReview());
        assertEquals(19, repo.getAllReviewRatings().size());
    }

    @Test
    void shouldNotDeleteReviewByIdOlderThanWeekOld() {
        assertEquals(19, repo.getAllReviewRatings().size());
        assertThrows(RuntimeException.class, () -> repo.deleteReviewById(1));
        assertEquals(19, repo.getAllReviewRatings().size());
    }

    @Test
    void shouldNotDeleteReviewByInvalidId() {
        assertEquals(19, repo.getAllReviewRatings().size());
        assertThrows(RuntimeException.class, () -> repo.deleteReviewById(-200));
        assertEquals(19, repo.getAllReviewRatings().size());
    }

    @Test
    void shouldDeleteRatingById() {
        assertEquals(19, repo.getAllReviewRatings().size());
        repo.deleteRatingById(13);
        assertEquals(18, repo.getAllReviewRatings().size());
    }

    @Test
    void shouldNotDeleteRatingByIdOlderThanWeekOld() {
        assertEquals(19, repo.getAllReviewRatings().size());
        assertThrows(RuntimeException.class, () -> repo.deleteRatingById(1));
        assertEquals(19, repo.getAllReviewRatings().size());
    }

    @Test
    void shouldNotDeleteRatingByInvalidId() {
        assertEquals(19, repo.getAllReviewRatings().size());
        assertThrows(RuntimeException.class, () -> repo.deleteRatingById(-200));
        assertEquals(19, repo.getAllReviewRatings().size());
    }

    //Anna's update test
    @Test
    void updateRating(){
        double newRating = 4.5;
        ReviewRating reviewRatingToUpdate = repo.getReviewRatingById(1);
        reviewRatingToUpdate.setRating(newRating);

        //update review to the repo
        repo.updateReviewRating(reviewRatingToUpdate);
        assertEquals(4.5, repo.getReviewRatingById(1).getRating());
    }

    @Test
    void updateReview(){
        String newReview = "This is a new review!";

        ReviewRating reviewRatingToUpdate = repo.getReviewRatingById(1);
        reviewRatingToUpdate.setReview(newReview);

        //update review to the repo
        repo.updateReviewRating(reviewRatingToUpdate);
        assertEquals(newReview, repo.getReviewRatingById(1).getReview());
    }

    @Test
    void updateReviewRating(){
        String newReview = "This is a new review!";
        double newRating = 4.5;

        ReviewRating reviewRatingToUpdate = repo.getReviewRatingById(1);
        reviewRatingToUpdate.setReview(newReview);
        reviewRatingToUpdate.setRating(newRating);

        //update review to the repo
        repo.updateReviewRating(reviewRatingToUpdate);

        assertAll(
            () -> assertEquals(newReview, repo.getReviewRatingById(1).getReview())
            ,() -> assertEquals(newRating, repo.getReviewRatingById(1).getRating())
        );
    }

    @Test
    void updateReviewRatingWithDifferentCookId(){
        String newReview = "This is a new review!";
        double newRating = 4.5;
        int newCookId = 27;

        ReviewRating reviewRatingToUpdate = repo.getReviewRatingById(1);
        reviewRatingToUpdate.setReview(newReview);
        reviewRatingToUpdate.setRating(newRating);
        reviewRatingToUpdate.setCookId(newCookId);

        //expect reject update due to different cook id than the original
        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> repo.updateReviewRating(reviewRatingToUpdate),
                "Expect to throw but didn't"
        );

        assertTrue(thrown.getMessage().contains("Wrong cook id"));
    }
}
