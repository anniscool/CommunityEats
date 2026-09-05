package au.edu.rmit.sept.webapp.orderPickup.order;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class orderController {
    @GetMapping("/buyerDashboard")
    public String home(Model model){
        return "orderPickup/buyerDashboard.html";
    }

    @GetMapping("/order")
    public String order() {
        return "orderPickup/order.html";
    }
}
