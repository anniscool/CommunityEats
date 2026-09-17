package au.edu.rmit.sept.webapp.orderPickup.controllers;

import au.edu.rmit.sept.webapp.orderPickup.models.CookStatus;
import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.services.OrderService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Controller
public class OrderPageController {
    private final OrderService orderService;

    public OrderPageController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/order")
    public String showOrderDashboard(
            @RequestParam(defaultValue = "all") String filter, @RequestParam(defaultValue = "1") int cookID,
            Model model) {
        List<Order> orders;

        // gets the orders depending on the selected filter
        switch (filter) {
            case "new":
                orders = orderService.getOrdersByCookIDAndStatus(cookID, CookStatus.NEW_ORDER);
                break;

            case "preparing":
                orders = orderService.getOrdersByCookIDAndStatus(cookID, CookStatus.PREPARING);
                break;

            case "ready":
                orders = orderService.getOrdersByCookIDAndStatus(cookID, CookStatus.READY);
                break;

            default: orders = orderService.getActiveOrdersByCookID(cookID);filter = "all";
                break;
        }

        // loads the order items for every displayed order
        loadOrderItems(orders);

        // gets the last ten completed or historical orders
        List<Order> historyOrders = orderService.getLastTenHistoryOrders(cookID);
        loadOrderItems(historyOrders);

        // gets today's date range for dashboard statistics
        LocalDateTime startOfToday = LocalDate.now().atStartOfDay();
        LocalDateTime now = LocalDateTime.now();

        // dashboard counts
        long activeOrderCount = orderService.getActiveOrderCount(cookID);
        long newOrderCount = orderService.getOrderCountByCookStatus(cookID, CookStatus.NEW_ORDER);
        long preparingOrderCount = orderService.getOrderCountByCookStatus(cookID, CookStatus.PREPARING);
        long readyOrderCount = orderService.getOrderCountByCookStatus(cookID, CookStatus.READY);
        long completedToday = orderService.getCompletedOrderCountBetween(cookID, startOfToday, now);
        BigDecimal todayEarnings = orderService.getEarningsBetween(cookID, startOfToday, now);

        // calculates the total shown in the order history tab
        BigDecimal historyTotal = historyOrders.stream()
                .map(order -> BigDecimal.valueOf(order.getTotal()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // sends all required data to the thymeleaf page
        model.addAttribute("orders", orders);
        model.addAttribute("historyOrders", historyOrders);

        model.addAttribute("filter", filter);
        model.addAttribute("cookID", cookID);

        model.addAttribute("activeOrderCount", activeOrderCount);
        model.addAttribute("newOrderCount", newOrderCount);
        model.addAttribute("preparingOrderCount", preparingOrderCount);
        model.addAttribute("readyOrderCount", readyOrderCount);

        model.addAttribute("completedToday", completedToday);
        model.addAttribute("todayEarnings", todayEarnings);
        model.addAttribute("historyTotal", historyTotal);

        return "orderPickup/order";
    }

    // loads the items belonging to each order
    private void loadOrderItems(List<Order> orders) {
        for (Order order : orders) {
            order.setOrderItems(orderService.getItemsByOrderID(order.getId()));
        }
    }
}