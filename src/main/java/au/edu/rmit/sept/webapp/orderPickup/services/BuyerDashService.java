package au.edu.rmit.sept.webapp.orderPickup.services;

import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderWithMealCook;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;

@Service
public interface BuyerDashService {
    public Collection<Order> getAllOrders();
    public Collection<Order> getAllOrdersByBuyerID(long buyerID);
    public Optional<Order> getOrderById(long orderID);
    public void placeOrder(Order order);
    public void cancelOrder(long orderID);

    public Collection<OrderWithMealCook> getOrderDetails(int buyerID, boolean isCurrent);

//    public Collection<OrderWithMealCook> getAllOrderDetailsByBuyerID(long buyerID);
//    public Collection<OrderWithMealCook> getAllPastOrderDetailsByBuyerID(long buyerID);
//    public Collection<OrderWithMealCook> getAllCurrentOrderDetailsByBuyerID(long buyerID);
}
