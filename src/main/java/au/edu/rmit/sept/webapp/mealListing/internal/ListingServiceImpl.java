package au.edu.rmit.sept.webapp.mealListing.internal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListingServiceImpl implements listingService {

    private listingRepository repository;

    @Autowired
    public ListingServiceImpl(listingRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Listing> getAllListings() {
        return repository.getAllListings();
    }

//    @Override
//    List<Listing> getListingsByCookId(int id) {
//        return repository.getAllListings();
//    }

}
