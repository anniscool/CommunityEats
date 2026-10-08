//package au.edu.rmit.sept.webapp.mealListing;
//
//import org.springframework.beans.factory.annotation.Autowired;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.boot.test.context.SpringBootTest;
//import au.edu.rmit.sept.webapp.mealListing.models.*;
//import au.edu.rmit.sept.webapp.mealListing.repositories.listingRepositoryImpl;
//
//import au.edu.rmit.sept.webapp.userManagement.models.*; //get a user
//import au.edu.rmit.sept.webapp.orderPickup.models.*;
//import au.edu.rmit.sept.webapp.orderPickup.models.OrderItem; //get all the order items attached to that user, joining on listings
//
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//import static org.junit.jupiter.api.Assertions.assertFalse;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//import org.springframework.dao.EmptyResultDataAccessException;
//import org.springframework.transaction.annotation.Transactional;
//
//import static org.mockito.ArgumentMatchers.any;
//
//import java.util.List;
//
//@SpringBootTest
//@Transactional //reverts database state after each test
//public class ListingRepositoryImplTest {
//
////    @Autowired
////    DataSource source;
//
//    @Autowired
//    listingRepositoryImpl repo;
//
////    @BeforeEach
////    private void setUp() {
////        repo = new listingRepositoryImpl(source);
////    }
//
//    //CUD listing tests (creating, updating, deleting)
//    //addListing()
//    //updateListing()
//    //deleteListing()
//
//    //retrieving/reading listings
//    @Test
//    void getAllListingsShouldHaveDefaultValues() {
//        var listings = repo.getAllListings();
//        assertEquals(15, listings.size());
//    }
//
//    @Test
//    void getAllListingsWithCooksShouldHaveDefaultValues() {
//        SearchFilterSort dummy = new SearchFilterSort();
//        var listings = repo.getListingsAndCooks(dummy);
//        assertEquals(15, listings.size());
//    }
//
//    @Test
//    void findByIdShouldReturnListing() throws Exception {
//        Listing l = this.repo.getListingById(1);
//        assertNotNull(l);
//        assertEquals("Chicken Adobo", l.getName());
//    }
//
//    @Test
//    void findByIdShouldThrowExceptionWithNonExistentId() throws Exception {
//        assertThrows(EmptyResultDataAccessException.class, () -> {
//            Listing l = this.repo.getListingById(10000);
//        });
//    }
//
//    @Test
//    void findListingByCookIdShouldReturnListings() throws Exception {
//        List<Listing> result = this.repo.getListingsByCookId(1);
//        assertEquals(11, result.size());
//    }
//
//    @Test
//    void findListingByCookIdShouldNotReturnListings() throws Exception {
//        List<Listing> op = this.repo.getListingsByCookId(10000);
//        assertEquals(op.size(), 0);
//    }
//
//    @Test
//    void getListingSuburbsShouldReturnListings() throws Exception {
//        List<String> result = this.repo.getListingSuburbs();
//        assertEquals(2, result.size()); //check that the suburbs are distinct
//        assertEquals(result.get(0), "Melbourne");
//    }
//
//    //filtering/searching/sorting tests
//    @Test
//    void shouldReturnListingsMatchingSearchWithMixedCase() throws Exception {
//        SearchFilterSort dummy = new SearchFilterSort();
//        dummy.setSearch("ChIckEn"); //also test the case insensitivity
//        List<ListingWithCook> result = this.repo.getListingsAndCooks(dummy);
//
//        assertTrue(result.stream()
//            .allMatch(item -> item.getName().toLowerCase().contains("chicken") ||
//                item.getDescription().toLowerCase().contains("chicken")));
//    }
//
//    @Test
//    void shouldReturnNoListingsIfNoSearchMatch() throws Exception {
//        SearchFilterSort dummy = new SearchFilterSort();
//        dummy.setSearch("bLAHDSBBUIANds");
//        List<ListingWithCook> result = this.repo.getListingsAndCooks(dummy);
//
//        assertEquals(result.size(), 0);
//    }
//
//    //testing the filters
//    @Test
//    void shouldReturnAllGlutenFreeListings() throws Exception {
//        SearchFilterSort dummy = new SearchFilterSort();
//        List<String> dietary = List.of("GLUTENFREE");
//        dummy.setDietaryType(dietary); //also test the case insensitivity
//        List<ListingWithCook> result = this.repo.getListingsAndCooks(dummy);
//
//        assertTrue(result.stream()
//                .allMatch(item -> item.getDietaryType().contains("GLUTENFREE")));
//    }
//
//    @Test
//    void shouldReturnAllPrestonListings() throws Exception {
//        SearchFilterSort dummy = new SearchFilterSort();
//        dummy.setSuburb("Preston");
//        List<ListingWithCook> result = this.repo.getListingsAndCooks(dummy);
//
//        assertTrue(result.stream()
//                .allMatch(item -> item.getCityAddress().equals("Preston")));
//    }
//
//    @Test
//    void shouldReturnAllUnderTenDollarListings() throws Exception {
//        SearchFilterSort dummy = new SearchFilterSort();
//        dummy.setMaxPrice("9.99");
//        List<ListingWithCook> result = this.repo.getListingsAndCooks(dummy);
//
//        assertTrue(result.stream()
//                .allMatch(item -> item.getPrice() < 10));
//    }
//
//
//    @Test
//    void shouldReturnAllTenDollarOrMoreListings() throws Exception {
//        SearchFilterSort dummy = new SearchFilterSort();
//        dummy.setMinPrice("10");
//        List<ListingWithCook> result = this.repo.getListingsAndCooks(dummy);
//
//        assertTrue(result.stream()
//                .allMatch(item -> item.getPrice() >= 10));
//    }
//
//    @Test
//    void shouldReturnAllListingsBetweenTenAndFifteenDollars() throws Exception {
//        SearchFilterSort dummy = new SearchFilterSort();
//        dummy.setMaxPrice("10");
//        dummy.setMinPrice("15");
//        List<ListingWithCook> result = this.repo.getListingsAndCooks(dummy);
//
//        assertTrue(result.stream()
//                .allMatch(item -> item.getPrice() >=10 &&
//                                                 item.getPrice() <=15
//                ));
//    }
//
//    @Test
//    void shouldReturnAllVietnameseListings() throws Exception {
//        SearchFilterSort dummy = new SearchFilterSort();
//        dummy.setCuisineType("VIETNAMESE");
//        List<ListingWithCook> result = this.repo.getListingsAndCooks(dummy);
//
//        assertTrue(result.stream()
//                .allMatch(item -> item.getCuisineType().equals(CuisineType.VIETNAMESE)));
//    }
//
//    @Test
//    void shouldReturnNoListingsIfNoFilterMatch() throws Exception {
//        SearchFilterSort dummy = new SearchFilterSort();
//        dummy.setCuisineType("OTHER");
//        dummy.setMinPrice("2000.00");
//        dummy.setMaxPrice("2001.00");
//        dummy.setSuburb("Mildura");
//        List<ListingWithCook> result = this.repo.getListingsAndCooks(dummy);
//
//        assertEquals(result.size(), 0);
//    }
//
//    //sorting tests
//    @Test
//    void shouldSortListingsByPrice() throws Exception {
//        SearchFilterSort dummy = new SearchFilterSort();
//        dummy.setSort("priceAsc");
//        List<ListingWithCook> result = this.repo.getListingsAndCooks(dummy);
//
//        //used to compare currentListing with previous one
//        ListingWithCook prevListing = result.get(0);
//
//        for (int i = 1 ; i < result.size() ; i++) {
//            assertTrue(result.get(i).getPrice() >= prevListing.getPrice());
//            prevListing = result.get(i);
//        }
//
//        dummy.setSort("priceDesc");
//        result = this.repo.getListingsAndCooks(dummy);
//        prevListing = result.get(0);
//
//        for (int i = 1 ; i < result.size() ; i++) {
//            assertTrue(result.get(i).getPrice() <= prevListing.getPrice());
//            prevListing = result.get(i);
//        }
//    }
//
//    //sorting, filtering, and searching combination tests
//    @Test
//    void shouldCombineSearchFilterSortAndReturnListings() {
//        SearchFilterSort dummy = new SearchFilterSort();
//        dummy.setCuisineType("FILIPINO");
//        dummy.setSearch("ChiCkEn");
//        dummy.setSort("priceAsc");
//        List<ListingWithCook> result = this.repo.getListingsAndCooks(dummy);
//
//        ListingWithCook prevListing = result.get(0);
//
//        for (int i = 1 ; i < result.size() ; i++) {
//            //test the sort
//            assertTrue(result.get(i).getPrice() >= prevListing.getPrice());
//            prevListing = result.get(i);
//
//            assertTrue(result.get(i).getName().toLowerCase().contains("chicken")); //test search
//            assertEquals(result.get(i).getCuisineType(), CuisineType.FILIPINO);
//        }
//
//    }
//
//    //extension task: dietary filters
//    @Test
//    void shouldReturnVegetarianListings() {
//        SearchFilterSort dummy = new SearchFilterSort();
//
//        List<String> preferences = List.of("VEGETARIAN");
//
//        dummy.setSearch("Pad Thai"); //get the one listing that is only vegetarian to check test works
//        dummy.setDietaryPreferences(preferences);
//        List<ListingWithCook> result = this.repo.getListingsAndCooks(dummy);
//
//        for (int i = 1 ; i < result.size() ; i++) { //this should only loop once as we got the one listing thta only has vegetarian dietary pref
//            assertEquals(preferences, result.get(i).getDietaryPreferences());
//        }
//
//    }
//
//    @Test
//    void shouldReturnStandardListingsIfNoPreviousOrders() {
//        //make a user. then populate no orders for that user.
//        //then getRecommendedListings should return standard set of recs.
//
//        User user = new User();
//        user.setId(1);
//        List<ListingWithCook> result = this.repo.getRecommendedListings(user.getId());
//
//        SearchFilterSort dummy = new SearchFilterSort();
//        List<ListingWithCook> standardListings = this.repo.getListingsAndCooks(dummy);
//
//        for (int i = 0 ; i < result.size() ; i++ ) {
//            assertEquals(standardListings.get(i).getName(), result.get(i).getName());
//        }
//
//    }
//
//    @Test
//    void shouldReturnPersonalisedListingsIfOnePreviousOrder() {
//        //make a user. then populate user with 1 order type.
//        //then getRecommendedListings should return top 4 listings with that cuisine (including previously ordered).
//
//        User user = new User();
//        user.setId(1);
//
//        //set past order data
//        Order order = new Order();
//        order.setBuyerID(1);
//        order.setId(2);
//
//        OrderItem item = new OrderItem();
//        item.setOrderID(2);
//        item.setListingID(3); //pancit bihon - filo
//
//        List<ListingWithCook> result = this.repo.getRecommendedListings(user.getId());
//
//        //check that cuisine type is same as the past order
//        for (int i = 0 ; i < result.size() ; i++) {
//            assertEquals(result.get(i).getCuisineType(), CuisineType.FILIPINO);
//        }
//    }
//
//    @Test
//    void shouldReturnPersonalisedListingsIfMoreThanOnePreviousOrder() {
//        //make user. populate user with 2 orders from 1 cuisine, 1 order from another.
//        //should pick cuisine with more orders and display
//
//        User user = new User();
//        user.setId(3);
//
//        //set past order data
//        Order order = new Order();
//        order.setBuyerID(6);
//        order.setId(9); //thai
//
//        OrderItem item4 = new OrderItem();
//        item4.setOrderID(2);
//        item4.setListingID(1); //filo
//
//        OrderItem item5 = new OrderItem();
//        item5.setOrderID(2);
//        item4.setListingID(2); //filo
//
//        OrderItem item = new OrderItem();
//        item.setOrderID(2);
//        item.setListingID(3); //pancit bihon - filo
//
//        List<ListingWithCook> result = this.repo.getRecommendedListings(user.getId());
//
//        //check that cuisine type is same as the past order
//        for (int i = 0 ; i < 4 ; i++) {
//            assertEquals(CuisineType.FILIPINO, result.get(i).getCuisineType());
//        }
//    }
//
//}
