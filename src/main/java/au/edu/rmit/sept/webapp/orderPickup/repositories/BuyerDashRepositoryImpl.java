package au.edu.rmit.sept.webapp.orderPickup.repositories;

import au.edu.rmit.sept.webapp.orderPickup.models.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class BuyerDashRepositoryImpl implements BuyerDashRepository {

    private final DataSource source;

    @Autowired
    public BuyerDashRepositoryImpl(DataSource source) {
        this.source = source;
    }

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



//        try {
//            Connection connection = this.source.getConnection();
//            PreparedStatement stm = connection.prepareStatement("SELECT * FROM Orders;");
//            List<Order> orders = new ArrayList<Order>();
//            ResultSet rs = stm.executeQuery();
//            while (rs.next()) {
//                Order currOrder = extractOrder(rs);
//                orders.add(currOrder);
//            }
//            connection.close();
//            return orders;
//        } catch (SQLException e) {
//            throw new RuntimeException("Error in findAll orders", e);
//        }
    }

    @Override
    /**
     * get the current orders by the buyer's ID
     */
    public List<Order> findAllByBuyerID(long buyerID) {
        String query = "SELECT * FROM Orders WHERE buyerID = ?;";
        return jdbcTemplate.query(query, (rs, rowNum) -> extractOrder(rs), buyerID);

//        try {
//            Connection connection = this.source.getConnection();
//            PreparedStatement stm = connection.prepareStatement("SELECT * FROM Orders WHERE buyerID = ?;");
//            stm.setLong(1, buyerID);
//            List<Order> orders = new ArrayList<Order>();
//            ResultSet rs = stm.executeQuery();
//            while (rs.next()) {
//                Order currOrder = extractOrder(rs);
//                orders.add(currOrder);
//            }
//            connection.close();
//            return orders;
//        } catch (SQLException e) {
//            throw new RuntimeException("Error in findAll", e);
//        }
    }

    @Override
    public Optional<Order> findById(long orderID) {
        String query = "SELECT * FROM Orders WHERE id = ?;";
        List<Order> result = jdbcTemplate.query(query, (rs, rowNum) -> extractOrder(rs), orderID);

        if (result.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(result.get(0));

//        try {
//            Connection connection = this.source.getConnection();
//            PreparedStatement stm = connection.prepareStatement("SELECT * FROM Orders WHERE id = ?;");
//            stm.setLong(1, id);
//            ResultSet rs = stm.executeQuery();
//            if (rs.next()) {
//                return Optional.of(extractOrder(rs));
//            }
//            connection.close();
//            return Optional.empty();
//        } catch (SQLException e) {
//            throw new RuntimeException("Error in findById order", e);
//        }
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
    // TODO: ADD IN PICKUP DATE
    public void create(Order order) {
        String query = "INSERT INTO Orders (orderStatus, cookStatus, quantity," +
                " pickupTime, total, buyerID) VALUES (?, ?, ?, ?, ?, ?);";
        int result = jdbcTemplate.update(query, OrderStatus.unconfirmed.toString(), CookStatus.NEW_ORDER.getDatabaseValue(),
                order.getOrderItems().size(), order.getPickupTime(), order.getTotal(), order.getBuyerID());

        if (result == 0) {
            throw new RuntimeException("Failed to create order");
        }

//        try {
//            Connection connection = this.source.getConnection();
//            PreparedStatement stm = connection.prepareStatement("INSERT INTO Orders (orderStatus, cookStatus," +
//                    " quantity, pickupTime, total, mealID, buyerID) VALUES (?, ?, ?, ?, ?, ?, ?);");
//            stm.setString(1, OrderStatus.unconfirmed.toString());
//            stm.setString(2, CookStatus.NEW_ORDER.getDatabaseValue());
//            stm.setInt(3, order.getQuantity());
//            stm.setTime(4, order.getPickupTime());
//            stm.setDouble(5, order.getTotal());
//            stm.setInt(6, order.getMealID());
//            stm.setInt(7, order.getBuyerID());
//
//            int row = stm.executeUpdate();
//
//            if (row == 0) {
//                throw new SQLException("Error while inserting order: " + order);
//            }
//
////            ResultSet generatedKeys = stm.getGeneratedKeys();
////            if (generatedKeys.next()) {
////                Long id = generatedKeys.getLong(1);
////                return new Order(id, order.getOrderStatus(), order.getCookStatus(), order.getQuantity(), order.getPickupDate(),
////                        order.getPickupTime(), order.getTimePlaced(), order.getTotal(), order.getMealID(), order.getBuyerID());
////            } else {
////                throw new SQLException("Creating order failed, no ID obtained.");
////            }
//
//        } catch (SQLException e) {
//            throw new RuntimeException("Error in creating order", e);
//        }
    }

//    public Order update(Order placeNewOrder);

    @Override
    public void delete(long orderID) {
        String query = "DELETE FROM Orders WHERE id = ?;";
        jdbcTemplate.update(query, orderID);
//        try {
//            Connection connection = this.source.getConnection();
//            PreparedStatement stm = connection.prepareStatement("DELETE FROM Orders WHERE id = ?;");
//            stm.setLong(1, orderID);
//            int row = stm.executeUpdate();
//            if (row == 0) {
//                throw new SQLException("Error while deleting order: " + orderID);
//            }
//            connection.close();
//        } catch (SQLException e) {
//            throw new RuntimeException("Error in delete order", e);
//        }
    }


    // just for retrieving items in the cart
    public List<OrderItem> getAllCartItemsByBuyerID(int buyerID) {
        String query = "SELECT * FROM OrderItems WHERE buyerID = ? AND orderID IS NULL;";
        return jdbcTemplate.query(query, (rs, rowNum) -> extractOrderItem(rs), buyerID);
//        try {
//            Connection connection = this.source.getConnection();
//            PreparedStatement stm = connection.prepareStatement("DELETE FROM Orders WHERE id = ?;");
//            stm.setLong(1, orderID);
//            int row = stm.executeUpdate();
//            if (row == 0) {
//                throw new SQLException("Error while deleting order: " + orderID);
//            }
//            connection.close();
//        } catch (SQLException e) {
//            throw new RuntimeException("Error in delete order", e);
//        }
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

        for (OrderWithMealCook order : results) {
            // load all the order items into each order
            order.setOrderItems(getOrderItems(order.getId()));

            // this should always run
            if (!order.getOrderItems().isEmpty()) {
                // get the pickup details of the order
                getPickupDetails(order.getOrderItems().get(0).getListingID(), order);
            }
        }

        return results;
    }


//    @Override
//    public List<OrderWithMealCook> getAllOrderData(long buyerID) {
//        // orderID join means that the order has been placed, and we are simply getting the associated order items
//        String query = "SELECT o.*, i.*, m.streetAddress, m.cityAddress, m.postcodeAddress, m.stateAddress" +
//                " FROM Orders as o JOIN OrderItems as i ON o.id = i.orderID JOIN Listings as m ON m.id = i.listingID WHERE " +
//                "i.buyerID = ? GROUP BY i.id;";
//
////        String query = "SELECT o.id, o.orderStatus, o.cookStatus, o.pickupDate, o.pickupTime, o.timePlaced," +
////                " o.total, o.buyerID, m.name, m.price, c.firstName, c.lastName, c.street, c.city, c.postcode, c.state " +
////                "FROM Orders AS o JOIN Listings as m ON o.mealID = m.id  JOIN Users as c ON m.cookID = c.id WHERE o.buyerID = ?;";
//        return jdbcTemplate.query(query, (rs, rowNum) -> extractOrderDetails(rs), buyerID);
//
////        try {
////            Connection connection = this.source.getConnection();
////            String query = "SELECT o.id, o.orderStatus, o.cookStatus, o.quantity, o.pickupDate, o.pickupTime, o.timePlaced," +
////                    " o.total, o.mealID, o.buyerID, m.name, m.price, c.firstName, c.lastName, c.street, c.city, c.postcode, c.state " +
////                    "FROM Orders AS o JOIN Listings as m ON o.mealID = m.id  JOIN Users as c ON m.cookID = c.id WHERE o.buyerID = ?;";
////            PreparedStatement stm = connection.prepareStatement(query);
////            stm.setLong(1, buyerID);
////            List<OrderWithMealCook> orders = new ArrayList<OrderWithMealCook>();
////            ResultSet rs = stm.executeQuery();
////            while (rs.next()) {
////                OrderWithMealCook currOrder = extractOrderDetails(rs);
////                orders.add(currOrder);
////            }
////            connection.close();
////            return orders;
////        } catch (SQLException e) {
////            throw new RuntimeException("Error in get all order data", e);
////        }
//    }


//    @Override
//    public List<OrderWithMealCook> getAllPastOrderData(long buyerID) {
//        String query = "SELECT o.id, o.orderStatus, o.cookStatus, o.quantity, o.pickupDate, o.pickupTime, o.timePlaced," +
//                " o.total, o.mealID, o.buyerID, m.name, m.price, c.firstName, c.lastName, c.street, c.city, c.postcode, c.state " +
//                "FROM Orders AS o JOIN Listings as m ON o.mealID = m.id  JOIN Users as c ON m.cookID = c.id WHERE o.buyerID = ? AND o.pickupDate < CURRENT_DATE ;";
//        return jdbcTemplate.query(query, (rs, rowNum) -> extractOrderDetails(rs), buyerID);
//
////        try {
////            Connection connection = this.source.getConnection();
////            String query = "SELECT o.id, o.orderStatus, o.cookStatus, o.quantity, o.pickupDate, o.pickupTime, o.timePlaced," +
////                    " o.total, o.mealID, o.buyerID, m.name, m.price, c.firstName, c.lastName, c.street, c.city, c.postcode, c.state " +
////                    "FROM Orders AS o JOIN Listings as m ON o.mealID = m.id  JOIN Users as c ON m.cookID = c.id WHERE o.buyerID = ? AND o.pickupDate < CURRENT_DATE ;";
////            PreparedStatement stm = connection.prepareStatement(query);
////            stm.setLong(1, buyerID);
////            List<OrderWithMealCook> orders = new ArrayList<OrderWithMealCook>();
////            ResultSet rs = stm.executeQuery();
////            while (rs.next()) {
////                OrderWithMealCook currOrder = extractOrderDetails(rs);
////                orders.add(currOrder);
////            }
////            connection.close();
////            return orders;
////        } catch (SQLException e) {
////            throw new RuntimeException("Error in get past orders", e);
////        }
//    }


//    @Override
//    public List<OrderWithMealCook> getAllCurrentOrderData(long buyerID) {
//
//        String query = "SELECT o.id, o.orderStatus, o.cookStatus, o.quantity, o.pickupDate, o.pickupTime, o.timePlaced," +
//                " o.total, o.mealID, o.buyerID, m.name, m.price, c.firstName, c.lastName, c.street, c.city, c.postcode, c.state " +
//                "FROM Orders AS o JOIN Listings as m ON o.mealID = m.id  JOIN Users as c ON m.cookID = c.id WHERE o.buyerID = ? AND o.pickupDate >= CURRENT_DATE ;";
//        return jdbcTemplate.query(query, (rs, rowNum) -> extractOrderDetails(rs), buyerID);
//
////        try {
////            Connection connection = this.source.getConnection();
////            String query = "SELECT o.id, o.orderStatus, o.cookStatus, o.quantity, o.pickupDate, o.pickupTime, o.timePlaced," +
////                    " o.total, o.mealID, o.buyerID, m.name, m.price, c.firstName, c.lastName, c.street, c.city, c.postcode, c.state " +
////                    "FROM Orders AS o JOIN Listings as m ON o.mealID = m.id  JOIN Users as c ON m.cookID = c.id WHERE o.buyerID = ? AND o.pickupDate >= CURRENT_DATE ;";
////            PreparedStatement stm = connection.prepareStatement(query);
////            stm.setLong(1, buyerID);
////            List<OrderWithMealCook> orders = new ArrayList<OrderWithMealCook>();
////            ResultSet rs = stm.executeQuery();
////            while (rs.next()) {
////                OrderWithMealCook currOrder = extractOrderDetails(rs);
////                orders.add(currOrder);
////            }
////            connection.close();
////            return orders;
////        } catch (SQLException e) {
////            throw new RuntimeException("Error in get current orders", e);
////        }
//    }



    // implement the row mappers

//    private static class OrderRowMapper implements RowMapper<Order> {
//        @Override
//        public Order mapRow(ResultSet rs, int rowNum) throws SQLException {
//            Order o = new Order();
//            o.setId(rs.getLong("id"));
//            o.setOrderStatus(OrderStatus.valueOf(rs.getString("orderStatus")));
//            o.setCookStatus(CookStatus.valueOf(rs.getString("cookStatus")));
//            o.setPickupDate(rs.getDate("pickupDate"));
//            o.setPickupTime(rs.getTime("pickupTime"));
//            o.setTotal(rs.getDouble("total"));
//            o.setBuyerID(rs.getInt("buyerID"));
//
//            return o;
//        }
//    }


//    private static class OrderWithMealCookRowMapper implements RowMapper<OrderWithMealCook> {
//        @Override
//        public OrderWithMealCook mapRow(ResultSet rs, int rowNum) throws SQLException {
//            OrderWithMealCook o = new OrderWithMealCook();
//            o.setId(rs.getLong("id"));
//            o.setOrderStatus(OrderStatus.valueOf(rs.getString("orderStatus")));
//            o.setCookStatus(CookStatus.valueOf(rs.getString("cookStatus")));
//            o.setPickupDate(rs.getDate("pickupDate"));
//            o.setPickupTime(rs.getTime("pickupTime"));
//            o.setTotal(rs.getDouble("total"));
//            o.setBuyerID(rs.getInt("buyerID"));
//
//            o.setStreet(rs.getString("street"));
//            o.setCity(rs.getString("city"));
//            o.setPostcode(rs.getInt("postcode"));
//            o.setState(rs.getString("state"));
//
//
//            return o;
//        }
//    }

}
