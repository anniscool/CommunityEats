package au.edu.rmit.sept.webapp.orderPickup.services;

import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public interface BuyerDashService {
    public Collection<Order> getAllOrders();
    public Collection<Order> getAllOrdersByBuyerID(long buyerID);
}
