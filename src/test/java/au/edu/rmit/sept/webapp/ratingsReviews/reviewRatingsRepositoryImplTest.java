//package au.edu.rmit.sept.webapp.ratingsReviews;
//
//import au.edu.rmit.sept.webapp.reviewRatings.models.*;
//import org.springframework.beans.factory.annotation.Autowired;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.boot.test.context.SpringBootTest;
//import au.edu.rmit.sept.webapp.reviewRatings.repositories.ReviewRatingsRepositoryImpl;
//
//import org.springframework.transaction.annotation.Transactional;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.ArgumentMatchers.any;
//
//import java.util.List;
//import java.time.LocalDate;
//import org.springframework.jdbc.core.JdbcTemplate;
//import java.time.LocalDateTime;
//
//@SpringBootTest
//@Transactional //reverts database state after each test
//
//public class reviewRatingsRepositoryImplTest {
//    @Autowired
//    ReviewRatingsRepositoryImpl repo;
//
//    @Autowired
//    private JdbcTemplate jdbcTemplate;
//
//    //hannah's tests (for 'get' methods - ie, grabbing values from database)
//    @Test
//    void shouldReturnOneReviewById() {
//        ReviewRating test = repo.getReviewRatingById(1);
//
//        assertEquals("Absolutely delicious! The chicken was tender and full of flavour.", test.getReview());
//        assertEquals(5, test.getRating());
//        assertEquals(LocalDate.of(2026, 9, 11), test.getDatePosted());
//        assertEquals(1001, test.getOrderId());
//    }
//
//    @Test
//    void shouldReturnAllReviews() {
//        var reviews = repo.getAllReviewRatings();
//        assertEquals(19, reviews.size());
//    }
//
//    @Test
//    void shouldReturnAllReviewsForOneListing() {
//        List<ReviewRating> results = repo.getReviewRatingsByMealId(1);
//        assertEquals(2, results.size());
//        assertEquals(1, results.get(0).getListingId());
//        assertEquals(1, results.get(1).getListingId());
//
//    }
//
//    @Test
//    void shouldReturnAllReviewsForOneCook() {
//        List<ReviewRating> results = repo.getReviewRatingByCookId(1);
//        assertEquals(15, results.size());
//
//        for (int i = 0 ; i < results.size(); i++) {
//            assertEquals(1, results.get(i).getCookId());
//        }
//    }
//
//    @Test
//    void shouldReturnAllReviewsFromOneBuyer() {
//        List<ReviewRating> results = repo.getReviewRatingByBuyerId(3);
//        assertEquals(10, results.size());
//
//        for (int i = 0 ; i < results.size(); i++) {
//            assertEquals(3, results.get(i).getBuyerId());
//        }
//    }
//
//    // ananya's tests  -----------------------------------------------------------------
//    @Test
//    void shouldDeleteReviewById() {
//        assertEquals(19, repo.getAllReviewRatings().size());
//        repo.deleteReviewById(13);
//        assertNull(repo.getReviewRatingById(13).getReview());
//        assertEquals(19, repo.getAllReviewRatings().size());
//    }
//
//    @Test
//    void shouldNotDeleteReviewByIdOlderThanWeekOld() {
//        assertEquals(19, repo.getAllReviewRatings().size());
//        assertThrows(RuntimeException.class, () -> repo.deleteReviewById(1));
//        assertEquals(19, repo.getAllReviewRatings().size());
//    }
//
//    @Test
//    void shouldNotDeleteReviewByInvalidId() {
//        assertEquals(19, repo.getAllReviewRatings().size());
//        assertThrows(RuntimeException.class, () -> repo.deleteReviewById(-200));
//        assertEquals(19, repo.getAllReviewRatings().size());
//    }
//
//    @Test
//    void shouldDeleteRatingById() {
//        assertEquals(19, repo.getAllReviewRatings().size());
//        repo.deleteRatingById(13);
//        assertEquals(18, repo.getAllReviewRatings().size());
//    }
//
//    @Test
//    void shouldNotDeleteRatingByIdOlderThanWeekOld() {
//        assertEquals(19, repo.getAllReviewRatings().size());
//        assertThrows(RuntimeException.class, () -> repo.deleteRatingById(1));
//        assertEquals(19, repo.getAllReviewRatings().size());
//    }
//
//    @Test
//    void shouldNotDeleteRatingByInvalidId() {
//        assertEquals(19, repo.getAllReviewRatings().size());
//        assertThrows(RuntimeException.class, () -> repo.deleteRatingById(-200));
//        assertEquals(19, repo.getAllReviewRatings().size());
//    }
//
//    //Anna's update test
//    @Test
//    void updateRating(){
//        double newRating = 4.5;
//        ReviewRating reviewRatingToUpdate = repo.getReviewRatingById(1);
//        reviewRatingToUpdate.setRating(newRating);
//
//        //update review to the repo
//        repo.updateReviewRating(reviewRatingToUpdate);
//        assertEquals(4.5, repo.getReviewRatingById(1).getRating());
//    }
//
//    @Test
//    void updateReview(){
//        String newReview = "This is a new review!";
//
//        ReviewRating reviewRatingToUpdate = repo.getReviewRatingById(1);
//        reviewRatingToUpdate.setReview(newReview);
//
//        //update review to the repo
//        repo.updateReviewRating(reviewRatingToUpdate);
//        assertEquals(newReview, repo.getReviewRatingById(1).getReview());
//    }
//
//    @Test
//    void updateReviewRating(){
//        String newReview = "This is a new review!";
//        double newRating = 4.5;
//
//        ReviewRating reviewRatingToUpdate = repo.getReviewRatingById(1);
//        reviewRatingToUpdate.setReview(newReview);
//        reviewRatingToUpdate.setRating(newRating);
//
//        //update review to the repo
//        repo.updateReviewRating(reviewRatingToUpdate);
//
//        assertAll(
//            () -> assertEquals(newReview, repo.getReviewRatingById(1).getReview())
//            ,() -> assertEquals(newRating, repo.getReviewRatingById(1).getRating())
//        );
//    }
//
//    @Test
//    void updateReviewRatingWithDifferentCookId(){
//        String newReview = "This is a new review!";
//        double newRating = 4.5;
//        int newCookId = 27;
//
//        ReviewRating reviewRatingToUpdate = repo.getReviewRatingById(1);
//        reviewRatingToUpdate.setReview(newReview);
//        reviewRatingToUpdate.setRating(newRating);
//        reviewRatingToUpdate.setCookId(newCookId);
//
//        //expect reject update due to different cook id than the original
//        RuntimeException thrown = assertThrows(
//                RuntimeException.class,
//                () -> repo.updateReviewRating(reviewRatingToUpdate),
//                "Expect to throw but didn't"
//        );
//
//        assertTrue(thrown.getMessage().contains("Wrong cook id"));
//    }
//
//    // fevie's create (CRUD) tests
//
//    // create ReviewRating successfully
//    @Test
//    void createReviewRatingSuccess() {
//        ReviewRating reviewRating = validReviewRating();
//
//        assertEquals(0, countReviews(reviewRating));
//
//        int result = repo.addReviewRating(reviewRating);
//
//        assertEquals(1, result);
//        assertEquals(1, countReviews(reviewRating));
//
//        assertTrue(repo.reviewRatingExistsForOrderItem(
//                reviewRating.getBuyerId(),
//                reviewRating.getOrderItemId()
//        ));
//    }
//
//    // empty rating doesn't create ReviewRating
//    @Test
//    void reviewRatingWithNullRatingShouldFail() {
//        ReviewRating reviewRating = validReviewRating();
//
//        // double cannot be null, so test the unset/default value
//        reviewRating.setRating(0.0);
//
//        assertReviewRatingRejected(reviewRating);
//    }
//
//    // accept empty review for ReviewRating
//    @Test
//    void reviewRatingWithNullReviewSuccess() {
//        ReviewRating reviewRating = validReviewRating();
//        reviewRating.setReview(null);
//
//        assertEquals(1, repo.addReviewRating(reviewRating));
//        assertEquals(1, countReviews(reviewRating));
//
//        String savedReview = jdbcTemplate.queryForObject("""
//            SELECT review FROM Reviews
//            WHERE buyerID = ? AND orderItemID = ?
//            """,
//                String.class,
//                reviewRating.getBuyerId(),
//                reviewRating.getOrderItemId()
//        );
//
//        assertNull(savedReview);
//    }
//
//    // buyer cannot create a ReviewRating for a product they haven't ordered
//    @Test
//    void createReviewRatingForUnorderedProductShouldFail() {
//        ReviewRating reviewRating = validReviewRating();
//
//        // order item belongs to listing 3, not listing 11
//        reviewRating.setListingId(11);
//        reviewRating.setCookId(2);
//
//        assertReviewRatingRejected(reviewRating);
//    }
//
//    // cooks cannot write ReviewRating
//    @Test
//    void cookCreateReviewRatingShouldFail() {
//        // user 2 is a cook, reviewing a listing owned by cook 1
//        ReviewRating reviewRating = createTestReviewRating(
//                2, 1, 3, "accepted", "pickedUp"
//        );
//
//        assertReviewRatingRejected(reviewRating);
//    }
//
//    // cooks cannot write ReviewRating for their own product
//    @Test
//    void cookCreateReviewRatingForOwnProductShouldFail() {
//        // user 1 is both buyer and owner of listing 3
//        ReviewRating reviewRating = createTestReviewRating(
//                1, 1, 3, "accepted", "pickedUp"
//        );
//
//        assertReviewRatingRejected(reviewRating);
//    }
//
//    // minimum valid rating creates ReviewRating successfully
//    @Test
//    void createReviewRatingWithMinimumRatingSuccess() {
//        ReviewRating reviewRating = validReviewRating();
//        reviewRating.setRating(1.0);
//
//        assertEquals(1, repo.addReviewRating(reviewRating));
//        assertEquals(1, countReviews(reviewRating));
//    }
//
//    // maximum valid rating creates ReviewRating successfully
//    @Test
//    void createReviewRatingWithMaximumRatingSuccess() {
//        ReviewRating reviewRating = validReviewRating();
//        reviewRating.setRating(5.0);
//
//        assertEquals(1, repo.addReviewRating(reviewRating));
//        assertEquals(1, countReviews(reviewRating));
//    }
//
//    // rating below minimum doesn't create ReviewRating
//    @Test
//    void belowMinimumRatingShouldFail() {
//        ReviewRating reviewRating = validReviewRating();
//        reviewRating.setRating(0.5);
//
//        assertReviewRatingRejected(reviewRating);
//    }
//
//    // rating above maximum doesn't create ReviewRating
//    @Test
//    void aboveMaximumRatingShouldFail() {
//        ReviewRating reviewRating = validReviewRating();
//        reviewRating.setRating(5.5);
//
//        assertReviewRatingRejected(reviewRating);
//    }
//
//    // negative rating doesn't create ReviewRating
//    @Test
//    void negativeRatingShouldFail() {
//        ReviewRating reviewRating = validReviewRating();
//        reviewRating.setRating(-1.0);
//
//        assertReviewRatingRejected(reviewRating);
//    }
//
//    // buyer cannot create ReviewRating with non-existent order
//    @Test
//    void createReviewRatingForNonExistingOrderShouldFail() {
//        ReviewRating reviewRating = validReviewRating();
//        reviewRating.setOrderId(-200);
//
//        assertReviewRatingRejected(reviewRating);
//    }
//
//    // buyer cannot create ReviewRating using another buyer's order
//    @Test
//    void createReviewRatingForDifferentUserShouldFail() {
//        // order belongs to buyer 4
//        ReviewRating reviewRating = createTestReviewRating(
//                4, 1, 3, "accepted", "pickedUp"
//        );
//
//        // attempt to review it as buyer 3
//        reviewRating.setBuyerId(3);
//
//        assertReviewRatingRejected(reviewRating);
//    }
//
//    // buyer cannot review a cancelled order
//    @Test
//    void createReviewRatingForCancelledOrderShouldFail() {
//        ReviewRating reviewRating = createTestReviewRating(
//                3, 1, 3, "rejected", "cancelled"
//        );
//
//        assertReviewRatingRejected(reviewRating);
//    }
//
//    // buyer cannot review a rejected/unconfirmed order
//    @Test
//    void createReviewRatingForUnconfirmedOrderShouldFail() {
//        ReviewRating reviewRating = createTestReviewRating(
//                3, 1, 3, "unconfirmed", "newOrder"
//        );
//
//        assertReviewRatingRejected(reviewRating);
//    }
//
//    // buyer can review a completed/picked-up order
//    @Test
//    void createReviewRatingForCompletedOrderSuccess() {
//        ReviewRating reviewRating = validReviewRating();
//
//        assertEquals(1, repo.addReviewRating(reviewRating));
//        assertEquals(1, countReviews(reviewRating));
//
//        ReviewRating saved = repo.getReviewRatingByBuyerId(3)
//                .stream()
//                .filter(r -> r.getOrderItemId()
//                        == reviewRating.getOrderItemId())
//                .findFirst()
//                .orElseThrow();
//
//        assertAll(
//                () -> assertEquals(reviewRating.getReview(),
//                        saved.getReview()),
//                () -> assertEquals(reviewRating.getRating(),
//                        saved.getRating()),
//                () -> assertEquals(reviewRating.getOrderId(),
//                        saved.getOrderId()),
//                () -> assertEquals(LocalDate.now(),
//                        saved.getDatePosted())
//        );
//    }
//
//    // buyer cannot create duplicate ReviewRating for same order/product
//    @Test
//    void duplicateReviewRatingShouldFail() {
//        ReviewRating reviewRating = validReviewRating();
//
//        assertEquals(1, repo.addReviewRating(reviewRating));
//        assertEquals(1, countReviews(reviewRating));
//
//        assertReviewRatingRejected(reviewRating);
//        assertEquals(1, countReviews(reviewRating));
//    }
//
//    // whitespace-only review is accepted
//    @Test
//    void whitespaceOnlyReviewSuccess() {
//        ReviewRating reviewRating = validReviewRating();
//        reviewRating.setReview("   ");
//
//        assertEquals(1, repo.addReviewRating(reviewRating));
//        assertEquals(1, countReviews(reviewRating));
//
//        String savedReview = jdbcTemplate.queryForObject("""
//            SELECT review FROM Reviews
//            WHERE buyerID = ? AND orderItemID = ?
//            """,
//                String.class,
//                reviewRating.getBuyerId(),
//                reviewRating.getOrderItemId()
//        );
//
//        assertEquals("   ", savedReview);
//    }
//
//    // review at maximum allowed character length is accepted
//    @Test
//    void reviewAtMaximumLengthSuccess() {
//        ReviewRating reviewRating = validReviewRating();
//
//        int maxLength = getMaxReviewLength();
//        reviewRating.setReview("A".repeat(maxLength));
//
//        assertEquals(1, repo.addReviewRating(reviewRating));
//        assertEquals(1, countReviews(reviewRating));
//    }
//
//    // review exceeding maximum character length is rejected
//    @Test
//    void reviewAboveMaximumLengthShouldFail() {
//        ReviewRating reviewRating = validReviewRating();
//
//        int maxLength = getMaxReviewLength();
//        reviewRating.setReview("A".repeat(maxLength + 1));
//
//        assertReviewRatingRejected(reviewRating);
//    }
//
//    /* HELPER FUNCTIONS*/
//
//    // create test order and order item
//    private ReviewRating createTestReviewRating(
//            int buyerId, int cookId, int listingId,
//            String orderStatus, String cookStatus) {
//
//        int orderId = jdbcTemplate.queryForObject(
//                "SELECT COALESCE(MAX(id), 0) + 1 FROM Orders",
//                Integer.class
//        );
//
//        LocalDateTime completedAt = cookStatus.equals("pickedUp")
//                ? LocalDateTime.now() : null;
//
//        jdbcTemplate.update("""
//            INSERT INTO Orders
//            (id, orderStatus, cookStatus, quantity, pickupDate,
//            pickupTime, timePlaced, total, completedAt, buyerID)
//            VALUES (?, ?, ?, 1, CURRENT_DATE(), CURRENT_TIME(),
//            CURRENT_TIME(), 13.00, ?, ?)
//            """,
//                orderId, orderStatus, cookStatus, completedAt, buyerId
//        );
//
//        jdbcTemplate.update("""
//            INSERT INTO OrderItems
//            (orderID, listingID, buyerID, itemName, quantity,
//            unitPrice, prepared, datePickup, timePickup)
//            VALUES (?, ?, ?, 'Test Meal', 1, 13.00, TRUE,
//            CURRENT_DATE(), CURRENT_TIME())
//            """,
//                orderId, listingId, buyerId
//        );
//
//        int orderItemId = jdbcTemplate.queryForObject(
//                "SELECT id FROM OrderItems WHERE orderID = ?",
//                Integer.class,
//                orderId
//        );
//
//        ReviewRating reviewRating = new ReviewRating();
//        reviewRating.setReview("Delicious meal!");
//        reviewRating.setRating(4.5);
//        reviewRating.setBuyerId(buyerId);
//        reviewRating.setCookId(cookId);
//        reviewRating.setListingId(listingId);
//        reviewRating.setOrderId(orderId);
//        reviewRating.setOrderItemId(orderItemId);
//
//        return reviewRating;
//    }
//
//    // valid completed order belonging to buyer 3
//    private ReviewRating validReviewRating() {
//        return createTestReviewRating(
//                3, 1, 3, "accepted", "pickedUp"
//        );
//    }
//
//    // get number of reviews for this order item
//    private int countReviews(ReviewRating reviewRating) {
//        return jdbcTemplate.queryForObject("""
//            SELECT COUNT(*) FROM Reviews
//            WHERE buyerID = ? AND orderItemID = ?
//            """,
//                Integer.class,
//                reviewRating.getBuyerId(),
//                reviewRating.getOrderItemId()
//        );
//    }
//
//    // assert invalid reviews are rejected
//    private void assertReviewRatingRejected(ReviewRating reviewRating) {
//        int before = countReviews(reviewRating);
//
//        assertThrows(RuntimeException.class,
//                () -> repo.addReviewRating(reviewRating));
//
//        assertEquals(before, countReviews(reviewRating));
//    }
//
//    private int getMaxReviewLength() {
//        return ReviewRatingsRepositoryImpl.MAX_REVIEW_LENGTH;
//    }
//}
