package au.edu.rmit.sept.webapp.orderPickup.services;

import au.edu.rmit.sept.webapp.orderPickup.models.CookStatus;
import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderItem;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface CookDashboardService {

    List<Order> getActiveOrdersByCookID(int cookID);
    List<Order> getOrdersByCookIDAndStatus(int cookID, CookStatus status);
    Optional<Order> getOrderByID(long orderID);
    List<OrderItem> getItemsByOrderID(long orderID, int cookID);
    long getActiveOrderCount(int cookID);
    long getOrderCountByCookStatus(int cookID, CookStatus status);
    boolean updateCookStatus(long orderID, int cookID, CookStatus status);
    boolean markOrderAsPickedUp(long orderID, int cookID);
    boolean updateItemPrepared(long orderItemID, long orderID, int cookID, boolean prepared);
    long getCompletedOrderCountBetween(int cookID, LocalDateTime start, LocalDateTime end);
    BigDecimal getEarningsBetween(int cookID, LocalDateTime start, LocalDateTime end);
    List<Order> getLastTenHistoryOrders(int cookID);
    List<Order> getAllHistoryOrders(int cookID);
}