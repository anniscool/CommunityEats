package au.edu.rmit.sept.webapp.orderPickup.repositories;

import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderItem;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderWithMealCook;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public interface BuyerDashRepository {
    List<Order> findAll();              // get all the order
    List<Order> findAllByBuyerID(long orderId);
    Optional<Order> findById(long orderId);

    // add to cart
    void createOrderItem(OrderItem item);

    // place order
    void create(Order order, ArrayList<OrderItem> set);

    // delete order
    void delete(long orderID);

    // get current / historical orders
    List<OrderWithMealCook> getAllOrderDetails(int buyerID, boolean isCurrent);

    // get cart items
    List<OrderItem> getAllCartItemsByBuyerID(int buyerID);

    // remove from cart
    void deleteOrderItem(long orderItemID);

    OrderItem getOrderItemById(int id);

    Optional<OrderItem> getOrderItemById(long id);
}
