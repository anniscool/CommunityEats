package au.edu.rmit.sept.webapp.reviewRatings.internal;


import java.util.List;

public interface reviewRatingsRepository {
    int addReviewRating(ReviewRating reviewRatings);
    List<ReviewRating> getAllReviewRatings();
    ReviewRating getReviewRatingByMealId(int id);
    String updateReviewRating(ReviewRating reviewRating);
    int deleteReviewRatingById(int id);
    List<ReviewRating> getListingsByCookId(int id);
}

