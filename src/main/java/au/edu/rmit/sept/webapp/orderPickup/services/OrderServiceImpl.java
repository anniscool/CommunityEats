package au.edu.rmit.sept.webapp.orderPickup.services;

import au.edu.rmit.sept.webapp.orderPickup.models.CookStatus;
import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderItem;
import au.edu.rmit.sept.webapp.orderPickup.repositories.OrderRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public List<Order> getActiveOrdersByCookID(int cookID) {
        return orderRepository.findActiveOrdersByCookID(cookID);
    }

    @Override
    public List<Order> getOrdersByCookIDAndStatus(int cookID, CookStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Cook status cannot be null");
        }
        return orderRepository.findByCookIDAndStatus(cookID, status);
    }

    @Override
    public Optional<Order> getOrderByID(long orderID) {
        if (orderID <= 0) {
            throw new IllegalArgumentException("Order ID must be greater than 0");
        }
        return orderRepository.findById(orderID);
    }

    @Override
    public List<OrderItem> getItemsByOrderID(long orderID) {
        if (orderID <= 0) {
            throw new IllegalArgumentException("Order ID must be greater than 0");
        }
        return orderRepository.findItemsByOrderID(orderID);
    }

    @Override
    public long getActiveOrderCount(int cookID) {
        return orderRepository.countActiveOrders(cookID);
    }

    @Override
    public long getOrderCountByCookStatus(int cookID, CookStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Cook status cannot be null");
        }
        return orderRepository.countByCookStatus(cookID, status);
    }

    @Override
    public boolean updateCookStatus(long orderID, int cookID, CookStatus status) {
        if (orderID <= 0) {
            throw new IllegalArgumentException("Order ID must be greater than 0");
        }

        if (status == null) {
            throw new IllegalArgumentException("Cook status cannot be null");
        }

        int rowsUpdated = orderRepository.updateCookStatus(orderID, cookID, status);
        return rowsUpdated > 0;
    }

    @Override
    public boolean markOrderAsPickedUp(long orderID, int cookID) {
        if (orderID <= 0) {
            throw new IllegalArgumentException("Order ID must be greater than 0");
        }
        LocalDateTime completedAt = LocalDateTime.now();

        int rowsUpdated = orderRepository.markAsPickedUp(orderID, cookID, completedAt);
        return rowsUpdated > 0;
    }

    @Override
    public boolean updateItemPrepared(long orderItemID, long orderID, boolean prepared) {

        if (orderItemID <= 0) {
            throw new IllegalArgumentException("Order item ID must be greater than 0");
        }

        if (orderID <= 0) {
            throw new IllegalArgumentException("Order ID must be greater than 0");
        }

        int rowsUpdated = orderRepository.updateItemPrepared(orderItemID, orderID, prepared);
        return rowsUpdated > 0;
    }

    @Override
    public long getCompletedOrderCountBetween(int cookID, LocalDateTime start, LocalDateTime end) {
        validateDateRange(start, end);

        return orderRepository.countCompletedBetween(cookID, start, end);
    }

    @Override
    public BigDecimal getEarningsBetween(int cookID, LocalDateTime start, LocalDateTime end) {
        validateDateRange(start, end);

        BigDecimal earnings = orderRepository.getEarningsBetween(cookID, start, end);

        // prevent null being returned if there are no completed orders.
        return earnings != null ? earnings : BigDecimal.ZERO;
    }

    @Override
    public List<Order> getLastTenHistoryOrders(int cookID) {
        return orderRepository.findLastTenHistoryOrders(cookID);
    }

    private void validateDateRange(LocalDateTime start, LocalDateTime end) {
        if (start == null || end == null) {
            throw new IllegalArgumentException("Start and end dates cannot be null");
        }

        if (start.isAfter(end)) {
            throw new IllegalArgumentException("Start date cannot be after end date");
        }
    }
}