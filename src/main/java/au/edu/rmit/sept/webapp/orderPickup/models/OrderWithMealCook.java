package au.edu.rmit.sept.webapp.orderPickup.models;

import lombok.Getter;
import lombok.Setter;

import java.sql.Date;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class OrderWithMealCook {

    // order attributes
    private long id;
    private OrderStatus orderStatus;
    private CookStatus cookStatus;
    private int quantity;
    private Date pickupDate;
    private Time pickupTime;
    private Time timePlaced;
    private double total;
    private Time completedAt;

    // FOREIGN KEYS
    private int buyerID;


    // get pickup details from the meal listing itself
    private String street;
    private String city;
    private String state;
    private int postcode;

    // order items - contains all the meal details needed
    private List<OrderItem> orderItems;


    // just get the order
    // load the meal details and add the order items later
    public OrderWithMealCook(long id, String orderStatus, String cookStatus, int quantity, Date pickupDate,
                             Time pickupTime, Time timePlaced, double total, int buyerID, Time completedAt) {

        //super(id, orderStatus, cookStatus, quantity, pickupDate, pickupTime, timePlaced, total, mealID, buyerID, completedAt);


        this.id = id;
        this.orderStatus = OrderStatus.valueOf(orderStatus);
        this.cookStatus = CookStatus.fromDatabaseValue(cookStatus);
        this.quantity = quantity;
        this.pickupDate = pickupDate;
        this.pickupTime = pickupTime;
        this.timePlaced = timePlaced;
        this.total = total;

        this.completedAt = completedAt;

        // the foreign keys
        this.buyerID = buyerID;
    }


//    public OrderWithMealCook(long id, String orderStatus, String cookStatus, Date pickupDate,
//                             Time pickupTime, Time timePlaced, double total, int buyerID,
//                             String street, String city, String state, int postcode) {
//
//        //super(id, orderStatus, cookStatus, quantity, pickupDate, pickupTime, timePlaced, total, mealID, buyerID);
//
//        this.id = id;
//        this.orderStatus = OrderStatus.valueOf(orderStatus);
//        this.cookStatus = CookStatus.fromDatabaseValue(cookStatus);
//        this.pickupDate = pickupDate;
//        this.pickupTime = pickupTime;
//        this.timePlaced = timePlaced;
//        this.total = total;
//
//        // the foreign keys
//        this.buyerID = buyerID;
//
//        // the order pickup details - retrieve from the meal listings table
//        this.street = street;
//        this.city = city;
//        this.state = state;
//        this.postcode = postcode;
//
//    }
//
//    // allows for new object with empty fields to be initialized
//    public OrderWithMealCook() {
//        // do nothing
//    }


    public OrderWithMealCook(long id, String orderStatus, String cookStatus, int quantity, Date pickupDate,
                             Time pickupTime, Time timePlaced, double total, int buyerID, Time completedAt,
                             String street, String city, String state, int postcode) {

        //super(id, orderStatus, cookStatus, quantity, pickupDate, pickupTime, timePlaced, total, mealID, buyerID, completedAt);


        this.id = id;
        this.orderStatus = OrderStatus.valueOf(orderStatus);
        this.cookStatus = CookStatus.fromDatabaseValue(cookStatus);
        this.quantity = quantity;
        this.pickupDate = pickupDate;
        this.pickupTime = pickupTime;
        this.timePlaced = timePlaced;
        this.total = total;

        this.completedAt = completedAt;

        // the foreign keys
        this.buyerID = buyerID;


        // hte order pickup details to be retrieved from the meal listings table
        this.street = street;
        this.city = city;
        this.state = state;
        this.postcode = postcode;
    }
}
