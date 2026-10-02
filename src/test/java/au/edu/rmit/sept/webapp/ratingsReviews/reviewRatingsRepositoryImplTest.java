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
//    @Test
//    void updateRating(){
//        ReviewRating newReviewRating = new ReviewRating();
//        LocalDate date = LocalDate.now();
//
//        newReviewRating.setId(1);
//        newReviewRating.setBuyerId(2);
//        newReviewRating.setCookId(1);
//        newReviewRating.setOrderId(1);
//        newReviewRating.setDatePosted(date);
//        newReviewRating.setOrderId(1001);
//        newReviewRating.setReview("Absolutely delicious! The chicken was tender and full of flavour.");
//        newReviewRating.setRating(4.9);
//
//        //update review to the repo
//        repo.updateReviewRating(newReviewRating);
//        assertEquals(4.9, repo.getReviewRatingById(1).getRating());
//    }
//
//    @Test
//    void updateReview(){
//        ReviewRating newReviewRating = new ReviewRating();
//        LocalDate date = LocalDate.now();
//        String newReview = "This is a new review!";
//
//        newReviewRating.setId(1);
//        newReviewRating.setBuyerId(2);
//        newReviewRating.setCookId(1);
//        newReviewRating.setOrderId(1);
//        newReviewRating.setDatePosted(date);
//        newReviewRating.setOrderId(1001);
//        newReviewRating.setReview(newReview);
//        newReviewRating.setRating(5);
//
//        //update review to the repo
//        repo.updateReviewRating(newReviewRating);
//        assertEquals(newReview, repo.getReviewRatingById(1).getReview());
//    }
//
//    @Test
//    void updateReviewRating(){
//        ReviewRating newReviewRating = new ReviewRating();
//        LocalDate date = LocalDate.now();
//        String newReview = "This is a new review!";
//        double newRating = 4.5;
//
//        newReviewRating.setId(1);
//        newReviewRating.setBuyerId(2);
//        newReviewRating.setCookId(1);
//        newReviewRating.setOrderId(1);
//        newReviewRating.setDatePosted(date);
//        newReviewRating.setOrderId(1001);
//        newReviewRating.setReview(newReview);
//        newReviewRating.setRating(newRating);
//
//        //update review to the repo
//        repo.updateReviewRating(newReviewRating);
//        assertAll(
//            () -> assertEquals(newReview, repo.getReviewRatingById(1).getReview()),
//            () -> assertEquals(newRating, repo.getReviewRatingById(1).getRating())
//        );
//    }

    @Test
    void updateReviewRatingWithDifferentBuyerId(){
        ReviewRating newReviewRating = new ReviewRating();
        LocalDate date = LocalDate.now();
        String newReview = "This is a new review!";
        double newRating = 4.5;
        int newBuyerId = 4;

        newReviewRating.setId(1);
        newReviewRating.setBuyerId(newBuyerId);
        newReviewRating.setCookId(1);
        newReviewRating.setOrderId(1);
        newReviewRating.setDatePosted(date);
        newReviewRating.setOrderId(1001);
        newReviewRating.setReview(newReview);
        newReviewRating.setRating(newRating);

        //expect reject update due to different buyer id than the original
        repo.updateReviewRating(newReviewRating);
        assertAll(
                () -> assertEquals("Absolutely delicious! The chicken was tender and full of flavour.", repo.getReviewRatingById(1).getReview()),
                () -> assertEquals(5, repo.getReviewRatingById(1).getRating())
        );
    }

    @Test
    void updateReviewRatingWithDifferentCookId(){
        ReviewRating newReviewRating = new ReviewRating();
        LocalDate date = LocalDate.now();
        String newReview = "This is a new review!";
        double newRating = 4.5;
        int newCookId = 27;

        newReviewRating.setId(1);
        newReviewRating.setBuyerId(2);
        newReviewRating.setCookId(newCookId);
        newReviewRating.setOrderId(1);
        newReviewRating.setDatePosted(date);
        newReviewRating.setOrderId(1001);
        newReviewRating.setReview(newReview);
        newReviewRating.setRating(newRating);

        //expect reject update due to different cook id than the original
        repo.updateReviewRating(newReviewRating);
        assertAll(
                () -> assertEquals("Absolutely delicious! The chicken was tender and full of flavour.", repo.getReviewRatingById(1).getReview()),
                () -> assertEquals(5, repo.getReviewRatingById(1).getRating())
        );
    }
}
