package au.edu.rmit.sept.webapp.orderPickup;

import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.repositories.BuyerDashRepository;
import au.edu.rmit.sept.webapp.orderPickup.services.BuyerDashService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Collection;


@Controller
@RequestMapping("/buyerDashboard")
public class buyerDashController {

    private BuyerDashService service;

    @Autowired
    public buyerDashController(BuyerDashService service) {
        this.service = service;
    }

    //@GetMapping("/buyerDashboard")
    @GetMapping
    String all(Model model){

        Collection<Order> orders = service.getAllOrders();

        model.addAttribute("orders", orders);

        // need to accept the user ID as a parameter - shouldn't be able to be modified
        // get the order list by user ID

        return "orderPickup/buyerDashboardFragment.html";
    }
}
