//package au.edu.rmit.sept.webapp.mealListing;
//
//import au.edu.rmit.sept.webapp.mealListing.models.*;
//import au.edu.rmit.sept.webapp.userManagement.models.*;
//import au.edu.rmit.sept.webapp.orderPickup.models.*;
//import au.edu.rmit.sept.webapp.mealListing.services.*;
//import static org.hamcrest.Matchers.containsString;
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.mockito.Mockito.when;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//import static org.mockito.Mockito.mock;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
//import static org.hamcrest.Matchers.*;
//
//
//import java.time.LocalDate;
//import java.util.*;
//
//import au.edu.rmit.sept.webapp.mealListing.repositories.listingRepository;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.security.test.context.support.WithMockUser;
//import org.springframework.test.web.servlet.MockMvc;
//import static org.mockito.ArgumentMatchers.any;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//public class ListingControllerTest {
//
//    @Autowired
//    private MockMvc mvc;
//
//    @MockBean
//    listingService service;
//
//    //anna's tests are in listingApiControllerTest, as her tasks focus on altering data whereas hannahs focus on fetching
//
//    //SEARCH.HTML TESTS:
//    //model tests
//    @Test
//    public void testSearchViewIsReturned() throws Exception {
//        List<ListingWithCook> listings = List.of();
//        when(this.service.getListingsAndCooks(any(SearchFilterSort.class))).thenReturn(listings);
//
//        List<String> suburbs = List.of();
//        when(this.service.getListingSuburbs()).thenReturn(suburbs);
//
//        mvc.perform(get("/search")).andExpect(status().isOk())
//                .andExpect(model().attributeExists("userSearch"))
//                .andExpect(model().attribute("allMealListings", listings))
//                .andExpect(model().attribute("listingSuburbs", suburbs))
//                .andExpect(view().name("mealListing/search.html"));
//    }
//
//    @Test
//    void shouldAddSuburbsToModel() throws Exception {
//        List<ListingWithCook> listings = List.of();
//        when(this.service.getListingsAndCooks(any(SearchFilterSort.class))).thenReturn(listings);
//
//        List<String> suburbs = List.of("Preston", "Melton");
//        when(this.service.getListingSuburbs()).thenReturn(suburbs);
//
//        mvc.perform(get("/search")).andExpect(status().isOk())
//                .andExpect(model().attribute("listingSuburbs", suburbs));
//    }
//
//    //TESTING FRONTEND OF SEARCH.HTML AFTER RECEIVING DATA
//    @Test
//    void shouldDisplayNoResultsIfDatabaseEmpty() throws Exception {
//
//        List<ListingWithCook> listings = List.of();
//
//        SearchFilterSort dummy = new SearchFilterSort();
//        when(this.service.getListingsAndCooks(dummy)).thenReturn(listings);
//
//        mvc.perform(get("/search")).andExpect(status().isOk())
//                .andExpect(content().string(containsString("No meal listings found.")));
//    }
//
//    @Test
//    void shouldDisplayResultsIfDatabaseContainsListings() throws Exception {
//
//        //create a random listing
//        ListingWithCook listing = new ListingWithCook();
//        listing.setName("Chicken Adobo");
//        listing.setPrice(15.95);
//        listing.setFirstName("Layla");
//        listing.setLastName("Vu");
//
//        List<ListingWithCook> listings = List.of(listing);
//
//        when(this.service.getListingsAndCooks(any(SearchFilterSort.class)))
//            .thenReturn(listings);
//
//        mvc.perform(get("/search")).andExpect(status().isOk())
//                .andExpect(content().string(containsString("Chicken Adobo")))
//                .andExpect(content().string(containsString("$15.95")))
//                .andExpect(content().string(containsString("Layla Vu")))
//        ;
//    }
//
//    @Test
//    void shouldDisplayPositiveNumberOfResults() throws Exception {
//
//        //create a random listing
//        ListingWithCook listing = new ListingWithCook();
//        ListingWithCook listingTwo = new ListingWithCook();
//
//        List<ListingWithCook> listings = List.of(listing, listingTwo);
//
//        when(this.service.getListingsAndCooks(any(SearchFilterSort.class)))
//            .thenReturn(listings);
//
//        mvc.perform(get("/search")).andExpect(status().isOk())
//                .andExpect(content().string(containsString("2 results found")));
//    }
//
//    @Test
//    void shouldDisplayZeroNumberOfResults() throws Exception {
//        List<ListingWithCook> listings = List.of();
//
//        when(this.service.getListingsAndCooks(any(SearchFilterSort.class)))
//                .thenReturn(listings);
//
//        mvc.perform(get("/search")).andExpect(status().isOk())
//                .andExpect(content().string(containsString("0 results found")));
//    }
//
//    //FRONTEND TESTING SEARCH.HTML MODALS
//    @Test
//    void modalShouldShowNoDetailsIfNone() throws Exception {
//        List<ListingWithCook> listings = List.of(new ListingWithCook()); //empty listing
//
//        when(this.service.getListingsAndCooks(any(SearchFilterSort.class)))
//                .thenReturn(listings);
//
//        //these are the default strings that thymeleaf will replace the content of IF theres details
//        mvc.perform(get("/search")).andExpect(status().isOk())
//            .andExpect(content().string(containsString("Untitled Meal")))
//            .andExpect(content().string(containsString("Other cuisine")))
//            .andExpect(content().string(containsString("No rating")))
//            .andExpect(content().string(containsString("Unknown")))
//            .andExpect(content().string(containsString("No description")))
//            .andExpect(content().string(containsString("No ingredients defined")))
//            .andExpect(content().string(containsString("Date unknown")))
//            .andExpect(content().string(containsString("None available")))
//            .andExpect(content().string(containsString("No location set")))
//            .andExpect(content().string(containsString("No cook description")))
//            .andExpect(content().string(containsString("Cost per serve: undefined")))
//            .andExpect(content().string(containsString("Unknown cook name")))
//        ;
//    }
//
//    @Test
//    void modalShouldShowDetailsIfEntered() throws Exception {
//        //setting up fake data
//        ArrayList<String> testDietary = new ArrayList<String>();
//        testDietary.add("DAIRYFREE");
//
//        ArrayList<String> testIngredients = new ArrayList<String>();
//        testIngredients.add("Eggs");
//        testIngredients.add("Chicken");
//        testIngredients.add("Rice");
//
//        ArrayList<String> testPickupTimes = new ArrayList<String>();
//        testPickupTimes.add("17:00:00");
//
//        LocalDate dateReleased = LocalDate.of(2026, 10, 10);
//        ArrayList<String> testPickUpDate = new ArrayList<String>();
//        testPickUpDate.add(dateReleased.toString());
//
//
//        //create a random listing
//        ListingWithCook listing = new ListingWithCook();
//        listing.setName("Chicken Adobo");
//        listing.setDescription("This is a test description");
//        listing.setImg("/test/file/path.png");
//        listing.setCuisineType(CuisineType.FILIPINO);
//        listing.setDietaryType(testDietary);
//        listing.setIngredients(testIngredients);
//        listing.setPortions(5);
//        listing.setStreetAddress("101 Collins St");
//        listing.setCityAddress("Docklands");
//        listing.setStateAddress("VIC");
//        listing.setPostcodeAddress(3001);
//        listing.setPickupDate(testPickUpDate); //how to test this
//        //listing.setMealRating(4.00);
//        listing.setPickupTimes(testPickupTimes);
//        listing.setDateReleased(dateReleased);
//        listing.setPrice(15.95);
//        //chef details
//        listing.setFirstName("Layla");
//        listing.setLastName("Vu");
//        listing.setCuisines("FILIPINO");
//        listing.setRating(3.0);
//        listing.setBio("This is cook bio");
//
//        List<ListingWithCook> listings = List.of(listing);
//
//        when(this.service.getListingsAndCooks(any(SearchFilterSort.class)))
//            .thenReturn(listings);
//
//        //these are the default strings that thymeleaf will replace the content of IF theres details
//        mvc.perform(get("/search")).andExpect(status().isOk())
//            .andExpect(content().string(containsString("Chicken Adobo")))
//            .andExpect(content().string(containsString("This is a test description")))
//            .andExpect(content().string(containsString("/test/file/path.png")))
//            .andExpect(content().string(containsString("FILIPINO")))
//            .andExpect(content().string(containsString("DAIRYFREE")))
//            .andExpect(content().string(containsString("$15.95")))
//            .andExpect(content().string(containsString("Eggs, Chicken, Rice")))
//            .andExpect(content().string(containsString("5")))
//            .andExpect(content().string(containsString("101 Collins St")))
//            .andExpect(content().string(containsString("Docklands")))
//            .andExpect(content().string(containsString("3001")))
//            .andExpect(content().string(containsString("VIC")))
//            .andExpect(content().string(containsString("Layla Vu")))
//            .andExpect(content().string(containsString("This is cook bio")))
//        ;
//    }
//
//    //test that price for listing with 1 decimal place is displayed with 2 decimal places
//    @Test
//    void shouldFormatPriceToTwoDecimalPlaces() throws Exception {
//        //create a random listing
//        ListingWithCook listing = new ListingWithCook();
//        listing.setPrice(15.9);
//
//        List<ListingWithCook> listings = List.of(listing);
//
//        when(this.service.getListingsAndCooks(any(SearchFilterSort.class)))
//            .thenReturn(listings);
//
//        mvc.perform(get("/search")).andExpect(status().isOk())
//            .andExpect(content().string(containsString("$15.90")))
//        ;
//    }
//
//    @Test
//    void shouldFormatWholeNumToTwoDecimalPlaces() throws Exception {
//        //create a random listing
//        ListingWithCook listing = new ListingWithCook();
//        listing.setPrice(15);
//
//        List<ListingWithCook> listings = List.of(listing);
//
//        when(this.service.getListingsAndCooks(any(SearchFilterSort.class)))
//                .thenReturn(listings);
//
//        mvc.perform(get("/search")).andExpect(status().isOk())
//                .andExpect(content().string(containsString("$15.00")))
//        ;
//    }
//
//    //testing pagination
//
//    @Test
//    void shouldNotShowMoreThanOnePageIfTwelveListingsOrLess() throws Exception {
//
//        //create a random listing
//        ListingWithCook listing = new ListingWithCook();
//        List<ListingWithCook> listings = List.of(listing);
//
//        when(this.service.getListingsAndCooks(any(SearchFilterSort.class)))
//                .thenReturn(listings);
//
//        mvc.perform(get("/search")).andExpect(status().isOk())
//                .andExpect(content().string(containsString("page=1")))
//                .andExpect(content().string(not(containsString("page=2"))))
//        ;
//    }
//
//    @Test
//    void shouldShowTwoPagesIfMoreThanTwelveListings() throws Exception {
//        //create 13 listings so that pagination occurs
//        ListingWithCook listing = new ListingWithCook();
//        ListingWithCook listing2 = new ListingWithCook();
//        ListingWithCook listing3 = new ListingWithCook();
//        ListingWithCook listing4 = new ListingWithCook();
//        ListingWithCook listing5 = new ListingWithCook();
//        ListingWithCook listing6 = new ListingWithCook();
//        ListingWithCook listing7 = new ListingWithCook();
//        ListingWithCook listing8 = new ListingWithCook();
//        ListingWithCook listing9 = new ListingWithCook();
//        ListingWithCook listing10 = new ListingWithCook();
//        ListingWithCook listing11 = new ListingWithCook();
//        ListingWithCook listing12 = new ListingWithCook();
//        ListingWithCook listing13 = new ListingWithCook();
//
//        List<ListingWithCook> listings = List.of(listing, listing2, listing3, listing4, listing5, listing6,
//                listing7, listing8, listing9, listing10, listing11, listing12, listing13);
//
//        when(this.service.getListingsAndCooks(any(SearchFilterSort.class)))
//                .thenReturn(listings);
//
//        mvc.perform(get("/search")).andExpect(status().isOk())
//                .andExpect(content().string(containsString("page=2")));
//
//    }
//
//    //extension (sprint 2) - dietary preferences
//    @Test
//    void shouldDisplayDietaryPreferences() throws Exception {
//        //create a random listing
//        ListingWithCook listing = new ListingWithCook();
//
//        List<String> preferences = List.of("Vegetarian", "Vegan");
//        listing.setDietaryPreferences(preferences);
//
//        List<ListingWithCook> listings = List.of(listing);
//
//        when(this.service.getListingsAndCooks(any(SearchFilterSort.class)))
//                .thenReturn(listings);
//
//        mvc.perform(get("/search")).andExpect(status().isOk())
//                .andExpect(content().string(containsString("Vegetarian")))
//                .andExpect(content().string(containsString("Vegan")))
//        ;
//    }
//
//    //extension (sprint 2): buyer recommendations
//    @Test
//    @WithMockUser(username = "buyer@test.com", roles="buyer")
//    void shouldDisplayListingsInHomeIfLoggedIn() throws Exception {
//        //make a user. then populate no orders for that user.
//        //then getRecommendedListings should return standard set of recs.
//
//        User buyer = new User();
//        buyer.setEmail("buyer@test.com");
//        buyer.setId(3);
//
//        ListingWithCook listing = new ListingWithCook();
//        listing.setName("Chicken Adobo");
//        listing.setCuisineType(CuisineType.FILIPINO);
//
//        List<ListingWithCook> listings = List.of(listing);
//
//        when(this.service.getRecommendedListings(buyer.getId()))
//                .thenReturn(listings);
//
//        mvc.perform(get("/")).andExpect(status().isOk())
//                .andExpect(content().string(containsString("Chicken Adobo")))
//                .andExpect(content().string(containsString("FILIPINO")))
//        ;
//
//    }
//
//}