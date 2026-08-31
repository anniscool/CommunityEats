package au.edu.rmit.sept.webapp.mealListing.internal;

import java.util.List;

public interface listingRepository {
    int addListing(Listing listing);
    List<Listing> getAllListings();
    Listing getListingById(int id);
    int updateListing(Listing listing);
    int deleteByListingId(int id);
}
