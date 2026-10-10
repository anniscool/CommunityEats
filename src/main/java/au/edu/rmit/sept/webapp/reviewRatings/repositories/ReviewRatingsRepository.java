package au.edu.rmit.sept.webapp.reviewRatings.repositories;


import au.edu.rmit.sept.webapp.reviewRatings.models.*;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Map;

public interface ReviewRatingsRepository {
    int addReviewRating(ReviewRating reviewRatings);
    boolean reviewRatingExistsForOrderItem(int buyerId, long orderItemId);
    List<ReviewRating> getAllReviewRatings();
    String updateReviewRating(ReviewRating reviewRating);
    void deleteRatingById(int id);
    void deleteReviewById(int id);
    List<ReviewRating> getReviewRatingByCookId(int id);
    List<ReviewRating> getReviewRatingByBuyerId(int id);
    List<ReviewRating> getReviewRatingsByMealId(int id);
    ReviewRating getReviewRatingById(int id);
    Map<Integer, Double> getAllMealListingAverageRatings();
    Map<Integer, Double> getAllCookAverageRatings();
    ReviewRating getReviewByOrderIdAndListingId(long orderId, long listingId);
    }

