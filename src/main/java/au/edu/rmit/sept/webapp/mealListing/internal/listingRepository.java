package au.edu.rmit.sept.webapp.mealListing.internal;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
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

    Optional<Integer> getCookIdByListingId(int id);
}
