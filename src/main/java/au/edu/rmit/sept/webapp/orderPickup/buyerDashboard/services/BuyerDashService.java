package au.edu.rmit.sept.webapp.orderPickup.buyerDashboard.services;

import au.edu.rmit.sept.webapp.orderPickup.buyerDashboard.models.Order;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public interface BuyerDashService {
    public Collection<Order> getAllOrders();
    public Collection<Order> getAllOrdersByBuyerID(long buyerID);
}
