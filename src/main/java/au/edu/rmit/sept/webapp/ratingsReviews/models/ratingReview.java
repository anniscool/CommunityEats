package au.edu.rmit.sept.webapp.ratingsReviews.models;
import java.time.LocalTime;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ratingReview {
    //each object must have a rating. a review is optional though.
    private int id;
    private int rating;
    private String review;
    LocalDate datePosted;
    private long orderItemID;
    private int buyerID;
}
