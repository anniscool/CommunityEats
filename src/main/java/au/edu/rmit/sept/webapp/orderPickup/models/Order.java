package au.edu.rmit.sept.webapp.orderPickup.models;

import lombok.Getter;
import lombok.Setter;

import java.sql.Time;                   // FIXME: I don't think this is correct
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


// FIXME: CHECK WITH TEAM ON FORMAT
@Getter
@Setter
public class Order {
    private int orderID;
    private int customerID;
    private String customerName;
    private OrderStatus orderStatus;
    private double totalPrice;
    private String customerNote;

    private LocalDateTime createdAt;
    private LocalDateTime pickupAt;
    private LocalDateTime completedAt;

    // allows multiple meal/items in one order
    private List<OrderItem> orderItems = new ArrayList<>();

    public Order() {
    }

    public Order(
            int orderID,
            int customerID,
            String customerName,
            OrderStatus orderStatus,
            double totalPrice,
            String customerNote,
            LocalDateTime createdAt,
            LocalDateTime pickupAt,
            LocalDateTime completedAt,
            List<OrderItem> orderItems
    ) {
        this.orderID = orderID;
        this.customerID = customerID;
        this.customerName = customerName;
        this.orderStatus = orderStatus;
        this.totalPrice = totalPrice;
        this.customerNote = customerNote;
        this.createdAt = createdAt;
        this.pickupAt = pickupAt;
        this.completedAt = completedAt;
        this.orderItems = orderItems;
    }

    // helper functions
    public int getTotalItemCount() {
        return orderItems.stream().mapToInt(OrderItem::getQuantity).sum();
    }

    public int getPreparedItemCount() {
        return orderItems.stream().filter(OrderItem::isPrepared).mapToInt(OrderItem::getQuantity).sum();
    }

    public int getTotalOrderCount() {
        return orderItems.size();
    }
}
//public class Order {
//    private int id;
//    private OrderStatus orderStatus;
//    private int quantity;
//    private Date pickpuDate;
//    private Time pickupTime;
//    private Time timePlaced;
//
//    public Order(int id, String orderStatus, int quantity, Date pickupDate, Time pickupTime, Time timePlaced) {
//        this.id = id;
//        this.orderStatus = OrderStatus.valueOf(orderStatus);
//        this.quantity = quantity;
//        this.pickpuDate = pickupDate;
//        this.pickupTime = pickupTime;
//        this.timePlaced = timePlaced;
//    }
//
//    // TODO: Add the userID
//}