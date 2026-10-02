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
//used to submit search/filter/sort data
public class SearchFilterSort {
    private String search;
    private String sort;

    private String cuisineType;
    private List<String> dietaryType; //dietary restrictions
    private List<String> dietaryPreferences; //extension sprint 2

    private String minPrice;
    private String maxPrice;

    private String suburb;

}
