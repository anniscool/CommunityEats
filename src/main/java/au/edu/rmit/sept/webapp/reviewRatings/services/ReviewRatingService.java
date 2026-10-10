package au.edu.rmit.sept.webapp.reviewRatings.services;

import au.edu.rmit.sept.webapp.reviewRatings.models.ReviewRating;

import java.util.List;
import java.util.Map;

public interface ReviewRatingService {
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
    void createReviewRating(int buyerId, long orderItemId, double rating, String review);
    ReviewRating getReviewByOrderIdAndListingId(long orderId, long listingId);
}
