/*
REFERENCES
uploads images. ref https://mkyong.com/spring-boot/spring-boot-file-upload-example/ and https://www.youtube.com/watch?v=4O3jwbhWk4w

makes the url from the saved image. ref = https://medium.com/@dulanjayasandaruwan1998/uploading-images-in-a-spring-boot-project-a-step-by-step-guide-8a55248ea520
*/

package au.edu.rmit.sept.webapp.mealListing.api;

import au.edu.rmit.sept.webapp.mealListing.internal.Listing;
import au.edu.rmit.sept.webapp.mealListing.internal.listingService;
import au.edu.rmit.sept.webapp.mealListing.internal.ListingWithCook;
import au.edu.rmit.sept.webapp.mealListing.internal.listingRepository;
import com.fasterxml.jackson.core.JsonProcessingException;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;



@RestController
@RequestMapping("/api")
public class ListingApiController {
    private final static String uploadDirectory = "src/main/resources/static/images/mealListingImages";

    @Autowired
    //private listingService listingService;
    listingRepository listingRepository;

    private static Map<Integer, Listing> allListings = new HashMap<>();

    @PostMapping(value="/listing", consumes = {"multipart/form-data"})
    public int addListing(@ModelAttribute Listing listing, @RequestParam ("ingredients") String inputIngredients,
                          @RequestParam(value = "dietaryType", defaultValue = "") List<String> inputDietaryType,
                          /*
                          @RequestParam(value = "streetAddress") String streetAddress ,
                          @RequestParam(value = "streetAddressSuite", defaultValue="") String streetAddressSuite ,
                          @RequestParam(value = "cityAddress") String cityAddress ,
                          @RequestParam(value = "postcodeAddress") int postcodeAddress ,
                          @RequestParam(value = "stateAddress") String stateAddress ,
                           */
                          @RequestParam("imageFile") MultipartFile imageFile,
                          HttpServletResponse response)
            throws JsonProcessingException {

        //Convert HTML Param into list to set listing
        List<String> ingredientsList = List.of(inputIngredients.split(","));
        System.out.println(ingredientsList);
        listing.setIngredients(ingredientsList);

        //if empty then assign NULL
        if (inputDietaryType == null){
            listing.setDietaryType(null);
        } else {
            listing.setDietaryType(inputDietaryType);
        }

        //put address together
        /*
        if (streetAddressSuite.isEmpty()){
            //Put address together
            String address = streetAddress + "," + cityAddress + "," + stateAddress + " " + postcodeAddress;
            listing.setAddress(address);
        } else {
            String address = streetAddress + "," + cityAddress + "," + stateAddress + " " + postcodeAddress + " Suite " + streetAddressSuite;
            listing.setAddress(address);
        }
*/

        //checks if file was posted
        if (imageFile != null && !imageFile.isEmpty()){
            try {
                File directory = new File(uploadDirectory);
                if (!directory.exists()){
                    directory.mkdirs();
                }
                //generate a unique filename to avoid conflicts
                String uniqueId = UUID.randomUUID()+ "_" + imageFile.getOriginalFilename();
                //pass the filepath
                Path filePath = Paths.get(uploadDirectory).resolve(uniqueId);
                Files.write(filePath, imageFile.getBytes());

                //fixing up filepath so that spring knows where the images are
                String result = filePath.toString().replace('\\', '/');
                result = result.replace("src/main/resources/static/", ""); //cant just change the upload directory - need this here

                //save img link to listing
                listing.setImg(result);

                //System.out.println("saved to: " + filePath.toAbsolutePath());
                //redirect the user
                response.sendRedirect("/listing/success");

            } catch (IOException e) {
                e.printStackTrace();

            }
        }

        System.out.println("listing repo add:" + listingRepository.addListing(listing));
        return listingRepository.addListing(listing);

    }

    @GetMapping("/listings")
    public List<Listing> getAllListings(){
        //hannah tbd: get user's filters and sort values (organise them here and insert as parameter)
        return listingRepository.getAllListings();
    }

