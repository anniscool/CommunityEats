package au.edu.rmit.sept.webapp.reviewRatings.internal;


import java.util.List;

public interface reviewRatingsRepository {
    int addReviewRating(ReviewRating reviewRatings);
    List<ReviewRating> getAllReviewRatings();
    String updateReviewRating(ReviewRating reviewRating);
    //dont need this
    //int deleteReviewRatingById(int id);
    List<ReviewRating> getReviewRatingByCookId(int id);
    List<ReviewRating> getReviewRatingByBuyerId(int id);
    List<ReviewRating> getReviewRatingsByMealId(int id);
    ReviewRating getReviewRatingById(int id);

}

