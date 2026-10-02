package au.edu.rmit.sept.webapp.mealListing.internal;


import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ListingWithCook extends Listing {
    private int cookId;
    private String firstName;
    private String lastName;
    private String cuisines; //this is actually JSON
    private double rating;
    private String bio;

}
