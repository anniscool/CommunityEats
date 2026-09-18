package au.edu.rmit.sept.webapp.orderPickup.controllers;

import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderWithMealCook;
import au.edu.rmit.sept.webapp.orderPickup.services.BuyerDashService;
import au.edu.rmit.sept.webapp.userManagement.signUp.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Collection;

import au.edu.rmit.sept.webapp.userManagement.logIn.ReturningUserRepository;


@Controller
@RequestMapping("/buyerDashboard")
public class BuyerDashController {

    private BuyerDashService service;

    @Autowired
    private ReturningUserRepository userRepo;

    @Autowired
    public BuyerDashController(BuyerDashService service) {
        this.service = service;
    }

    //@GetMapping("/buyerDashboard")
    @GetMapping
    String all(Model model) {

        // need to get the user id tho
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User buyer = userRepo.findUserByEmail(email);

        Collection<OrderWithMealCook> orders = service.getAllCurrentOrderDetailsByBuyerID((long) buyer.getId());
        Collection<OrderWithMealCook> pastOrders = service.getAllPastOrderDetailsByBuyerID((long) buyer.getId());

        model.addAttribute("orders", orders);
        model.addAttribute("buyer", buyer);
        model.addAttribute("pastOrders", pastOrders);

        // need to accept the user ID as a parameter - shouldn't be able to be modified
        // get the order list by user ID

        return "orderPickup/buyerDashboard.html";
    }

    @PostMapping("/order/new")
    public String placeNewOrder(@ModelAttribute Order order) {
        System.out.println(order.toString());
        order = this.service.placeOrder(order);
        return "redirect:/buyerDashboard";
    }

    @PostMapping("/{id}")
    /**
     * Use a POST request instead of delete to cancel an order
     */
    public String delete(@PathVariable long id) {
        this.service.cancelOrder(id);
        return "redirect:/buyerDashboard";
    }
}
