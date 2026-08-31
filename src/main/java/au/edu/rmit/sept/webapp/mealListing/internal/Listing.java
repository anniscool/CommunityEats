package au.edu.rmit.sept.webapp.mealListing.internal;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class Listing {
    private int id;
    //add later
    //private String userId;
    private String name;
    private String description;
    private byte[] imgByte;
    private CuisineType cuisineType;
    private DietaryTypes dietaryType;
    //change in sprint 2
    private String ingredients;
    private double price;
    private int portions;
    private String address;
    private Date dateReleased;
    //dates
    //private String date;

    /* not necessary due to lombok
    public Listing(int id, String name, String description, CuisineType cuisineType, DietaryTypes dietaryType, String ingredients, float price, int portions, String address){
        super();
        this.id = id;
        this.name = name;
        this.description = description;
        this.cuisineType = cuisineType;
        this.dietaryType = dietaryType;
        this.ingredients = ingredients;
        this.price = price;
        this.portions = portions;
        this.address = address;
    }

     */

}
