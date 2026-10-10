package au.edu.rmit.sept.webapp.orderPickup.controllers;

import au.edu.rmit.sept.webapp.orderPickup.models.CookStatus;
import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderItem;
import au.edu.rmit.sept.webapp.orderPickup.services.CookDashboardService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
public class CookDashboardController {
    private final CookDashboardService cookDashboardService;

    public CookDashboardController(CookDashboardService cookDashboardService) {
        this.cookDashboardService = cookDashboardService;
    }

    // get all active orders for a cook
    @GetMapping("/cook/{cookID}/active")
    public ResponseEntity<List<Order>> getActiveOrders(@PathVariable int cookID) {
        List<Order> orders = cookDashboardService.getActiveOrdersByCookID(cookID);
        return ResponseEntity.ok(orders);
    }

    // get orders for a cook filtered by status
    @GetMapping("/cook/{cookID}/status/{status}")
    public ResponseEntity<List<Order>> getOrdersByStatus(@PathVariable int cookID, @PathVariable CookStatus status) {
        List<Order> orders = cookDashboardService.getOrdersByCookIDAndStatus(cookID, status);
        return ResponseEntity.ok(orders);
    }

    // get a single order
    @GetMapping("/{orderID}")
    public ResponseEntity<Order> getOrderByID(@PathVariable long orderID) {
        Optional<Order> order = cookDashboardService.getOrderByID(orderID);

        if (order.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(order.get());
    }

    // get all items belonging to an order
    @GetMapping("/{orderID}/items")
    public ResponseEntity<List<OrderItem>> getOrderItems(@PathVariable long orderID, @PathVariable int cookID) {
        List<OrderItem> items = cookDashboardService.getItemsByOrderID(orderID, cookID);
        return ResponseEntity.ok(items);
    }

    // get number of active orders for a cook
    @GetMapping("/cook/{cookID}/active/count")
    public ResponseEntity<Long> getActiveOrderCount(@PathVariable int cookID) {
        long count = cookDashboardService.getActiveOrderCount(cookID);
        return ResponseEntity.ok(count);
    }

    // get number of orders for a cook with a particular status
    @GetMapping("/cook/{cookID}/status/{status}/count")
    public ResponseEntity<Long> getOrderCountByStatus(@PathVariable int cookID, @PathVariable CookStatus status) {
        long count = cookDashboardService.getOrderCountByCookStatus(cookID, status);
        return ResponseEntity.ok(count);
    }

    // put the cook-side status of an order
    @PutMapping("/{orderID}/cook/{cookID}/status")
    public ResponseEntity<Void> updateCookStatus(@PathVariable long orderID, @PathVariable int cookID,
                                                 @RequestParam CookStatus status) {
        boolean updated = cookDashboardService.updateCookStatus(orderID, cookID, status);

        if (!updated) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    // put an order as picked up / completed
    @PutMapping("/{orderID}/cook/{cookID}/pickup")
    public ResponseEntity<Void> markAsPickedUp(@PathVariable long orderID, @PathVariable int cookID) {
        boolean updated = cookDashboardService.markOrderAsPickedUp(orderID, cookID);

        if (!updated) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    // put an individual order item as prepared/not prepared
    @PutMapping("/{orderID}/items/{orderItemID}/prepared")
    public ResponseEntity<Void> updateItemPrepared(@PathVariable long orderID,
                                                   @PathVariable long orderItemID,
                                                   @RequestParam int cookID,
                                                   @RequestParam boolean prepared) {
        boolean updated = cookDashboardService.updateItemPrepared(orderItemID, orderID, cookID, prepared);

        if (!updated) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    // get and count completed orders between two dates
    @GetMapping("/cook/{cookID}/completed/count")
    public ResponseEntity<Long> getCompletedOrderCount(@PathVariable int cookID, @RequestParam LocalDateTime start,
                                                       @RequestParam LocalDateTime end) {
        long count = cookDashboardService.getCompletedOrderCountBetween(cookID, start, end);
        return ResponseEntity.ok(count);
    }

    // get earnings between two dates
    @GetMapping("/cook/{cookID}/earnings")
    public ResponseEntity<BigDecimal> getEarnings(@PathVariable int cookID, @RequestParam LocalDateTime start,
                                                  @RequestParam LocalDateTime end) {
        BigDecimal earnings = cookDashboardService.getEarningsBetween(cookID, start, end);
        return ResponseEntity.ok(earnings);
    }

    // get the cook's ten most recent historical orders
    @GetMapping("/cook/{cookID}/history")
    public ResponseEntity<List<Order>> getOrderHistory(@PathVariable int cookID) {
        List<Order> orders = cookDashboardService.getLastTenHistoryOrders(cookID);
        return ResponseEntity.ok(orders);
    }
}