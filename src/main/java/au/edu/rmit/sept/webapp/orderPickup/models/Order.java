package au.edu.rmit.sept.webapp.orderPickup.models;

import lombok.Getter;
import lombok.Setter;

import java.sql.Date;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Order {

    private int id;
    private OrderStatus orderStatus;
    private CookStatus cookStatus;
    private int quantity;
    private Date pickupDate;
    private Time pickupTime;
    private Time timePlaced;
    private double total;

    // FOREIGN KEYS
    private int mealID;
    private int buyerID;

    public Order(int id, String orderStatus, String cookStatus, int quantity, Date pickupDate,
            Time pickupTime, Time timePlaced, double total, int mealID, int buyerID) {

        this.id = id;
        this.orderStatus = OrderStatus.valueOf(orderStatus);
        this.cookStatus = CookStatus.valueOf(cookStatus);
        this.quantity = quantity;
        this.pickupDate = pickupDate;
        this.pickupTime = pickupTime;
        this.timePlaced = timePlaced;
        this.total = total;

        // the foreign keys
        this.mealID = mealID;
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
}