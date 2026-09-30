package au.edu.rmit.sept.webapp.mealListing.internal;

import lombok.Getter;
import lombok.Setter;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import java.time.LocalTime;
import java.time.LocalDate;

import java.util.Date;
import java.util.List;

@Getter
@Setter
public class Listing {
    private int id;
    //add later
    //private String userId;
    private String name;
    private String description;
    private String img;

    private CuisineType cuisineType;
    //changed to list
    private List<String> dietaryType; //refers to the dietary restrictions

    //change in sprint 2
    private List<String> ingredients;
    private double price;
    private int portions;

    //address
    private String streetAddress;
    private String cityAddress;
    private int postcodeAddress;
    private String stateAddress;

    //extra
    private List<String> pickupDate;
    private List<String> pickupTimes; //temporary for now, store as LocalTime laters
    private LocalDate dateReleased;
    private double mealRating;

    //status

    //Changed to cookId as lombok only recognises camel case -- avoid having two capital letters at the end
    private int cookId;

    //extension: dietary filters
    private List<String> dietaryPreferences;
}
