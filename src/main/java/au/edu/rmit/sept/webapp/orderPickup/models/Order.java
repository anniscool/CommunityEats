package au.edu.rmit.sept.webapp.orderPickup.models;

import lombok.Getter;
import lombok.Setter;

import java.sql.Time;                   // FIXME: I don't think this is correct
import java.util.Date;



// FIXME: CHECK WITH TEAM ON FORMAT
@Getter
@Setter
public class Order {
    private long id;
    private OrderStatus orderStatus;
    private CookStatus cookStatus;
    private int quantity;
    private Date getPickupDate;
    private Time pickupTime;
    private Time timePlaced;
    private double total;

    // FOREIGN KEYS
    private int mealID;
    private int buyerID;

    public Order(long id, String orderStatus, String cookStatus, int quantity, Date pickupDate,
                 Time pickupTime, Time timePlaced,  double total, int mealID, int buyerID) {
        this.id = id;
        this.orderStatus = OrderStatus.valueOf(orderStatus);
        this.cookStatus = CookStatus.valueOf(cookStatus);
        this.quantity = quantity;
        this.getPickupDate = pickupDate;
        this.pickupTime = pickupTime;
        this.timePlaced = timePlaced;
        this.total = total;

        // the Foreign Keys
        this.mealID = mealID;
        this.buyerID = buyerID;
    }


    // GETTERS AND SETTERS TO ACCESS DATA

    public long getId() {return id;}
    public String getOrderStatus() {return orderStatus.name();}
    public String getCookStatus() {return cookStatus.name();}
    public int getQuantity() {return quantity;}
    public Date getPickupDate() {return getPickupDate;}
    public Time getPickupTime() {return pickupTime;}
    public Time getTimePlaced() {return timePlaced;}
    public double getTotal() {return total;}
    public int getMealID() {return mealID;}
    public int getBuyerID() {return buyerID;}

    public void setOrderStatus(OrderStatus orderStatus) {this.orderStatus = orderStatus;}
    public void setCookStatus(CookStatus cookStatus) {this.cookStatus = cookStatus;}
    public void setQuantity(int quantity) {this.quantity = quantity;}
    public void setPickupDate(Date pickupDate) {this.getPickupDate = pickupDate;}
    public void setPickupTime(Time pickupTime) {this.pickupTime = pickupTime;}
    public void setTimePlaced(Time timePlaced) {this.timePlaced = timePlaced;}
    public void setTotal(double total) {this.total = total;}

}