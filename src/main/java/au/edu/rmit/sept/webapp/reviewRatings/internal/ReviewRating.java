package au.edu.rmit.sept.webapp.reviewRatings.internal;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter

//each object must have a rating. a review is optional though.
public class ReviewRating {
    private int id;
    private String review;
    private double rating;
    private int cookId;
    private int buyerId;
    private long orderItemID;
    private LocalDate datePosted;
}