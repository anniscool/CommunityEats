package au.edu.rmit.sept.webapp.orderPickup.services;

import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderItem;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderWithMealCook;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;

@Service
public interface BuyerDashService {
    Collection<Order> getAllOrders();
    Collection<Order> getAllOrdersByBuyerID(long buyerID);
    Optional<Order> getOrderById(long orderID);
    void placeOrder(Order order, ArrayList<OrderItem> orderItems);
    void placeOrderItem(OrderItem orderItem);

    void cancelOrder(long orderID);

    Collection<OrderWithMealCook> getOrderDetails(int buyerID, boolean isCurrent);

    Collection<OrderItem> getCartItems(int buyerID);

    void removeFromCart(long itemID);

//    public Collection<OrderWithMealCook> getAllOrderDetailsByBuyerID(long buyerID);
//    public Collection<OrderWithMealCook> getAllPastOrderDetailsByBuyerID(long buyerID);
//    public Collection<OrderWithMealCook> getAllCurrentOrderDetailsByBuyerID(long buyerID);

    OrderItem getOrderItemById(int id);

    Optional<OrderItem> getOrderItemById(long id);

}
