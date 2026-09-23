package au.edu.rmit.sept.webapp.reviewRatings.internal;

import java.time.LocalDateTime;

public class ReviewRating {
    int id;
    String review;
    double rating;
    int cookId;
    int buyerId;
    int mealListingId;
    LocalDateTime dateTime;
}
