package au.edu.rmit.sept.webapp.orderPickup.repositories;

import au.edu.rmit.sept.webapp.orderPickup.models.CookStatus;
import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderStatus;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderWithMealCook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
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
        return new Order(rs.getInt("id"), rs.getString("orderStatus"), rs.getString("cookStatus"),
                rs.getInt("quantity"), rs.getDate("pickupDate"), rs.getTime("pickupTime"),
                rs.getTime("timePlaced"), rs.getFloat("total"), rs.getInt("mealID"),
                rs.getInt("buyerID"));
    }

    private OrderWithMealCook extractOrderDetails(ResultSet rs) throws SQLException {
        return new OrderWithMealCook(rs.getInt("id"), rs.getString("orderStatus"), rs.getString("cookStatus"),
                rs.getInt("quantity"), rs.getDate("pickupDate"), rs.getTime("pickupTime"),
                rs.getTime("timePlaced"), rs.getFloat("total"), rs.getInt("mealID"), rs.getInt("buyerID"),
                rs.getString("firstName"), rs.getString("lastName"), rs.getString("street"), rs.getString("city"),
                rs.getString("state"), rs.getInt("postcode"), rs.getDouble("price"), rs.getString("name"));
    }


    @Override
    public List<Order> findAll() {
//        String query = "SELECT * FROM Orders";
//        return jdbcTemplate.query(query, new BeanPropertyRowMapper<Order>(Order.class));



        try {
            Connection connection = this.source.getConnection();
            PreparedStatement stm = connection.prepareStatement("SELECT * FROM Orders;");
            List<Order> orders = new ArrayList<Order>();
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Order currOrder = extractOrder(rs);
                orders.add(currOrder);
            }
            connection.close();
            return orders;
        } catch (SQLException e) {
            throw new RuntimeException("Error in findAll orders", e);
        }
    }

    @Override
    /**
     * get the current orders by the buyer's ID
     */
    public List<Order> findAllByBuyerID(long buyerID) {
        try {
            Connection connection = this.source.getConnection();
            PreparedStatement stm = connection.prepareStatement("SELECT * FROM Orders WHERE buyerID = ?;");
            stm.setLong(1, buyerID);
            List<Order> orders = new ArrayList<Order>();
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Order currOrder = extractOrder(rs);
                orders.add(currOrder);
            }
            connection.close();
            return orders;
        } catch (SQLException e) {
            throw new RuntimeException("Error in findAll", e);
        }
    }

    @Override
    public Optional<Order> findById(long id) {
        try {
            Connection connection = this.source.getConnection();
            PreparedStatement stm = connection.prepareStatement("SELECT * FROM Orders WHERE id = ?;");
            stm.setLong(1, id);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                return Optional.of(extractOrder(rs));
            }
            connection.close();
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException("Error in findById order", e);
        }
    }

    @Override
    public void create(Order order) {
        try {
            Connection connection = this.source.getConnection();
            PreparedStatement stm = connection.prepareStatement("INSERT INTO Orders (orderStatus, cookStatus," +
                    " quantity, pickupTime, total, mealID, buyerID) VALUES (?, ?, ?, ?, ?, ?, ?);");
            stm.setString(1, OrderStatus.unconfirmed.toString());
            stm.setString(2, CookStatus.NEW_ORDER.getDatabaseValue());
            stm.setInt(3, order.getQuantity());
            stm.setTime(4, order.getPickupTime());
            stm.setDouble(5, order.getTotal());
            stm.setInt(6, order.getMealID());
            stm.setInt(7, order.getBuyerID());

            int row = stm.executeUpdate();

            if (row == 0) {
                throw new SQLException("Error while inserting order: " + order);
            }

//            ResultSet generatedKeys = stm.getGeneratedKeys();
//            if (generatedKeys.next()) {
//                Long id = generatedKeys.getLong(1);
//                return new Order(id, order.getOrderStatus(), order.getCookStatus(), order.getQuantity(), order.getPickupDate(),
//                        order.getPickupTime(), order.getTimePlaced(), order.getTotal(), order.getMealID(), order.getBuyerID());
//            } else {
//                throw new SQLException("Creating order failed, no ID obtained.");
//            }

        } catch (SQLException e) {
            throw new RuntimeException("Error in creating order", e);
        }
    }

