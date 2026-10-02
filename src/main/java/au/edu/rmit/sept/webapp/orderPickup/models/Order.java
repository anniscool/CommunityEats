package au.edu.rmit.sept.webapp.orderPickup.models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Order {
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

    //constructor as without, it crashes when we reach the rest of the getters/setters
    public Order(){
        this.orderItems = new ArrayList<>();
    }

    public Order(long id, String orderStatus, String cookStatus, int quantity, Date pickupDate,
                 Time pickupTime, Time timePlaced, double total, int buyerID) {

        this.id = id;
        this.orderStatus = OrderStatus.valueOf(orderStatus);
        this.cookStatus = CookStatus.fromDatabaseValue(cookStatus);
        this.quantity = quantity;
        this.pickupDate = pickupDate;
        this.pickupTime = pickupTime;
        this.timePlaced = timePlaced;
        this.total = total;

        // the foreign keys
        this.buyerID = buyerID;
    }



    public Order(long id, String orderStatus, String cookStatus, int quantity, Date pickupDate,
            Time pickupTime, Time timePlaced, double total, int buyerID, Time completedAt) {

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

    // not directly stored inside Orders table.
    // this is loaded from OrderItems.
    private List<OrderItem> orderItems = new ArrayList<>();

    // this is loaded from users for customer name display ^^
    private String customerName;

    // this is to get the total amount of items in an order
    public int getTotalItemCount() {
        return orderItems.stream().mapToInt(OrderItem::getQuantity).sum();
    }

    public int getUniqueItemCount() {
        return orderItems.size();
    }

    // returns how many items are prepared
    public long getPreparedItemCount() {
        return orderItems.stream().filter(OrderItem::isPrepared).count();
    }

    // boolean whether items are prepared (used to allow cook to mark ready when true)
    public boolean areAllItemsPrepared() {
        return !orderItems.isEmpty() && orderItems.stream().allMatch(OrderItem::isPrepared);
    }

    // GETTERS AND SETTERS TO ACCESS DATA

    // public long getId() {return id;}
    public String getOrderStatus() {
        return orderStatus.name();
    }
    public String getCookStatus() {
        return cookStatus.name();
    }

    // find the latest date and time amongst the order items
    // set the ORDER'S pickup time and date to the latest one
    public void setLatestPickupDateTime() {
        Date latestDate = new Date();
        Time latestTime =  new Time(latestDate.getTime());

        if (orderItems.isEmpty()) {
            throw new RuntimeException("Order is empty");
        }

        for (OrderItem item : orderItems) {
            if (latestDate.before(item.getDatePickup())) {
                latestDate = item.getDatePickup();
                latestTime = item.getTimePickup();
            }
        }

        this.pickupDate = latestDate;
        this.pickupTime = latestTime;

    }

//    public int getQuantity() {return quantity;}
//    public Date getPickupDate() {return pickupDate;}
//    public Time getPickupTime() {return pickupTime;}
//    public Time getTimePlaced() {return timePlaced;}
//    public double getTotal() {return total;}
//    public int getMealID() {return mealID;}
//    public int getBuyerID() {return buyerID;}
//
//    public void setOrderStatus(OrderStatus orderStatus) {this.orderStatus = orderStatus;}
//    public void setCookStatus(CookStatus cookStatus) {this.cookStatus = cookStatus;}
//    public void setQuantity(int quantity) {this.quantity = quantity;}
//    public void setPickupDate(Date pickupDate) {this.pickupDate = pickupDate;}
//    public void setPickupTime(Time pickupTime) {this.pickupTime = pickupTime;}
//    public void setTimePlaced(Time timePlaced) {this.timePlaced = timePlaced;}
//    public void setTotal(double total) {this.total = total;}

}