package au.edu.rmit.sept.webapp.mealListing.repositories;

import au.edu.rmit.sept.webapp.mealListing.models.Listing;
import au.edu.rmit.sept.webapp.mealListing.models.ListingWithCook;
import au.edu.rmit.sept.webapp.mealListing.models.SearchFilterSort;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.util.List;
import java.util.Optional;

//declare all the operations to the database
public interface listingRepository {
    int addListing(Listing listing) throws JsonProcessingException;
    List<Listing> getAllListings();
    List<ListingWithCook> getListingsAndCooks(SearchFilterSort userSearch);
    Listing getListingById(int id);
    String updateListing(Listing listing) throws JsonProcessingException;
    int deleteByListingId(int id);
    List<Listing> getListingsByCookId(int id);
    List<String> getListingSuburbs();
    List<String> getListingCuisines();
    List<ListingWithCook> getRecommendedListings(int id);

    Optional<Integer> getCookIdByListingId(int id);
}
