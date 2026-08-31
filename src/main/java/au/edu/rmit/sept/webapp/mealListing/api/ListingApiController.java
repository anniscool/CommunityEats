package au.edu.rmit.sept.webapp.mealListing.api;

import au.edu.rmit.sept.webapp.mealListing.internal.Listing;
import au.edu.rmit.sept.webapp.mealListing.internal.listingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ListingApiController {
    @Autowired
    listingRepository listingRepository;

    @PostMapping("/listing")
    public int addListing(@RequestBody Listing listing){
        return listingRepository.addListing(listing);
    }

    @GetMapping("/listings")
    public List<Listing> getAllListings(){
        return listingRepository.getAllListings();
    }

    @GetMapping("/listings/{id}")
    public Listing getListingById(@PathVariable("id") int id){
        return listingRepository.getListingById(id);
    }

    @PutMapping("/listing")
    public int updateListing(@RequestBody Listing listing){
        return listingRepository.updateListing(listing);
    }

    @PostMapping("/listing/{id}")
    public int deleteListingById(@PathVariable("id") int id){
        return listingRepository.deleteByListingId(id);
    }


}
