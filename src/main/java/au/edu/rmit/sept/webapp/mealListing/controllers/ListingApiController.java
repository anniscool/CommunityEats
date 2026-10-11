/*
REFERENCES
uploads images. ref https://mkyong.com/spring-boot/spring-boot-file-upload-example/ and https://www.youtube.com/watch?v=4O3jwbhWk4w

makes the url from the saved image. ref = https://medium.com/@dulanjayasandaruwan1998/uploading-images-in-a-spring-boot-project-a-step-by-step-guide-8a55248ea520
*/

package au.edu.rmit.sept.webapp.mealListing.controllers;

import au.edu.rmit.sept.webapp.userManagement.repositories.ReturningUserRepository;
import au.edu.rmit.sept.webapp.userManagement.models.User;
import au.edu.rmit.sept.webapp.mealListing.models.*;
import au.edu.rmit.sept.webapp.mealListing.repositories.listingRepository;
//import au.edu.rmit.sept.webapp.userManagement.logIn.ReturningUserRepository;
//import au.edu.rmit.sept.webapp.userManagement.signUp.User;
import com.fasterxml.jackson.core.JsonProcessingException;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import  au.edu.rmit.sept.webapp.mealListing.services.*;

import java.io.File;
import java.io.IOException;

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;


@RestController
@RequestMapping("/api")
public class ListingApiController {

    //private final String uploadDirectory = "/src/main/resources/static/images/mealListingImages";
    private String uploadDirectory = "/uploads/";

    @Autowired
    private ReturningUserRepository userRepo;

    @Autowired
    listingService listingService;

