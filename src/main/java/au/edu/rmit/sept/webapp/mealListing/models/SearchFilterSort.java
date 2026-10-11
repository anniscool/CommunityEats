package au.edu.rmit.sept.webapp.mealListing.models;

import lombok.Getter;
import lombok.Setter;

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
