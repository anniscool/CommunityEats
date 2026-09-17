package au.edu.rmit.sept.webapp.orderPickup.buyerDashboard.models;

import lombok.Getter;
import lombok.Setter;

import java.sql.Time;                   // FIXME: I don't think this is correct
import java.util.Date;



// FIXME: CHECK WITH TEAM ON FORMAT
@Getter
@Setter
public class Order {
    private int id;
    private OrderStatus orderStatus;
    private CookStatus cookStatus;
    private int quantity;
    private Date pickpuDate;
    private Time pickupTime;
    private Time timePlaced;
    private double total;

    // FOREIGN KEYS
    private int mealID;
    private int buyerID;

    // TODO: GET THE COOKSTATUS TOO
    public Order(int id, String orderStatus, int quantity, Date pickupDate,
                 Time pickupTime, Time timePlaced,  double total, int mealID, int buyerID) {
        this.id = id;
        this.orderStatus = OrderStatus.valueOf(orderStatus);
        this.quantity = quantity;
        this.pickpuDate = pickupDate;
        this.pickupTime = pickupTime;
        this.timePlaced = timePlaced;
        this.total = total;

        // the Foreign Keys
        this.mealID = mealID;
        this.buyerID = buyerID;
    }

}