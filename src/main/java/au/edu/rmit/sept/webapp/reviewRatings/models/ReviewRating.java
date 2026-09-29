package au.edu.rmit.sept.webapp.reviewRatings.models;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter

//each object must have a rating. a review is optional though.
public class ReviewRating {
    private int id;
    private String review;
    private double rating;
    private int cookId;
    private int buyerId;
    private int orderId;
    private long orderItemId;
    private int listingId;
    private LocalDate datePosted;

    //these are received via join
    private String buyerFirstName;
    private String buyerLastName;
}