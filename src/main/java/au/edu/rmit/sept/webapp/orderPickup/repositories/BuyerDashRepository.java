package au.edu.rmit.sept.webapp.orderPickup.repositories;

import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderItem;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderWithMealCook;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BuyerDashRepository {
    List<Order> findAll();              // get all the order
    List<Order> findAllByBuyerID(long orderId);
    public Optional<Order> findById(long orderId);
    public void createOrderItem(OrderItem item);
    public void create(Order order);
    public void delete(long orderID);

    public List<OrderWithMealCook> getAllOrderDetails(int buyerID, boolean isCurrent);

//    public List<OrderWithMealCook> getAllOrderData(long buyerID);
//    public List<OrderWithMealCook> getAllPastOrderData(long buyerID);
//    public List<OrderWithMealCook> getAllCurrentOrderData(long buyerID);

}
