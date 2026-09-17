package au.edu.rmit.sept.webapp.orderPickup.buyerDashboard.services;

import au.edu.rmit.sept.webapp.orderPickup.buyerDashboard.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.buyerDashboard.repositories.BuyerDashRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class BuyerDashServiceImpl implements BuyerDashService {

    private BuyerDashRepository repository;

    @Autowired
    public BuyerDashServiceImpl(BuyerDashRepository repository) {
        this.repository = repository;
    }

    @Override
    public Collection<Order> getAllOrders() {
        return repository.findAll();
    }

    @Override
    public Collection<Order> getAllOrdersByBuyerID(long buyerID) {
        return repository.findAllByBuyerID(buyerID);
    }
}
