package au.edu.rmit.sept.webapp.orderPickup.models;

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
    private int quantity;
    private Date pickpuDate;
    private Time pickupTime;
    private Time timePlaced;

    public Order(int id, String orderStatus, int quantity, Date pickupDate, Time pickupTime, Time timePlaced) {
        this.id = id;
        this.orderStatus = OrderStatus.valueOf(orderStatus);
        this.quantity = quantity;
        this.pickpuDate = pickupDate;
        this.pickupTime = pickupTime;
        this.timePlaced = timePlaced;
    }

    // TODO: Add the userID
}