package au.edu.rmit.sept.webapp.mealListing.internal;

import lombok.Getter;
import lombok.Setter;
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
    private List<String> dietaryType;

    //change in sprint 2
    private List<String> ingredients;
    private double price;
    private int portions;
    private String address;
    private LocalDate pickupDate;
    private List<String> pickupTimes; //temporary for now, store as LocalTime laters
    private LocalDate dateReleased;
    private double mealRating;
}
