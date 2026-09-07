package au.edu.rmit.sept.webapp.mealListing.internal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListingServiceImpl implements listingService {

    private listingRepositoryImpl repository;

    @Autowired
    public ListingServiceImpl(listingRepositoryImpl repository) {
        this.repository = repository;
    }

    @Override
    public List<Listing> getAllListings() {
        return repository.getAllListings();
    }

}
