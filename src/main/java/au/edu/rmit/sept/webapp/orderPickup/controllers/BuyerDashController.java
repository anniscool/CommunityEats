package au.edu.rmit.sept.webapp.orderPickup.controllers;

import au.edu.rmit.sept.webapp.orderPickup.models.CookStatus;
import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderStatus;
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
import java.sql.Time;
import java.util.ArrayList;
import java.util.Collection;

import au.edu.rmit.sept.webapp.userManagement.logIn.ReturningUserRepository;
import org.springframework.web.servlet.ModelAndView;


//NOTE i have changed this into a rest controller, which means your redirects must go into the non-rest controller or use HttpServlet (which i dont recommend)
// https://stackoverflow.com/questions/38700790/how-to-return-an-html-page-from-a-restful-controller-in-spring-boot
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
    ModelAndView all(Model model) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User buyer = userRepo.findUserByEmail(email);

//        Collection<OrderWithMealCook> orders = service.getAllCurrentOrderDetailsByBuyerID((long) buyer.getId());
//        Collection<OrderWithMealCook> pastOrders = service.getAllPastOrderDetailsByBuyerID((long) buyer.getId());

        Collection<OrderWithMealCook> orders = service.getOrderDetails(buyer.getId(), true);
        Collection<OrderWithMealCook> pastOrders = service.getOrderDetails(buyer.getId(), false);

        model.addAttribute("orders", orders);
        model.addAttribute("buyer", buyer);
        model.addAttribute("pastOrders", pastOrders);

        //change the return
        return new ModelAndView("orderPickup/buyerDashboard.html");
    }

    @PostMapping(value = "/order/new", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ModelAndView placeNewOrder(@ModelAttribute Order order) {
        //System.out.println(order.toString());

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User buyer = userRepo.findUserByEmail(email);

        order.setBuyerID(buyer.getId());
        order.setOrderStatus(OrderStatus.unconfirmed);
        order.setCookStatus(CookStatus.NEW_ORDER);

        // set the pickup time manually because it's not reading :'(
        order.setPickupTime(Time.valueOf("12:30:00"));

        this.service.placeOrder(order);
        return new ModelAndView("redirect:/buyerDashboard");
    }

    @PostMapping("/{id}")
    /**
     * Use a POST request instead of delete to cancel an order
     */
    public ModelAndView delete(@PathVariable long id) {
        this.service.cancelOrder(id);
        //change the return
        return new ModelAndView("redirect:/buyerDashboard");
    }
}