    @PostMapping(value="/listing", consumes = {"multipart/form-data"})
    public int addListing(@ModelAttribute Listing listing,
                          @RequestParam(value = "pickupDate") @DateTimeFormat(pattern = "YYYY:mm") String inputPickupDate,
                          @RequestParam(value = "pickupTime") @DateTimeFormat(pattern="HH:mm") String inputPickupTime,
                          @RequestParam(value = "dietaryType", defaultValue = "") List<String> inputDietaryType,
                          @RequestParam(value = "dietaryPreference", defaultValue = "") List<String> inputDietaryPreference,
                          @RequestParam("imageFile") MultipartFile imageFile,
                          HttpServletResponse response)
            throws JsonProcessingException {
        //retrieve userid
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User cook = userRepo.findUserByEmail(email);
        //System.out.println("cookid: " + cook.getId());
        listing.setCookId(cook.getId());

        List<String> pickupTimeList = new ArrayList<>();
        pickupTimeList.add(inputPickupTime.toString());

        List<String> pickupDateList = new ArrayList<>();
        pickupDateList.add(inputPickupDate.toString());

        System.out.println("pickup times: " + inputPickupTime);

        //if empty then assign NULL
        if (inputDietaryType == null){
            listing.setDietaryType(null);
        } else {
            listing.setDietaryType(inputDietaryType);
        }

        //if empty then assign NULL
        if (inputDietaryPreference == null){
            listing.setDietaryPreferences(null);
        } else {
            listing.setDietaryPreferences(inputDietaryPreference);
        }

        //add pickup time and date
        listing.setPickupTimes(pickupTimeList);
        listing.setPickupDate(pickupDateList);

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
                //String result = filePath.toString().replace('\\', '/');
                //result = result.replace("src/main/resources/static/", ""); //cant just change the upload directory - need this here

                //save img link to listing
                listing.setImg(filePath.toString());

                System.out.println("saved to: " + filePath.toAbsolutePath());
                //redirect the user
                response.sendRedirect("/listing/success");

            } catch (IOException e) {
                e.printStackTrace();

            }
        }
        return listingService.addListing(listing);
    }

    @GetMapping("/listings")
    public List<Listing> getAllListings(){
        return listingService.getAllListings();
    }

    @GetMapping("/listings/{id}")
    public Listing getListingById(@PathVariable("id") int id){
        return listingService.getListingById(id);
    }

    //Change it to post because we have so many values
    @PostMapping(value="/listing/{id}", consumes = {"multipart/form-data"})
    public ResponseEntity<Void> updateListing(
                            @PathVariable int id,
                            @ModelAttribute Listing listing,
                            @RequestParam(value = "pickupDate") @DateTimeFormat(pattern = "YYYY:mm") String inputPickupDate,
                            @RequestParam(value = "pickupTime") @DateTimeFormat(pattern="HH:mm") String inputPickupTime,
                            @RequestParam ("ingredients") String inputIngredients,
                            @RequestParam(value = "dietaryType", defaultValue = "") List<String> inputDietaryType,
                            @RequestParam(value = "dietaryPreference", defaultValue = "") List<String> inputDietaryPreference,
                            @RequestParam("imageFile") MultipartFile imageFile)
            throws JsonProcessingException {
        //retrieve userid
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User cook = userRepo.findUserByEmail(email);
        //System.out.println("cookid to update: " + cook.getId());

        List<String> pickupTimeList = Arrays.asList(inputPickupTime.split(","));
        List<String> pickupDateList = Arrays.asList(inputPickupDate.split(","));

        System.out.println("UPDATE PICKUP TIMES: " + pickupTimeList);
        System.out.println("UPDATE PICKUP DATE: " + pickupDateList);
        for (int i = 0; i < pickupDateList.toArray().length; i++){
            System.out.println("UPDATE PICKUP TIMES " + i + " " + pickupTimeList.get(i));
            System.out.println("UPDATE PICKUP DATE: " + i + " " + pickupDateList.get(i));
        }

        //find listing
        Listing currListing = listingService.getListingById(id);

        //if cook id != the cookID on listings, redirect
        //if currListing remains unchanged
        if (currListing == null || cook.getId() != listing.getCookId()){
            System.out.println("cook id: " + cook.getId() + " listing cook id: " + listing.getCookId());
            HttpHeaders headers = new HttpHeaders();
            headers.setLocation(URI.create("/cooklisting"));
            return new ResponseEntity<>(headers, HttpStatus.FOUND);
        } else {

            System.out.println("currlisting: " + currListing);

            //Convert HTML Param into list to set listing
            List<String> ingredientsList = List.of(inputIngredients.split(","));
            currListing.setIngredients(ingredientsList);

            //Set with the current listing info
            currListing.setName(listing.getName());
            currListing.setDescription(listing.getDescription());
            currListing.setPortions(listing.getPortions());
            currListing.setPrice(listing.getPrice());
            //currListing.setMealRating(listing.getMealRating());
            currListing.setStreetAddress(listing.getStreetAddress());
            currListing.setCityAddress(listing.getCityAddress());
            currListing.setStateAddress(listing.getStateAddress());
            currListing.setPostcodeAddress(listing.getPostcodeAddress());

            //add pickup time and date
            currListing.setPickupTimes(pickupTimeList);
            currListing.setPickupDate(pickupDateList);

            //if empty then assign NULL
            if (inputDietaryType == null){
                currListing.setDietaryType(null);
            } else {
                currListing.setDietaryType(inputDietaryType);
            }

            //if empty then assign NULL
            if (inputDietaryPreference == null){
                currListing.setDietaryPreferences(null);
            } else {
                currListing.setDietaryPreferences(inputDietaryPreference);
            }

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
                    //String result = filePath.toString().replace('\\', '/');
                    //result = result.replace("src/main/resources/static/", ""); //cant just change the upload directory - need this here

                    //save img link to listing
                    currListing.setImg(filePath.toString());

                    System.out.println("saved to: " + filePath.toAbsolutePath());

                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            listingService.updateListing(currListing);
            HttpHeaders headers = new HttpHeaders();
            headers.setLocation(URI.create("/cooklisting"));
            return new ResponseEntity<>(headers, HttpStatus.FOUND);
        }
    }

    @PostMapping(value="/listing/delete/{id}")
    public ResponseEntity<Void> deleteListingById(
            @PathVariable int id ){

        //find listing
        Listing currListing = listingService.getListingById(id);
        System.out.println("listing to delete: " + currListing);

        listingService.deleteByListingId(id);
        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create("/cooklisting"));
        return new ResponseEntity<>(headers, HttpStatus.FOUND);
    }

    @GetMapping("/listings/cook/{id}")
    public List<Listing> getListingByCookId(@PathVariable("id") int id){
        return listingService.getListingsByCookId(id);
    }

}
