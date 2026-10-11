package au.edu.rmit.sept.webapp.orderPickup.controllers;

import au.edu.rmit.sept.webapp.mealListing.models.Listing;
import au.edu.rmit.sept.webapp.mealListing.services.listingService;
import au.edu.rmit.sept.webapp.orderPickup.models.*;
import au.edu.rmit.sept.webapp.orderPickup.services.BuyerDashService;
import au.edu.rmit.sept.webapp.reviewRatings.models.ReviewRating;
import au.edu.rmit.sept.webapp.reviewRatings.services.ReviewRatingService;
import au.edu.rmit.sept.webapp.userManagement.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.math.BigDecimal;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collection;
import java.sql.Date;
import java.util.List;
import java.util.Optional;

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
    private listingService mealService;

    @Autowired
    private ReviewRatingService reviewService;

    @Autowired
    public BuyerDashController(BuyerDashService service) {
        this.service = service;
    }


    @GetMapping
    ModelAndView all(Model model) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User buyer = userRepo.findUserByEmail(email);

        // only a buyer should be able to access the buyer dashboard
        if (!buyer.getUserType().equals("buyer")) {
            return new ModelAndView("redirect:/");
        }

        Collection<OrderWithMealCook> orders = service.getOrderDetails(buyer.getId(), true);
        Collection<OrderWithMealCook> pastOrders = service.getOrderDetails(buyer.getId(), false);
        Collection<ReviewRating> reviews = reviewService.getReviewRatingByBuyerId(buyer.getId());

        model.addAttribute("orders", orders);
        model.addAttribute("buyer", buyer);
        model.addAttribute("pastOrders", pastOrders);
        model.addAttribute("buyerReviews", reviews);

        return new ModelAndView("orderPickup/buyerDashboard.html");
    }


    @PostMapping(value = "/order/new")
    public ModelAndView placeNewOrder(Model model) {

        Order order = new Order();

        // get the identity of the orderer
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User buyer = userRepo.findUserByEmail(email);

        // ensure that the orderer is a buyer - cooks and admins shouldn't be able to place an order
        if (!buyer.getUserType().equals("buyer")) {
            return new ModelAndView("redirect:/");
        }

        // set order fields which are default / pre-determined
        order.setBuyerID(buyer.getId());
        order.setOrderStatus(OrderStatus.unconfirmed);
        order.setCookStatus(CookStatus.NEW_ORDER);

        // get the order items - i.e. EVERYTHING in the cart
        Collection<OrderItem> cartItems = this.service.getCartItems(buyer.getId());

        // check whether each order item is valid
        // else, remove them after checking all
        ArrayList<Long> removeItems = new ArrayList<>();

        for (OrderItem orderItem : cartItems) {
            System.out.println("i'm trying to get the meal listing of id: " + orderItem.getListingID());
            Listing curr = mealService.getListingById(orderItem.getListingID());

            // for testing purposes
            // orderItem.setDatePickup(Date.from(LocalDate.now().minusMonths(1).atStartOfDay(ZoneId.systemDefault()).toInstant()));

            if (curr == null) {
                removeItems.add(orderItem.getId());
                continue;
                //model.addAttribute("error", "Meal Listing cannot be found.");
                //return new ModelAndView("redirect:/buyerDashboard/checkout");
            }

            if (curr.getPortions() < orderItem.getQuantity()) {
                removeItems.add(orderItem.getId());
                continue;
                //model.addAttribute("error", "Quantity exceeds portions available on one or more items. These items have been removed.");
                //return new ModelAndView("redirect:/buyerDashboard/checkout");
            }

            // if the pickup date is before the current date
            if (orderItem.getDatePickup().before(new java.util.Date())) {
                removeItems.add(orderItem.getId());
                continue;
                //model.addAttribute("error", "Pickup is now unavailable for this item");
                //return new ModelAndView("orderPickup/checkout.html");
            }
        }

        // remove all the invalid items
        for (Long id : removeItems) {
            this.service.removeFromCart(id.longValue());
        }

        // get the updated cart
        cartItems = this.service.getCartItems(buyer.getId());

        System.out.println("printing cart items now: ");
        for (OrderItem orderItem : cartItems) {
            System.out.println(orderItem.getListingID());
        }
        System.out.println("---------------------\n");

        // set the other values
        order.setQuantity(getQuantity(cartItems));
        order.setTotal(getTotalInCart(cartItems).doubleValue());
        setPickup(order, cartItems);

        ArrayList<ArrayList<OrderItem>> sets = new ArrayList<>();
        ArrayList<OrderItem> orderItems = new ArrayList<>(cartItems);

        System.out.println("There are X order items to divide: " + orderItems.size());

        int counter = 0;

        while (orderItems.size() > 0 && counter < cartItems.size()) {

            // a set of the order items by the same cook
            ArrayList<OrderItem> byCook = new ArrayList<>();
            int cookID = mealService.getCookIdByListingId(orderItems.get(0).getListingID()).get();

            System.out.println(cookID + " to search for");

            while (mealService.getCookIdByListingId(orderItems.get(0).getListingID()).get() == cookID) {
                System.out.println("the first element has a cook id of " +
                        mealService.getCookIdByListingId(orderItems.get(0).getListingID()).get());
                byCook.add(orderItems.get(0));

                orderItems.remove(0);
                System.out.println("elements left: " + orderItems.size());

                counter++;

                if (orderItems.size() == 0 || counter == cartItems.size()) {

                    System.out.println("There are no more order items to divide (inner while)");
                    break;
                }
            }

            sets.add(byCook);

            if (counter == cartItems.size()) {

                System.out.println("There are no more order items to divide (outer while");
                break;
            }

            System.out.println("onto the next cook \n size: " + orderItems.size() + "\n\n");

        }

        System.out.println("-----------------------\nDivision complete\n--------------------");

        System.out.println("number of orders to make: " + sets.size());

        for (ArrayList<OrderItem> list : sets) {
            this.service.placeOrder(order, list);
        }

//        this.service.placeOrder(order, sets);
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

        if (!buyer.getUserType().equals("buyer")) {
            return new ModelAndView("redirect:/");
        }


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

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User buyer = userRepo.findUserByEmail(email);

        Optional<Order> order = this.service.getOrderById(id);

        // if the order is not found
        if (order.isEmpty()) {
            return new ModelAndView("redirect:/");
        }

        // only the buyer who has ordered it, or an admin should be able to delete this
        if (order.get().getBuyerID() != buyer.getId() && !buyer.getUserType().equals("admin")) {
            return new ModelAndView("redirect:/");
        }

        this.service.cancelOrder(id);
        return new ModelAndView("redirect:/buyerDashboard");
    }


    @GetMapping("/checkout")
    // show the cart page
    public ModelAndView checkout(Model model) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User buyer = userRepo.findUserByEmail(email);

        // only buyers should be able to place orders
        if (!buyer.getUserType().equals("buyer")) {
            return new ModelAndView("redirect:/");
        }

        Collection<OrderItem> cartItems = this.service.getCartItems(buyer.getId());

        BigDecimal totalPrice = new BigDecimal("0");
        for (OrderItem orderItem : cartItems) {
            totalPrice = totalPrice.add(orderItem.getSubtotal());
        }

        model.addAttribute("orderItems", cartItems);
        model.addAttribute("totalPrice", totalPrice);
        return new ModelAndView("orderPickup/checkout.html");
    }


    @PostMapping("/cart/delete/{id}")
    public ModelAndView deleteCartItem(@PathVariable long id) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User buyer = userRepo.findUserByEmail(email);

        Optional<OrderItem> item = this.service.getOrderItemById(id);

        if (item.isEmpty()) {
            return new ModelAndView("redirect:/");
        }

        // only the buyer who has ordered it, or an admin should be able to delete this
        if (item.get().getBuyerID() != buyer.getId() && !buyer.getUserType().equals("admin")) {
            System.out.println("you are either a cook or an unauthorized buyer");
            return new ModelAndView("redirect:/");
        }

        this.service.removeFromCart(id);

        return new ModelAndView("redirect:/buyerDashboard/checkout");
    }


    // get the total price of the order
    private BigDecimal getTotalInCart(Collection<OrderItem> list) {
        BigDecimal totalPrice = new BigDecimal("0");
        for (OrderItem orderItem : list) {
            totalPrice = totalPrice.add(orderItem.getSubtotal());
        }
        return totalPrice;
    }

    // get the total number of items to be prepared by the cook
    private int getQuantity(Collection<OrderItem> list) {
        int quantity = 0;
        for (OrderItem orderItem : list) {
            quantity = quantity + orderItem.getQuantity();
        }
        return quantity;
    }

    // find the latest date and time pickup combination
    private void setPickup(Order order, Collection<OrderItem> list) {
        LocalDate latestDate = LocalDate.now();
        LocalTime latestTime = LocalTime.now();

        List<OrderItem> items = new ArrayList<OrderItem>(list);

        for (OrderItem item : items) {
            LocalDate currDate = LocalDate.parse(item.getDatePickup().toString());
//            LocalDate currDate = item.getDatePickup().toInstant()
//                            .atZone(ZoneId.systemDefault()).toLocalDate();
            LocalTime currTime = LocalTime.parse(item.getTimePickup().toString());
//            LocalTime currTime = item.getTimePickup().toLocalTime();

            if (latestDate.isBefore(currDate)) {
                latestDate = currDate;
                latestTime = currTime;

            } else if (latestDate.isEqual(currDate)) {

                if (latestTime.isBefore(currTime)) {
                    latestTime = currTime;
                }

            }
        }

        // set the order to the latest times founds
        order.setPickupTime(Time.valueOf(latestTime));
        order.setPickupDate(Date.valueOf(latestDate));
    }

    @GetMapping("fail")
    public ModelAndView status(Model model){
        return new ModelAndView("orderPickup/buyerDashboardFailed.html");
    }
}
