package au.edu.rmit.sept.webapp.orderPickup.services;

import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderItem;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderWithMealCook;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;

@Service
public interface BuyerDashService {
    Collection<Order> getAllOrders();
    Collection<Order> getAllOrdersByBuyerID(long buyerID);
    Optional<Order> getOrderById(long orderID);
    void placeOrder(Order order);
    void placeOrderItem(OrderItem orderItem);
    void checkoutOrder(Order order);
    void cancelOrder(long orderID);

    Collection<OrderWithMealCook> getOrderDetails(int buyerID, boolean isCurrent);

//    public Collection<OrderWithMealCook> getAllOrderDetailsByBuyerID(long buyerID);
//    public Collection<OrderWithMealCook> getAllPastOrderDetailsByBuyerID(long buyerID);
//    public Collection<OrderWithMealCook> getAllCurrentOrderDetailsByBuyerID(long buyerID);
}
