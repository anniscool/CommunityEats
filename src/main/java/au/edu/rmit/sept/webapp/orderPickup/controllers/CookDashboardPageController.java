package au.edu.rmit.sept.webapp.orderPickup.controllers;

import au.edu.rmit.sept.webapp.orderPickup.models.CookStatus;
import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.services.CookDashboardService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Controller
public class CookDashboardPageController {
    private final CookDashboardService cookDashboardService;

    public CookDashboardPageController(CookDashboardService cookDashboardService) {
        this.cookDashboardService = cookDashboardService;
    }

    @GetMapping("/cookDashboard")
    public String showOrderDashboard(
            @RequestParam(defaultValue = "all") String filter, @RequestParam(defaultValue = "1") int cookID,
            Model model) {
        List<Order> orders;

        // gets the orders depending on the selected filter
        switch (filter) {
            case "new":
                orders = cookDashboardService.getOrdersByCookIDAndStatus(cookID, CookStatus.NEW_ORDER);
                break;

            case "preparing":
                orders = cookDashboardService.getOrdersByCookIDAndStatus(cookID, CookStatus.PREPARING);
                break;

            case "ready":
                orders = cookDashboardService.getOrdersByCookIDAndStatus(cookID, CookStatus.READY);
                break;

            default: orders = cookDashboardService.getActiveOrdersByCookID(cookID);filter = "all";
                break;
        }

        // loads the order items for every displayed order
        loadOrderItems(orders, cookID);

        // gets the last ten completed or historical orders
        List<Order> historyOrders = cookDashboardService.getAllHistoryOrders(cookID);
        loadOrderItems(historyOrders, cookID);

        // gets today's date range for dashboard statistics
        LocalDateTime startOfToday = LocalDate.now().atStartOfDay();
        LocalDateTime now = LocalDateTime.now();

        // dashboard counts
        long activeOrderCount = cookDashboardService.getActiveOrderCount(cookID);
        long newOrderCount = cookDashboardService.getOrderCountByCookStatus(cookID, CookStatus.NEW_ORDER);
        long preparingOrderCount = cookDashboardService.getOrderCountByCookStatus(cookID, CookStatus.PREPARING);
        long readyOrderCount = cookDashboardService.getOrderCountByCookStatus(cookID, CookStatus.READY);
        long completedToday = cookDashboardService.getCompletedOrderCountBetween(cookID, startOfToday, now);
        BigDecimal todayEarnings = cookDashboardService.getEarningsBetween(cookID, startOfToday, now);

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

        return "orderPickup/cookDashboard";
    }

    // loads the items belonging to each order
    private void loadOrderItems(List<Order> orders, int cookID) {
        for (Order order : orders) {
            order.setOrderItems(
                    cookDashboardService.getItemsByOrderID(order.getId(), cookID)
            );
        }
    }
}