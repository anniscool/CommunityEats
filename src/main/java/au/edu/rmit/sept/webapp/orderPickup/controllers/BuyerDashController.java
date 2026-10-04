package au.edu.rmit.sept.webapp.orderPickup.controllers;

import au.edu.rmit.sept.webapp.orderPickup.models.*;
import au.edu.rmit.sept.webapp.orderPickup.services.BuyerDashService;
import au.edu.rmit.sept.webapp.userManagement.models.User;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.awt.*;
import java.math.BigDecimal;
import java.sql.Time;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.sql.Date;

import au.edu.rmit.sept.webapp.userManagement.repositories.ReturningUserRepository;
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

    @PostMapping(value = "/order/cart/new", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ModelAndView placeNewOrderItem(@RequestParam int quantity,
                                  @RequestParam String unitPrice,
                                  @RequestParam String itemName,
                                  @RequestParam int listingID,
                                  @RequestParam String datetimePickup) {

        // System.out.println("unit price: " + unitPrice);

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User buyer = userRepo.findUserByEmail(email);


        // System.out.println("item: " + itemName);

        // create a new order items and set the relevant attributes
        OrderItem item = new OrderItem();
        item.setBuyerID(buyer.getId());
        item.setQuantity(quantity);
        item.setUnitPrice(new BigDecimal(unitPrice));
        item.setItemName(itemName);
        item.setListingID(listingID);



        // System.out.println("datetime pickup: " + datetimePickup);

        // separate the date and the time
        String[] dateTime =  datetimePickup.split("\\s");

//        System.out.println("printing out all values...");
//        for (String datetime : dateTime) {
//            System.out.println(datetime);
//        }
//        System.out.println("printed all values...\n");
//
//        System.out.println(dateTime[0]);


        LocalDate thisDate = LocalDate.parse(dateTime[0]);
        item.setDatePickup(Date.valueOf(thisDate));

        if (dateTime.length == 3) {
            // if there's a double space in the string
            Time thisTime = Time.valueOf(dateTime[2]);
            item.setTimePickup(thisTime);

        } else {
            // if there's only one space

            Time thisTime = Time.valueOf(dateTime[1]);
            item.setTimePickup(thisTime);
        }


//        System.out.println("date" + item.getDatePickup());
//        System.out.println("time: " + item.getTimePickup());
//        System.out.println("item name: " + item.getItemName());
//        System.out.println("quantity: " + item.getQuantity());
//        System.out.println("unit price: " + item.getUnitPrice());


        // add it to cart
        this.service.placeOrderItem(item);

        // reload the search page once you're done
        return new ModelAndView("redirect:/search");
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


    @GetMapping("/checkout")
    // show the cart page
    public ModelAndView checkout(Model model) {
        model.addAttribute("orderItems", null);
        return new ModelAndView("orderPickup/checkout.html");
    }
}
