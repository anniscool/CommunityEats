package au.edu.rmit.sept.webapp.orderPickup.repositories;

import au.edu.rmit.sept.webapp.mealListing.repositories.listingRepository;
import au.edu.rmit.sept.webapp.orderPickup.models.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

@Repository
public class BuyerDashRepositoryImpl implements BuyerDashRepository {

    private final DataSource source;

    @Autowired
    public BuyerDashRepositoryImpl(DataSource source) {
        this.source = source;
    }

    @Autowired
    private listingRepository repo;

    @Autowired
    JdbcTemplate jdbcTemplate;


    private Order extractOrder(ResultSet rs) throws SQLException {
        return new Order(rs.getInt("id"), rs.getString("orderStatus"), rs.getString("cookStatus"), rs.getInt("quantity"),
                rs.getDate("pickupDate"), rs.getTime("pickupTime"), rs.getTime("timePlaced"),
                rs.getFloat("total"), rs.getInt("buyerID"), rs.getTime("completedAt"));
    }

    private OrderItem extractOrderItem(ResultSet rs) throws SQLException {
        return new OrderItem(rs.getLong("id"), rs.getLong("orderID"), rs.getInt("listingID"),
                rs.getString("itemName"), rs.getInt("quantity"), rs.getBigDecimal("unitPrice"),
                rs.getDate("datePickup"), rs.getTime("timePickup"), rs.getBoolean("prepared"), rs.getInt("buyerID"));
    }

    private OrderWithMealCook extractOrderDetails(ResultSet rs) throws SQLException {
        return new OrderWithMealCook(rs.getInt("id"), rs.getString("orderStatus"), rs.getString("cookStatus"), rs.getInt("quantity"),
                rs.getDate("pickupDate"), rs.getTime("pickupTime"), rs.getTime("timePlaced"),
                rs.getFloat("total"), rs.getInt("buyerID"), rs.getTime("completedAt"));
    }


    @Override
    public List<Order> findAll() {
        String query = "SELECT * FROM Orders";
        return jdbcTemplate.query(query, (rs, rowNum) -> extractOrder(rs));
    }

    @Override
    /**
     * get the current orders by the buyer's ID
     */
    public List<Order> findAllByBuyerID(long buyerID) {
        String query = "SELECT * FROM Orders WHERE buyerID = ?;";
        return jdbcTemplate.query(query, (rs, rowNum) -> extractOrder(rs), buyerID);
    }

