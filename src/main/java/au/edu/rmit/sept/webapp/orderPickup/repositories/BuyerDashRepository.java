package au.edu.rmit.sept.webapp.orderPickup.repositories;

import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderWithMealCook;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.util.List;
import java.util.Optional;

@Repository
public interface BuyerDashRepository {
    List<Order> findAll();              // get all the order
    List<Order> findAllByBuyerID(long orderId);
    public Optional<Order> findById(long orderId);
    public Order create(Order order);
//    public Order update(Order placeNewOrder);
    public void delete(long orderID);

    public List<OrderWithMealCook> getAllOrderData(long buyerID);
    public List<OrderWithMealCook> getAllPastOrderData(long buyerID);
    public List<OrderWithMealCook> getAllCurrentOrderData(long buyerID);

}