//    public Order update(Order placeNewOrder);

    @Override
    public void delete(long orderID) {
        try {
            Connection connection = this.source.getConnection();
            PreparedStatement stm = connection.prepareStatement("DELETE FROM Orders WHERE id = ?;");
            stm.setLong(1, orderID);
            int row = stm.executeUpdate();
            if (row == 0) {
                throw new SQLException("Error while deleting order: " + orderID);
            }
            connection.close();
        } catch (SQLException e) {
            throw new RuntimeException("Error in delete order", e);
        }
    }


    @Override
    public List<OrderWithMealCook> getAllOrderData(long buyerID) {
        try {
            Connection connection = this.source.getConnection();
            String query = "SELECT o.id, o.orderStatus, o.cookStatus, o.quantity, o.pickupDate, o.pickupTime, o.timePlaced," +
                    " o.total, o.mealID, o.buyerID, m.name, m.price, c.firstName, c.lastName, c.street, c.city, c.postcode, c.state " +
                    "FROM Orders AS o JOIN Listings as m ON o.mealID = m.id  JOIN Users as c ON m.cookID = c.id WHERE o.buyerID = ?;";
            PreparedStatement stm = connection.prepareStatement(query);
            stm.setLong(1, buyerID);
            List<OrderWithMealCook> orders = new ArrayList<OrderWithMealCook>();
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                OrderWithMealCook currOrder = extractOrderDetails(rs);
                orders.add(currOrder);
            }
            connection.close();
            return orders;
        } catch (SQLException e) {
            throw new RuntimeException("Error in get all order data", e);
        }
    }


    @Override
    public List<OrderWithMealCook> getAllPastOrderData(long buyerID) {
        try {
            Connection connection = this.source.getConnection();
            String query = "SELECT o.id, o.orderStatus, o.cookStatus, o.quantity, o.pickupDate, o.pickupTime, o.timePlaced," +
                    " o.total, o.mealID, o.buyerID, m.name, m.price, c.firstName, c.lastName, c.street, c.city, c.postcode, c.state " +
                    "FROM Orders AS o JOIN Listings as m ON o.mealID = m.id  JOIN Users as c ON m.cookID = c.id WHERE o.buyerID = ? AND o.pickupDate < CURRENT_DATE ;";
            PreparedStatement stm = connection.prepareStatement(query);
            stm.setLong(1, buyerID);
            List<OrderWithMealCook> orders = new ArrayList<OrderWithMealCook>();
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                OrderWithMealCook currOrder = extractOrderDetails(rs);
                orders.add(currOrder);
            }
            connection.close();
            return orders;
        } catch (SQLException e) {
            throw new RuntimeException("Error in get past orders", e);
        }
    }


    @Override
    public List<OrderWithMealCook> getAllCurrentOrderData(long buyerID) {
        try {
            Connection connection = this.source.getConnection();
            String query = "SELECT o.id, o.orderStatus, o.cookStatus, o.quantity, o.pickupDate, o.pickupTime, o.timePlaced," +
                    " o.total, o.mealID, o.buyerID, m.name, m.price, c.firstName, c.lastName, c.street, c.city, c.postcode, c.state " +
                    "FROM Orders AS o JOIN Listings as m ON o.mealID = m.id  JOIN Users as c ON m.cookID = c.id WHERE o.buyerID = ? AND o.pickupDate >= CURRENT_DATE ;";
            PreparedStatement stm = connection.prepareStatement(query);
            stm.setLong(1, buyerID);
            List<OrderWithMealCook> orders = new ArrayList<OrderWithMealCook>();
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                OrderWithMealCook currOrder = extractOrderDetails(rs);
                orders.add(currOrder);
            }
            connection.close();
            return orders;
        } catch (SQLException e) {
            throw new RuntimeException("Error in get current orders", e);
        }
    }



    // implement the row mappers

    private static class OrderRowMapper implements RowMapper<Order> {
        @Override
        public Order mapRow(ResultSet rs, int rowNum) throws SQLException {
            Order o = new Order();
            o.setId(rs.getLong("id"));
            o.setOrderStatus(OrderStatus.valueOf(rs.getString("orderStatus")));
            o.setCookStatus(CookStatus.valueOf(rs.getString("cookStatus")));
            o.setQuantity(rs.getInt("quantity"));
            o.setPickupDate(rs.getDate("pickupDate"));
            o.setPickupTime(rs.getTime("pickupTime"));
            o.setTotal(rs.getDouble("total"));
            o.setMealID(rs.getInt("mealID"));
            o.setBuyerID(rs.getInt("buyerID"));

            return o;
        }
    }


    private static class OrderWithMealCookRowMapper implements RowMapper<OrderWithMealCook> {
        @Override
        public OrderWithMealCook mapRow(ResultSet rs, int rowNum) throws SQLException {
            OrderWithMealCook o = new OrderWithMealCook();
            o.setId(rs.getLong("id"));
            o.setOrderStatus(OrderStatus.valueOf(rs.getString("orderStatus")));
            o.setCookStatus(CookStatus.valueOf(rs.getString("cookStatus")));
            o.setQuantity(rs.getInt("quantity"));
            o.setPickupDate(rs.getDate("pickupDate"));
            o.setPickupTime(rs.getTime("pickupTime"));
            o.setTotal(rs.getDouble("total"));
            o.setMealID(rs.getInt("mealID"));
            o.setBuyerID(rs.getInt("buyerID"));

            o.setFirstName(rs.getString("firstName"));
            o.setLastName(rs.getString("lastName"));
            o.setStreet(rs.getString("street"));
            o.setCity(rs.getString("city"));
            o.setPostcode(rs.getInt("postcode"));
            o.setState(rs.getString("state"));

            o.setPrice(rs.getDouble("price"));
            o.setMealName(rs.getString("name"));

            return o;
        }
    }

}
