package au.edu.rmit.sept.webapp.reviewRatings.services;

import au.edu.rmit.sept.webapp.orderPickup.repositories.BuyerDashRepository;
import au.edu.rmit.sept.webapp.reviewRatings.repositories.*;
import au.edu.rmit.sept.webapp.reviewRatings.models.ReviewRating;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReviewRatingServiceImpl implements ReviewRatingService {

    private ReviewRatingsRepository repository;

    @Autowired
    public ReviewRatingServiceImpl(ReviewRatingsRepository repository) {
        this.repository = repository;
    }

    @Override
    public int addReviewRating(ReviewRating reviewRatings) {
        return repository.addReviewRating(reviewRatings);
    }

    @Override
    public List<ReviewRating> getAllReviewRatings() {
        return repository.getAllReviewRatings();
    }

    @Override
    public String updateReviewRating(ReviewRating reviewRating) {
        return repository.updateReviewRating(reviewRating);
    }

    @Override
    public void deleteRatingById(int id) {
        repository.deleteRatingById(id);
    }

    @Override
    public void deleteReviewById(int id) {
        repository.deleteReviewById(id);
    }

    @Override
    public List<ReviewRating> getReviewRatingByCookId(int id) {
        return repository.getReviewRatingByCookId(id);
    }

    @Override
    public List<ReviewRating> getReviewRatingByBuyerId(int id) {
        return repository.getReviewRatingByBuyerId(id);
    }

    @Override
    public List<ReviewRating> getReviewRatingsByMealId(int id) {
        return repository.getReviewRatingsByMealId(id);
    }

    @Override
    public ReviewRating getReviewRatingById(int id) {
        return repository.getReviewRatingById(id);
    }

    @Override
    public Map<Integer, Double> getAllMealListingAverageRatings() {
        return repository.getAllMealListingAverageRatings();
    }

    @Override
    public Map<Integer, Double> getAllCookAverageRatings() {
        return repository.getAllCookAverageRatings();
    }

    @Override
    public ReviewRating getReviewByOrderIdAndListingId(long orderId, long listingId) {
        return repository.getReviewByOrderIdAndListingId(orderId, listingId);
    }
}
