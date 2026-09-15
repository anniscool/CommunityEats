package au.edu.rmit.sept.webapp.orderPickup.buyerDashboard.repositories;

import au.edu.rmit.sept.webapp.orderPickup.buyerDashboard.models.Order;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BuyerDashRepository {
    List<Order> findAll();              // get all the order
    List<Order> findAllByBuyerID(long orderId);
}
