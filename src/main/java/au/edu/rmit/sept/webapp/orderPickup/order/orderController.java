package au.edu.rmit.sept.webapp.orderPickup.order;

import jakarta.annotation.Nonnull;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class orderController {

    @GetMapping("/buyerDashboard")
    public String buyerDashboard(Model model) {
        return "orderPickup/buyerDashboard.html";
    }

    @GetMapping("/order")
    public String order(
            @RequestParam(defaultValue = "all") String filter,
            @Nonnull Model model) {

        // sends the selected order filter to order.html
        model.addAttribute("filter", filter);
        return "orderPickup/order.html";
    }
}