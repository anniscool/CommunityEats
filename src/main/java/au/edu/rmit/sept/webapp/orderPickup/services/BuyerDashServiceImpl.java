package au.edu.rmit.sept.webapp.orderPickup.services;

import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderItem;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderWithMealCook;
import au.edu.rmit.sept.webapp.orderPickup.repositories.BuyerDashRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;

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

    @Override
    public Optional<Order> getOrderById(long orderID) {
        return repository.findById(orderID);
    }

    @Override
    public void placeOrder(Order order, ArrayList<OrderItem> orderItems) {
        repository.create(order, orderItems);
    }

    @Override
    public void placeOrderItem(OrderItem orderItem) {
        repository.createOrderItem(orderItem);
    }

    @Override
    public void cancelOrder(long orderID) {
        repository.delete(orderID);
    }

    @Override
    public Collection<OrderWithMealCook> getOrderDetails(int buyerID, boolean isCurrent) {
        return repository.getAllOrderDetails(buyerID, isCurrent);
    }

    @Override
    public Collection<OrderItem> getCartItems(int buyerID) {
        return repository.getAllCartItemsByBuyerID(buyerID);
    }

    @Override
    public void removeFromCart(long itemID) {
        repository.deleteOrderItem(itemID);
    }

    @Override
    public OrderItem getOrderItemById(int id){
        return repository.getOrderItemById(id);
    }

//    @Override
//    public Collection<OrderWithMealCook> getAllOrderDetailsByBuyerID(long buyerID) {
//        return repository.getAllOrderData(buyerID);
//    }
//
//    @Override
//    public Collection<OrderWithMealCook> getAllPastOrderDetailsByBuyerID(long buyerID) {
//        return repository.getAllPastOrderData(buyerID);
//    }
//
//    @Override
//    public Collection<OrderWithMealCook> getAllCurrentOrderDetailsByBuyerID(long buyerID) {
//        return repository.getAllCurrentOrderData(buyerID);
//    }
}
