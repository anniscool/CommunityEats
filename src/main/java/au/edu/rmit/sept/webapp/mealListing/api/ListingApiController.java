package au.edu.rmit.sept.webapp.mealListing.api;

import au.edu.rmit.sept.webapp.mealListing.internal.Listing;
import au.edu.rmit.sept.webapp.mealListing.internal.ListingWithCook;
import au.edu.rmit.sept.webapp.mealListing.internal.listingRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ListingApiController {
    private final static String uploadDirectory = "src/main/resources/static/images/mealListingImages";

    @Autowired
    listingRepository listingRepository;

    @PostMapping(value="/listing", consumes = {"multipart/form-data"})
    public int addListing(@ModelAttribute Listing listing, @RequestParam ("ingredients") String inputIngredients,
                          @RequestParam(value = "dietaryType", defaultValue = "") List<String> inputDietaryType,
                          @RequestParam(value = "streetAddress") String streetAddress ,
                          @RequestParam(value = "streetAddressSuite", defaultValue="") String streetAddressSuite ,
                          @RequestParam(value = "cityAddress") String cityAddress ,
                          @RequestParam(value = "postcodeAddress") int postcodeAddress ,
                          @RequestParam(value = "stateAddress") String stateAddress ,
                          @RequestParam("imageFile") MultipartFile imageFile, HttpServletResponse response)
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
        if (streetAddressSuite.isEmpty()){
            //Put address together
            String address = streetAddress + "," + cityAddress + "," + stateAddress + " " + postcodeAddress;
            listing.setAddress(address);
        } else {
            String address = streetAddress + "," + cityAddress + "," + stateAddress + " " + postcodeAddress + " Suite " + streetAddressSuite;
            listing.setAddress(address);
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

    @PutMapping("/listing")
    public int updateListing(@RequestBody Listing listing){
        return listingRepository.updateListing(listing);
    }

    @PostMapping("/listing/{id}")
    public int deleteListingById(@PathVariable("id") int id){
        return listingRepository.deleteByListingId(id);
    }

    /*uploads images. ref https://mkyong.com/spring-boot/spring-boot-file-upload-example/ and https://www.youtube.com/watch?v=4O3jwbhWk4w

    @PostMapping("/listing/img")
    public ResponseEntity<String> uploadImage(@RequestParam MultipartFile file) throws IOException {
        File directory = new File(uploadDirectory);

        String fileType = file.getContentType();

        if (fileType == null || !allowedTypes.contains(fileType)){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("please upload either a jpeg or png");
        }

        if (directory.exists()){
            directory.mkdir();
        }

        Path filePath = Paths.get(uploadDirectory).resolve(file.getOriginalFilename());
        Files.write(filePath, file.getBytes());
        System.out.println("saved to: " + filePath.toAbsolutePath());
        return ResponseEntity.ok("file uploaded " + file.getOriginalFilename());
    }

    makes the url from the saved image. ref = https://medium.com/@dulanjayasandaruwan1998/uploading-images-in-a-spring-boot-project-a-step-by-step-guide-8a55248ea520
    @GetMapping("/listing/img/{filename}")
    public ResponseEntity<org.springframework.core.io.Resource> getImage(@PathVariable String filename) {
        try {

            Path filePath = Paths.get(uploadDirectory).resolve(filename);
            System.out.println("looking for: " + filePath.toAbsolutePath());

            org.springframework.core.io.Resource resource = new UrlResource(filePath.toUri());

            if (resource.exists()) {
                return ResponseEntity.ok()
                        .contentType(MediaType.IMAGE_JPEG)
                        .body(resource);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (MalformedURLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }*/

    @GetMapping("/listings/cook/{id}")
    public List<Listing> getListingByCookId(@PathVariable("id") int id){
        return listingRepository.getListingsByCookId(id);
    }

}