    //not sure if i did getMapping right
    @GetMapping("/listings/listingsAndCooks")
    public List<ListingWithCook> getListingsAndCooks() {
        return listingRepository.getListingsAndCooks();
    }

    @GetMapping("/listings/{id}")
    public Listing getListingById(@PathVariable("id") int id){
        return listingRepository.getListingById(id);
    }

    //Change it to post because we have so many values
    @PostMapping(value="/listing/{id}", consumes = {"multipart/form-data"})
    public ResponseEntity<Void> updateListing(
                            @PathVariable int id,
                            @ModelAttribute Listing listing,
                            @RequestParam ("ingredients") String inputIngredients,
                            @RequestParam(value = "dietaryType", defaultValue = "") List<String> inputDietaryType,
                            /*
                            @RequestParam(value = "streetAddress") String streetAddress ,
                            @RequestParam(value = "streetAddressSuite", defaultValue="") String streetAddressSuite ,
                            @RequestParam(value = "cityAddress") String cityAddress ,
                            @RequestParam(value = "postcodeAddress") int postcodeAddress ,
                            @RequestParam(value = "stateAddress") String stateAddress ,
                             */
                            @RequestParam("imageFile") MultipartFile imageFile, HttpServletResponse response)
            throws JsonProcessingException {
        //find listing
        Listing currListing = listingRepository.getListingById(id);
        System.out.println("currlisting: " + currListing);


        //Convert HTML Param into list to set listing
        List<String> ingredientsList = List.of(inputIngredients.split(","));
        currListing.setIngredients(ingredientsList);

        //Set with the current listing info
        currListing.setName(listing.getName());
        currListing.setDescription(listing.getDescription());
        currListing.setPortions(listing.getPortions());
        currListing.setPrice(listing.getPrice());
        currListing.setMealRating(listing.getMealRating());
        currListing.setStreetAddress(listing.getStreetAddress());
        currListing.setCityAddress(listing.getCityAddress());
        currListing.setStateAddress(listing.getStateAddress());
        currListing.setPostcodeAddress(listing.getPostcodeAddress());

        //if empty then assign NULL
        if (inputDietaryType == null){
            currListing.setDietaryType(null);
        } else {
            currListing.setDietaryType(inputDietaryType);
        }

        //put address together
        /*
        if (streetAddressSuite.isEmpty()){
            //Put address together
            String address = streetAddress + "," + cityAddress + "," + stateAddress + " " + postcodeAddress;
            currListing.setAddress(address);
        } else {
            String address = streetAddress + "," + cityAddress + " " + stateAddress + " " + postcodeAddress + " Suite " + streetAddressSuite;
            currListing.setAddress(address);
        }
        */

        //checks if file was posted
        if (imageFile != null && !imageFile.isEmpty()){
            try {
                File directory = new File(uploadDirectory);
                if (!directory.exists()){
                    directory.mkdirs();
                }
                //generate a unique filename to avoid conflicts
                String uniqueId = UUID.randomUUID()+ "_" + imageFile.getOriginalFilename();
                //pass the filepath
                Path filePath = Paths.get(uploadDirectory).resolve(uniqueId);
                Files.write(filePath, imageFile.getBytes());

                //fixing up filepath so that spring knows where the images are
                String result = filePath.toString().replace('\\', '/');
                result = result.replace("src/main/resources/static/", ""); //cant just change the upload directory - need this here

                //save img link to listing
                currListing.setImg(result);

                //System.out.println("saved to: " + filePath.toAbsolutePath());

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        listingRepository.updateListing(currListing);
        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create("/cooklisting"));
        return new ResponseEntity<>(headers, HttpStatus.FOUND);
    }

    @PostMapping("/listings/{id}")
    public int deleteListingById(@PathVariable("id") int id){
        return listingRepository.deleteByListingId(id);
    }

    @GetMapping("/listings/cook/{id}")
    public List<Listing> getListingByCookId(@PathVariable("id") int id){
        return listingRepository.getListingsByCookId(id);
    }

}
