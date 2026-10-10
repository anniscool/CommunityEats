package au.edu.rmit.sept.webapp.orderPickup.repositories;

import au.edu.rmit.sept.webapp.orderPickup.models.CookStatus;
import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderItem;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface CookDashboardRepository {

    List<Order> findActiveOrdersByCookID(int cookID);
    List<Order> findByCookIDAndStatus(int cookID, CookStatus status);
    Optional<Order> findById(long orderID);
    List<OrderItem> findItemsByOrderID(long orderID, int cookID);
    long countActiveOrders(int cookID);
    long countByCookStatus(int cookID, CookStatus status);
    int updateCookStatus(long orderID, int cookID, CookStatus status);
    int markAsPickedUp(long orderID, int cookID, LocalDateTime completedAt);
    int updateItemPrepared(long orderItemID, long orderID, int cookID, boolean prepared);
    long countCompletedBetween(int cookID, LocalDateTime start, LocalDateTime end);
    BigDecimal getEarningsBetween(int cookID, LocalDateTime start, LocalDateTime end);
    List<Order> findLastTenHistoryOrders(int cookID);
    List<Order> fetchPickedUpOrdersByOrderID(long cookID);
}