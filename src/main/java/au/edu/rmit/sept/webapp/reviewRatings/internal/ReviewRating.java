package au.edu.rmit.sept.webapp.reviewRatings.internal;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ReviewRating {
    int id;
    String review;
    double rating;
    int cookId;
    int buyerId;
    int mealListingId;
    LocalDateTime dateTime;
}
