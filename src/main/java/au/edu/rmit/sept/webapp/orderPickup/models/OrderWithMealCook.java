package au.edu.rmit.sept.webapp.orderPickup.models;

import lombok.Getter;
import lombok.Setter;

import java.sql.Date;
import java.sql.Time;

@Getter
@Setter
public class OrderWithMealCook extends Order {
    // cook attributes
    private String firstName;
    private String lastName;
    private String street;
    private String city;
    private String state;
    private int postcode;

    // meal attributes
    private double price;
    private String mealName;


    public OrderWithMealCook(long id, String orderStatus, String cookStatus, int quantity, Date pickupDate,
                 Time pickupTime, Time timePlaced, double total, int mealID, int buyerID,
                 String firstName, String lastName, String street, String city, String state, int postcode, double price, String mealName) {

        super(id, orderStatus, cookStatus, quantity, pickupDate, pickupTime, timePlaced, total, mealID, buyerID);

        this.firstName = firstName;
        this.lastName = lastName;
        this.street = street;
        this.city = city;
        this.state = state;
        this.postcode = postcode;

        this.price = price;
        this.mealName = mealName;
    }

    public OrderWithMealCook() {
        // do nothing
    }


    public OrderWithMealCook(long id, String orderStatus, String cookStatus, int quantity, Date pickupDate,
                             Time pickupTime, Time timePlaced, double total, int mealID, int buyerID, Time completedAt,
                             String firstName, String lastName, String street, String city, String state, int postcode, double price, String mealName) {

        super(id, orderStatus, cookStatus, quantity, pickupDate, pickupTime, timePlaced, total, mealID, buyerID, completedAt);

        this.firstName = firstName;
        this.lastName = lastName;
        this.street = street;
        this.city = city;
        this.state = state;
        this.postcode = postcode;

        this.price = price;
        this.mealName = mealName;
    }
}
