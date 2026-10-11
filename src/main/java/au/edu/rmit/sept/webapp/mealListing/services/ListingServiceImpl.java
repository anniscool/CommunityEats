package au.edu.rmit.sept.webapp.mealListing.services;

import au.edu.rmit.sept.webapp.mealListing.models.Listing;
import au.edu.rmit.sept.webapp.mealListing.models.ListingWithCook;
import au.edu.rmit.sept.webapp.mealListing.models.SearchFilterSort;
import au.edu.rmit.sept.webapp.mealListing.repositories.listingRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

    @Override
    public int addListing(Listing listing) throws JsonProcessingException {
        return repository.addListing(listing);
    }

    @Override
    public List<ListingWithCook> getListingsAndCooks(SearchFilterSort getListingsAndCooks) {
        return repository.getListingsAndCooks(getListingsAndCooks);
    }

    @Override
    public Listing getListingById(int id) {
        return repository.getListingById(id);
    }

    @Override
    public String updateListing(Listing listing) throws JsonProcessingException {
        return repository.updateListing(listing);
    }

    @Override
    public int deleteByListingId(int id) {
        return repository.deleteByListingId(id);
    }

    @Override
    public List<Listing> getListingsByCookId(int id) {
        return repository.getListingsByCookId(id);
    }

    @Override
    public List<String> getListingSuburbs() {
        return repository.getListingSuburbs();
    }

    @Override
    public List<String> getListingCuisines() {
        return repository.getListingCuisines();
    }

    @Override
    public List<ListingWithCook> getRecommendedListings(int id) {
        return repository.getRecommendedListings(id);
    }

    @Override
    public Optional<Integer> getCookIdByListingId(int id) {
        return repository.getCookIdByListingId(id);
    }

}
