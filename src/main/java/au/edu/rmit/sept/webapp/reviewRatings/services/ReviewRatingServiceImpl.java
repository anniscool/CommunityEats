package au.edu.rmit.sept.webapp.reviewRatings.services;

import au.edu.rmit.sept.webapp.orderPickup.repositories.BuyerDashRepository;
import au.edu.rmit.sept.webapp.reviewRatings.repositories.*;
import au.edu.rmit.sept.webapp.reviewRatings.models.ReviewRating;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class ReviewRatingServiceImpl implements ReviewRatingService {


    private ReviewRatingsRepository repository;

    @Autowired
    public ReviewRatingServiceImpl(ReviewRatingsRepository repository) {
        this.repository = repository;
    }


}
