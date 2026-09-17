package au.edu.rmit.sept.webapp.orderPickup.buyerDashboard.repositories;

import au.edu.rmit.sept.webapp.orderPickup.buyerDashboard.models.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.init.UncategorizedScriptException;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class BuyerDashRepositoryImpl implements BuyerDashRepository {

    private final DataSource source;

    @Autowired
    public BuyerDashRepositoryImpl(DataSource source) {
        this.source = source;
    }

    @Override
    public List<Order> findAll() {
        try {
            Connection connection = this.source.getConnection();
            PreparedStatement stm = connection.prepareStatement("SELECT * FROM Orders;");
            List<Order> orders = new ArrayList<Order>();
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Order currOrder = new Order(rs.getInt("id"), rs.getString("orderStatus"),
                        rs.getInt("quantity"), rs.getDate("pickupDate"), rs.getTime("pickupTime"),
                        rs.getTime("timePlaced"), rs.getFloat("total"), rs.getInt("mealID"), rs.getInt("buyerID"));
                orders.add(currOrder);
            }
            connection.close();
            return orders;
        } catch (SQLException e) {
            throw new UncategorizedScriptException("Error in findAll", e);
        }
    }

    @Override
    public List<Order> findAllByBuyerID(long buyerID) {
        try {
            Connection connection = this.source.getConnection();
            PreparedStatement stm = connection.prepareStatement("SELECT * FROM Orders WHERE buyerID = ?;");
            stm.setLong(1, buyerID);
            List<Order> orders = new ArrayList<Order>();
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Order currOrder = new Order(rs.getInt("id"), rs.getString("orderStatus"),
                        rs.getInt("quantity"), rs.getDate("pickupDate"), rs.getTime("pickupTime"),
                        rs.getTime("timePlaced"), rs.getFloat("total"), rs.getInt("mealID"), rs.getInt("buyerID"));
                orders.add(currOrder);
            }
            connection.close();
            return orders;
        } catch (SQLException e) {
            throw new UncategorizedScriptException("Error in findAll", e);
        }
    }

}