    @Override
    public Optional<Order> findById(long orderID) {
        String query = "SELECT * FROM Orders WHERE id = ?;";
        List<Order> result = jdbcTemplate.query(query, (rs, rowNum) -> extractOrder(rs), orderID);

        if (result.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(result.get(0));
    }

    @Override
    public void createOrderItem(OrderItem item) {
        String query = "INSERT INTO OrderItems (listingID, buyerID, itemName, quantity," +
                " unitPrice, datePickup, timePickup) VALUES (?, ?, ?, ?, ?, ?, ?);";

        int result = jdbcTemplate.update(query, item.getListingID(), item.getBuyerID(),
                item.getItemName(), item.getQuantity(), item.getUnitPrice(),
                item.getDatePickup(), item.getTimePickup());

        if (result == 0) {
            throw new RuntimeException("Failed to create order item");
        }
    }

    @Override
    // ONLY handle placing an order
    public void create(Order order, ArrayList<OrderItem> set) {
        String query = "INSERT INTO Orders (quantity, pickupDate, pickupTime, " +
                "total, buyerID) VALUES (?, ?, ?, ?, ?);";
        int result = jdbcTemplate.update(query, order.getQuantity(), order.getPickupDate(),
                order.getPickupTime(), order.getTotal(), order.getBuyerID());

        if (result == 0) {
            throw new RuntimeException("Failed to create order");
        }


        // get the order that was just created
        query = "SELECT id FROM Orders WHERE buyerID = ? ORDER BY id DESC LIMIT 1;";
        Integer id = jdbcTemplate.queryForObject(query, Integer.class, order.getBuyerID());

        System.out.println("this is the order id that was received: " + id.toString());

        if (id == null) {
            throw new RuntimeException("Failed to retrieve created order");
        }

        // set the order id in the relevant order items
        for (OrderItem list : set) {
            updateOrderItems(list, id.longValue());
        }

    }


    // update the order item by linking it to an order
    public void updateOrderItems(OrderItem item, long orderID) {
        String query = "UPDATE OrderItems SET orderID = ? WHERE id = ?;";

        //for (OrderItem item : items) {
            System.out.println("meal id: " + item.getId() + ", orderID to set: " + orderID);
            int rows = jdbcTemplate.update(query, orderID, item.getId());

            if (rows == 0) {
                throw new RuntimeException("Failed to set orderID on item: " + item.getId());
            }

            updatePortions(item);

//            jdbcTemplate.update("UPDATE Listings SET portions = portions - ?" +
//                    " WHERE id = ?", item.getQuantity(), item.getListingID());
        //}
    }


    // used for both create and delete orders to ensure meal listings have the correct portion left
    public void updatePortions(OrderItem item) {
        String query = "UPDATE Listings SET portions = (portions - ?) WHERE id = ?;";
        jdbcTemplate.update(query, item.getQuantity(), item.getListingID());
        System.out.println(query);
    }


    @Override
    public void delete(long orderID) {
        Optional<Order> order = findById(orderID);

        if (order.isEmpty()) {
            throw new RuntimeException("Failed to find order with id: " + orderID);
        }

        List<OrderItem> orderItems = order.get().getOrderItems();

        for (OrderItem currItem : orderItems) {
            currItem.setQuantity(currItem.getQuantity() * -1);                    // e.g. if 3 were ordered --> 3 should be added back
            updatePortions(currItem);
        }

        // the order items should cascade upon deletion
        String query = "DELETE FROM Orders WHERE id = ?;";
        jdbcTemplate.update(query, orderID);
    }


    @Override
    // just for retrieving items in the cart
    public List<OrderItem> getAllCartItemsByBuyerID(int buyerID) {
        String query = "SELECT * FROM OrderItems WHERE buyerID = ? AND orderID IS NULL;";
        List<OrderItem> result = jdbcTemplate.query(query, (rs, rowNum) -> extractOrderItem(rs), buyerID);

        // sort by the cookID
        // https://steelcityamir.com/blog/sort-list-of-objects-by-field-java/
        result.sort(Comparator.comparingInt(item ->
                repo.getCookIdByListingId(item.getListingID()).get()));

        return result;
    }


    //@Override
    // for retrieving items related to orders
    public List<OrderItem> getOrderItems(long orderID) {
        String query = "SELECT * FROM OrderItems WHERE orderID = ?;";
        return jdbcTemplate.query(query, (rs, rowNum) -> extractOrderItem(rs), orderID);
    }


    // get the pickup details associated with an order
    public void getPickupDetails(int mealID, OrderWithMealCook orderDetails) {
        String query = "SELECT streetAddress, cityAddress, postcodeAddress, stateAddress FROM Listings WHERE id = ?;";
        Map<String, Object> row = jdbcTemplate.queryForMap(query, mealID);

        orderDetails.setStreet(row.get("streetAddress").toString());
        orderDetails.setCity(row.get("cityAddress").toString());
        orderDetails.setPostcode(Integer.parseInt(row.get("postcodeAddress").toString()));
        orderDetails.setState(row.get("stateAddress").toString());
    }

    // get either the current or the past order details
    @Override
    public List<OrderWithMealCook> getAllOrderDetails(int buyerID, boolean isCurrent) {
        String query = "SELECT * FROM Orders WHERE buyerID = ? AND pickupDate ";
        query += isCurrent ? ">= CURRENT_DATE;" : "< CURRENT_DATE ORDER BY pickupDate DESC LIMIT 10;";

        List<OrderWithMealCook> results = jdbcTemplate.query(query, (rs, rowNum) -> extractOrderDetails(rs), buyerID);

        List<OrderWithMealCook> removeVoidOrders = new ArrayList<>();

        for (OrderWithMealCook order : results) {
            // load all the order items into each order
            order.setOrderItems(getOrderItems(order.getId()));

            // this should always run
            if (!order.getOrderItems().isEmpty()) {
                // get the pickup details of the order
                getPickupDetails(order.getOrderItems().get(0).getListingID(), order);

                // update the total to account for any changes in order items
                query = "UPDATE Orders SET total = ? WHERE id = ?;";
                BigDecimal total = new BigDecimal(0);
                for (OrderItem list : order.getOrderItems()) {
                    total = total.add(list.getSubtotal());
                }
                jdbcTemplate.update(query, total, order.getId());
                order.setTotal(total.doubleValue());

            } else {
                removeVoidOrders.add(order);
            }
        }

        // clear all orders with no valid order items remaining
        for (OrderWithMealCook order : removeVoidOrders) {
            results.remove(order);
            delete(order.getId());
        }

        return results;
    }

    @Override
    // remove from cart
    public void deleteOrderItem(long orderItemID) {
        String query = "DELETE FROM OrderItems WHERE id = ?;";
        jdbcTemplate.update(query, orderItemID);
    }

    @Override
    public OrderItem getOrderItemById(int id) {
        String selectByIdQuery = "SELECT * FROM OrderItems WHERE id = ?";
        OrderItem orderItem = jdbcTemplate.queryForObject(selectByIdQuery, new BeanPropertyRowMapper<>(OrderItem.class), (long) id);
        return orderItem;
    }

    @Override
    public Optional<OrderItem> getOrderItemById(long id) {
        String selectByIdQuery = "SELECT * FROM OrderItems WHERE id = ?";
        List<OrderItem> orderItem = jdbcTemplate.query(selectByIdQuery, (rs, rowNum) -> extractOrderItem(rs), id);

        if (orderItem.isEmpty()) return Optional.empty();
        return Optional.of(orderItem.get(0));
    }

}
