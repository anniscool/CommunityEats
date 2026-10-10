package au.edu.rmit.sept.webapp.reviewRatings.repositories;

import au.edu.rmit.sept.webapp.mealListing.models.Listing;
import au.edu.rmit.sept.webapp.reviewRatings.models.*;
import au.edu.rmit.sept.webapp.userManagement.repositories.ReturningUserRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

import static java.lang.Integer.parseInt;

@Repository
public class ReviewRatingsRepositoryImpl implements ReviewRatingsRepository {
    @Autowired
    JdbcTemplate jdbcTemplate;

    @Autowired
    private ReturningUserRepository userRepository;

    public static final int MAX_REVIEW_LENGTH = 2048;

    // adds ReviewRating for an order (item specific)
    @Override
    public int addReviewRating(ReviewRating reviewRatings) {

        // validate rating
        double rating = reviewRatings.getRating();

        if (!Double.isFinite(rating) || rating < 1 || rating > 5) {
            throw new IllegalArgumentException(
                    "Rating must be between 1 and 5"
            );
        }

        // validate review length
        if (reviewRatings.getReview() != null &&
                reviewRatings.getReview().length() > MAX_REVIEW_LENGTH) {
            throw new IllegalArgumentException(
                    "Review exceeds maximum character length"
            );
        }

        // check buyer, order, item, listing and cook eligibility
        String validationQuery = """
            SELECT COUNT(*)
            FROM OrderItems oi
            JOIN Orders o ON oi.orderID = o.id
            JOIN Listings l ON oi.listingID = l.id
            JOIN Users u ON o.buyerID = u.id
            WHERE oi.id = ?
            AND oi.orderID = ?
            AND oi.buyerID = ?
            AND oi.listingID = ?
            AND o.buyerID = ?
            AND l.cookId = ?
            AND u.userType = 'buyer'
            AND o.orderStatus = 'accepted'
            AND o.cookStatus = 'pickedUp'
            """;

        Integer validOrder = jdbcTemplate.queryForObject(
                validationQuery,
                Integer.class,
                reviewRatings.getOrderItemId(),
                reviewRatings.getOrderId(),
                reviewRatings.getBuyerId(),
                reviewRatings.getListingId(),
                reviewRatings.getBuyerId(),
                reviewRatings.getCookId()
        );

        if (validOrder == null || validOrder == 0) {
            throw new IllegalArgumentException(
                    "Invalid buyer, order, listing or order status"
            );
        }

        // check whether buyer already reviewed this order item
        if (reviewRatingExistsForOrderItem(
                reviewRatings.getBuyerId(),
                reviewRatings.getOrderItemId())) {
            throw new IllegalArgumentException(
                    "Review already exists for this order item"
            );
        }

        // insert valid review
        String sql = """
            INSERT INTO Reviews
            (review, rating, cookId, buyerId, orderId,
             orderItemId, listingId, datePosted)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        return jdbcTemplate.update(
                sql,
                reviewRatings.getReview(),
                reviewRatings.getRating(),
                reviewRatings.getCookId(),
                reviewRatings.getBuyerId(),
                reviewRatings.getOrderId(),
                reviewRatings.getOrderItemId(),
                reviewRatings.getListingId(),
                LocalDate.now()
        );
    }

    // checks whether a review already exists for an order item
    @Override
    public boolean reviewRatingExistsForOrderItem(int buyerId, long orderItemId) {
        String sql = """
        SELECT COUNT(*)
        FROM Reviews
        WHERE buyerId = ? AND orderItemId = ?
        """;

        Integer count = jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                buyerId,
                orderItemId
        );

        return count != null && count > 0;
    }

    @Override
    public List<ReviewRating> getAllReviewRatings() {
        String selectQuery = "select r.id, r.review, r.rating, r.cookID, r.buyerID, r.orderID, r.orderItemID, " +
                             "r.listingID, r.datePosted, u.firstName AS buyerFirstName, u.lastName AS buyerLastName " +
                             "from reviews r join users u on r.buyerid = u.id";
        List<ReviewRating> result = jdbcTemplate.query(selectQuery, BeanPropertyRowMapper.newInstance(ReviewRating.class));

        return result;
    }

    @Override
    public Map<Integer, Double> getAllMealListingAverageRatings() {
        String query = "select l.id as listingid, coalesce(avg(r.rating), -1) as mealRating " + //for all listings that have no reviews, set the double to -1
                "from listings l " +
                "left join reviews r " +
                "on l.id = r.listingID " + //get all reviews from database, grouping by meal listing id and averaging the review values
                "group by l.id";

        //convert to map to access easier in frontend
        List<AverageMealRating> queryResult = jdbcTemplate.query(query, BeanPropertyRowMapper.newInstance(AverageMealRating.class));
        Map<Integer, Double> result = queryResult.stream().collect(Collectors.toMap(AverageMealRating::getListingId, AverageMealRating::getMealRating));

        return result;
    }

    @Override
    public Map<Integer, Double> getAllCookAverageRatings() {
        //this actually gets all user ratings, including buyers. but buyers are set to -1 and are never seen.
        String query = "select c.id as listingId, coalesce(avg(r.rating), -1) as mealRating " + //for all listings that have no reviews, set the double to -1
                "from users c " +
                "left join reviews r " +
                "on c.id = r.cookId " + //get all reviews from database, grouping by meal listing id and averaging the review values
                "group by c.id";

        //convert to map to access easier in frontend
        List<AverageMealRating> queryResult = jdbcTemplate.query(query, BeanPropertyRowMapper.newInstance(AverageMealRating.class));

        //wording listingId and mealRating is actually incorrect here -- im js too lazy to make a new class
        Map<Integer, Double> result = queryResult.stream().collect(Collectors.toMap(AverageMealRating::getListingId, AverageMealRating::getMealRating));

        return result;
    }


    @Override
    public List<ReviewRating> getReviewRatingByCookId(int id) {
        String selectByIdQuery =  "select r.id, r.review, r.rating, r.cookID, r.buyerID, r.orderID, r.orderItemID, " +
                "r.listingID, r.datePosted, u.firstName AS buyerFirstName, u.lastName AS buyerLastName " +
                "from reviews r join users u on r.buyerid = u.id " +
                "where r.cookId = ?";
        List<ReviewRating> result = jdbcTemplate.query(selectByIdQuery, BeanPropertyRowMapper.newInstance(ReviewRating.class), id);

        return result;
    }

    @Override
    public List<ReviewRating> getReviewRatingByBuyerId(int id) {
        String selectByIdQuery = "select r.id, r.review, r.rating, r.cookID, r.buyerID, r.orderID, r.orderItemID, " +
                "r.listingID, r.datePosted, u.firstName AS buyerFirstName, u.lastName AS buyerLastName " +
                "from reviews r join users u on r.buyerid = u.id " +
                "where r.buyerId = ?";
        List<ReviewRating> result = jdbcTemplate.query(selectByIdQuery, BeanPropertyRowMapper.newInstance(ReviewRating.class), id);

        return result;
    }

    @Override
    public List<ReviewRating> getReviewRatingsByMealId(int id) {
        String selectByIdQuery = "select r.id, r.review, r.rating, r.cookID, r.buyerID, r.orderID, r.orderItemID, " +
                "r.listingID, r.datePosted, u.firstName AS buyerFirstName, u.lastName AS buyerLastName " +
                "from reviews r join users u on r.buyerid = u.id " +
                "where r.listingId = ?";
        List<ReviewRating> result = jdbcTemplate.query(selectByIdQuery, BeanPropertyRowMapper.newInstance(ReviewRating.class), id);

        return result;
    }

    @Override
    public ReviewRating getReviewRatingById(int id) {
        String selectQuery = "select r.id, r.review, r.rating, r.cookID, r.buyerID, r.orderID, r.orderItemID, " +
                "r.listingID, r.datePosted, u.firstName AS buyerFirstName, u.lastName AS buyerLastName " +
                "from reviews r join users u on r.buyerid = u.id " +
                "where r.id = ?";
        ReviewRating result = jdbcTemplate.queryForObject(selectQuery, BeanPropertyRowMapper.newInstance(ReviewRating.class), id);

        return result;
    }


    @Override
    // delete the corresponding review & rating ENTIRELY
    public void deleteRatingById(int id) {
          String query = "select r.id, r.review, r.rating, r.cookID, r.buyerID, r.orderID, r.orderItemID, " +
                  "r.listingID, r.datePosted, u.firstName AS buyerFirstName, u.lastName AS buyerLastName " +
                  "from reviews r join users u on r.buyerid = u.id " +
                  "WHERE r.id = ?;";
          List<ReviewRating> allResults = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(ReviewRating.class), id);

          // if the review doesn't exist, don't do anything
          if (allResults.isEmpty()) {
            throw new RuntimeException("Review not found: " + id);
          }

          // get the rating found
          ReviewRating review = allResults.get(0);

          // get the dates to be compared
          // only if the review is submitted within the previous week, let the user delete it
          LocalDate currentDate = LocalDate.now();
          LocalDate reviewed = review.getDatePosted();

          // if the review has been posted more than a week ago, don't let them delete
          if (reviewed.plusWeeks(1).isBefore(currentDate)) {
            throw new RuntimeException("Review delete opportunity has expired: " + review.getDatePosted());
          }

          // it is ok for customers to delete their review
          // deletes the entire thing
          query = "DELETE FROM Reviews WHERE id = ?;";
          jdbcTemplate.update(query, id);
    }

    @Override
    // just clear the review and keep the rating
    public void deleteReviewById(int id) {

        // get the review to be cleared
        String query = "select r.id, r.review, r.rating, r.cookID, r.buyerID, r.orderID, r.orderItemID, " +
                "r.listingID, r.datePosted, u.firstName AS buyerFirstName, u.lastName AS buyerLastName " +
                "from reviews r join users u on r.buyerid = u.id " +
                "WHERE r.id = ?;";
        List<ReviewRating> allResults = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(ReviewRating.class), id);

        // if the review doesn't exist, don't do anything
        if (allResults.isEmpty()) {
            throw new RuntimeException("Review not found: " + id);
        }

        // get the rating found
        ReviewRating review = allResults.get(0);

        // get the dates to be compared
        // only if the review is submitted within the previous week, let the user delete it
        LocalDate currentDate = LocalDate.now();
        LocalDate reviewed = review.getDatePosted();

        // if the review has been posted more than a week ago, don't let them delete
        if (reviewed.plusWeeks(1).isBefore(currentDate)) {
            throw new RuntimeException("Review delete opportunity has expired: " + review.getDatePosted());
        }

        // it is ok for customers to delete their review
        // JUST clears the REVIEW
            // ratings MUST remain
        query = "UPDATE Reviews SET review = NULL WHERE id = ?;";
        jdbcTemplate.update(query, id);
    }

    @Override
    public String updateReviewRating(ReviewRating reviewRating) {
        System.out.println("update review: " + reviewRating);

        //get id to be updated
        ReviewRating reviewRatingToBeUpdated = getReviewRatingById(reviewRating.getId());

        //if the cook id matches then proceed
        if (reviewRatingToBeUpdated.getCookId() == reviewRating.getCookId()){
                String updateQuery = "update Reviews set review = ?, rating = ? where id = ?";
                jdbcTemplate.update(updateQuery, reviewRating.getReview(), reviewRating.getRating(), reviewRating.getId());
        } else {
            throw new RuntimeException("Wrong cook id");
        }

        return "redirect:/search";
    }

    @Override
    public ReviewRating getReviewByOrderIdAndListingId(long orderId, long listingId){
        String query = "select id, rating, review, datePosted, orderItemId, buyerId, cookId from reviews where orderId = ? and listingid=?";
        ReviewRating reviewRating = jdbcTemplate.queryForObject(query, BeanPropertyRowMapper.newInstance(ReviewRating.class), orderId, listingId);
        if (reviewRating == null){
            return null;
        }
        return reviewRating;
    }

}


