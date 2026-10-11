package au.edu.rmit.sept.webapp.reviewRatings.services;

import au.edu.rmit.sept.webapp.orderPickup.repositories.BuyerDashRepository;
import au.edu.rmit.sept.webapp.reviewRatings.repositories.*;
import au.edu.rmit.sept.webapp.reviewRatings.models.ReviewRating;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReviewRatingServiceImpl implements ReviewRatingService {

    private ReviewRatingsRepository repository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    public ReviewRatingServiceImpl(ReviewRatingsRepository repository) {
        this.repository = repository;
    }

    @Override
    public int addReviewRating(ReviewRating reviewRatings) {
        return repository.addReviewRating(reviewRatings);
    }

    @Override
    public boolean reviewRatingExistsForOrderItem(int buyerId, long orderItemId) {
        return repository.reviewRatingExistsForOrderItem(buyerId, orderItemId);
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
    // create ReviewRating for an order item
    @Override
    public void createReviewRating(int buyerId, long orderItemId, double rating, String review) {

        String query = """
            SELECT o.id AS orderId,
                   oi.listingID AS listingId,
                   l.cookId AS cookId
            FROM OrderItems oi
            JOIN Orders o ON oi.orderID = o.id
            JOIN Listings l ON oi.listingID = l.id
            WHERE oi.id = ?
            AND o.buyerID = ?
            """;

        List<ReviewRating> results = jdbcTemplate.query(
                query,
                (rs, rowNum) -> {
                    ReviewRating reviewRating = new ReviewRating();

                    reviewRating.setOrderId(rs.getInt("orderId"));
                    reviewRating.setOrderItemId(orderItemId);
                    reviewRating.setListingId(rs.getInt("listingId"));
                    reviewRating.setCookId(rs.getInt("cookId"));
                    reviewRating.setBuyerId(buyerId);

                    return reviewRating;
                },
                orderItemId,
                buyerId
        );

        if (results.isEmpty()) {
            throw new IllegalArgumentException(
                    "Order item does not belong to this buyer"
            );
        }

        ReviewRating reviewRating = results.get(0);

        reviewRating.setRating(rating);
        reviewRating.setReview(review);

        // insert through repository
        repository.addReviewRating(reviewRating);
    }
}
