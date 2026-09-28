package au.edu.rmit.sept.webapp.reviewRatings.repositories;

import au.edu.rmit.sept.webapp.reviewRatings.models.ReviewRating;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class ReviewRatingsRepositoryImpl implements ReviewRatingsRepository {
    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public int addReviewRating(ReviewRating reviewRatings) {

          return 1;
    }

    @Override
    public String updateReviewRating(ReviewRating reviewRating) {
        return "placeholder";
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

}
