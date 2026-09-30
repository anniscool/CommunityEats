package au.edu.rmit.sept.webapp.reviewRatings.models;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class AverageMealRating {
    private int listingId;
    private double mealRating;
}
