package au.edu.rmit.sept.webapp.reviewRatings.repositories;

import au.edu.rmit.sept.webapp.reviewRatings.models.ReviewRating;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Repository
public class reviewRatingsRepositoryImpl implements reviewRatingsRepository {
    @Autowired
    JdbcTemplate jdbcTemplate;

      @Override
    public int addReviewRating(ReviewRating reviewRatings) {

          return 1;
    }

    @Override
    public List<ReviewRating> getAllReviewRatings() {
        List<ReviewRating> result = List.of();

        return result;
    }

    @Override
    public String updateReviewRating(ReviewRating reviewRating) {
        return "placeholder";
    }

    @Override
    public List<ReviewRating> getReviewRatingByCookId(int id) {
        List<ReviewRating> result = List.of();

        return result;
    }

    @Override
    public List<ReviewRating> getReviewRatingByBuyerId(int id) {
        List<ReviewRating> result = List.of();

        return result;
    }

    @Override
    public List<ReviewRating> getReviewRatingsByMealId(int id) {
        List<ReviewRating> result = List.of();

        return result;
    }

    @Override
    public ReviewRating getReviewRatingById(int id) {
        ReviewRating review = new ReviewRating();

        return review;
    }


    @Override
    // delete the corresponding review & rating ENTIRELY
    public void deleteRatingById(int id) {
          String query = "DELETE FROM Reviews WHERE id = ?;";
          jdbcTemplate.update(query, id);
    }

    @Override
    // just clear the review and keep the rating
    public void deleteReviewById(int id) {

        // get the review to be cleared
        String query = "SELECT * FROM Reviews WHERE id = ?;";
        List<ReviewRating> allResults = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(ReviewRating.class), id);

        // if the review doesn't exist, don't do anything
        if (allResults.isEmpty()) {
            throw new RuntimeException("Review not found: " + id);
        }

        // get the rating found
        ReviewRating review = allResults.getFirst();

        // get the dates to be compared
        // only if the review is submitted within the previous week, let the user delete it
        LocalDate currentDate = LocalDate.now();
        LocalDate reviewed = review.getDatePosted();

        // if the review has been posted more than a week ago, don't let them delete
        if (reviewed.plusWeeks(1).isBefore(currentDate)) {
            throw new RuntimeException("Review delete opportunity has expired: " + review.getDatePosted());
        }

        // it is ok for customers to delete their review
        // JUST clears the REVIEW
            // ratings MUST remain
        query = "UPDATE FROM Reviews SET review = NULL WHERE id = ?;";
        jdbcTemplate.update(query, id);
    }

}
