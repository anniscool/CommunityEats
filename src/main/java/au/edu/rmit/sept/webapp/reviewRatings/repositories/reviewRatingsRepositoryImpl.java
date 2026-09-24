package au.edu.rmit.sept.webapp.reviewRatings.repositories;

import au.edu.rmit.sept.webapp.reviewRatings.models.ReviewRating;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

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

}
