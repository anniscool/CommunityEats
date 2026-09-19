package au.edu.rmit.sept.webapp.orderPickup.controllers;

import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderWithMealCook;
import au.edu.rmit.sept.webapp.orderPickup.services.BuyerDashService;
import au.edu.rmit.sept.webapp.userManagement.signUp.User;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.awt.*;
import java.util.Collection;

import au.edu.rmit.sept.webapp.userManagement.logIn.ReturningUserRepository;


//NOTE i have changed this into a rest controller, which means your redirects must go into the non-rest controller or use HttpServlet (which i dont recommend)
@RestController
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

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User buyer = userRepo.findUserByEmail(email);

        Collection<OrderWithMealCook> orders = service.getAllCurrentOrderDetailsByBuyerID((long) buyer.getId());
        Collection<OrderWithMealCook> pastOrders = service.getAllPastOrderDetailsByBuyerID((long) buyer.getId());

        model.addAttribute("orders", orders);
        model.addAttribute("buyer", buyer);
        model.addAttribute("pastOrders", pastOrders);

        //change the return
        return "orderPickup/buyerDashboard.html";
    }

    @PostMapping(value = "/order/new", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public void placeNewOrder(@ModelAttribute Order order) {
        System.out.println(order.toString());
        //this.service.placeOrder(order);
        //return "redirect:/buyerDashboard";
    }

    @PostMapping("/{id}")
    /**
     * Use a POST request instead of delete to cancel an order
     */
    public String delete(@PathVariable long id) {
        this.service.cancelOrder(id);
        //change the return
        return "redirect:/buyerDashboard";
    }
}
