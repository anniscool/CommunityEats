package au.edu.rmit.sept.webapp.reviewRatings.models;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
//this actually is used for cooks as well im just too lazy too change name
public class AverageMealRating {
    private int listingId;
    private double mealRating;
}
