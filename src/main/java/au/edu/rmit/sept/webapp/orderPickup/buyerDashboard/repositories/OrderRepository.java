package au.edu.rmit.sept.webapp.orderPickup.repositories;

import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderItem;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    List<Order> findAllActive();
    List<Order> findByStatus(OrderStatus orderStatus);
    Optional<Order> findByID(int orderID);
    List<OrderItem> findItemsByOrderID(int orderID);
    int countActiveOrders();
    int countByStatus(OrderStatus orderStatus);

    int updateStatus(
            int orderID,
            OrderStatus orderStatus
    );

    int markAsPickedUp(
            int orderID,
            LocalDateTime completedAt
    );

    int updateItemPrepared(
            int orderItemID,
            boolean prepared
    );

    int countCompletedBetween(
            LocalDateTime start,
            LocalDateTime end
    );

    float getEarningsBetween(
            LocalDateTime start,
            LocalDateTime end
    );

    List<Order> findLastTenHistoryOrders();
}
