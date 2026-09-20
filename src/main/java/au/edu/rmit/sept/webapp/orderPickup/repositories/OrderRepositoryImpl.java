package au.edu.rmit.sept.webapp.orderPickup.repositories;

import au.edu.rmit.sept.webapp.orderPickup.models.CookStatus;
import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderItem;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class OrderRepositoryImpl implements OrderRepository {
    private final DataSource source;

    public OrderRepositoryImpl(DataSource source) {
        this.source = source;
    }

    @Override
    public List<Order> findActiveOrdersByCookID(int cookID) {

        String sql = """
            SELECT o.*,
                   COALESCE(
                       (
                           SELECT SUM(oi2.quantity)
                           FROM OrderItems oi2
                           JOIN Listings l2 ON l2.id = oi2.listingID
                           WHERE oi2.orderID = o.id
                             AND l2.cookID = ?
                       ),
                       0
                   ) AS totalQuantity
            FROM Orders o
            WHERE EXISTS (
                SELECT 1
                FROM OrderItems oi
                JOIN Listings l ON l.id = oi.listingID
                WHERE oi.orderID = o.id
                  AND l.cookID = ?
            )
              AND o.cookStatus NOT IN ('pickedUp', 'cancelled')
            ORDER BY o.pickupDate ASC, o.pickupTime ASC;
            """;

        List<Order> orders = new ArrayList<>();
        try (
                Connection connection = source.getConnection();
                PreparedStatement stm = connection.prepareStatement(sql)
        ) {
            stm.setInt(1, cookID);
            stm.setInt(2, cookID);

            try (ResultSet rs = stm.executeQuery()) {
                while (rs.next()) {
                    orders.add(mapOrder(rs));
                }
            }
            return orders;
        } catch (SQLException e) {
            throw new UncategorizedSQLException("Error finding active orders", sql, e);
        }
    }

    @Override
    public List<Order> findByCookIDAndStatus(int cookID, CookStatus status) {

        String sql = """
            SELECT o.*,
                   COALESCE(
                       (
                           SELECT SUM(oi2.quantity)
                           FROM OrderItems oi2
                           JOIN Listings l2 ON l2.id = oi2.listingID
                           WHERE oi2.orderID = o.id
                             AND l2.cookID = ?
                       ),
                       0
                   ) AS totalQuantity
            FROM Orders o
            WHERE EXISTS (
                SELECT 1
                FROM OrderItems oi
                JOIN Listings l ON l.id = oi.listingID
                WHERE oi.orderID = o.id
                  AND l.cookID = ?
            )
              AND o.cookStatus = ?
            ORDER BY o.pickupDate ASC, o.pickupTime ASC;
            """;

        List<Order> orders = new ArrayList<>();
        try (
                Connection connection = source.getConnection();
                PreparedStatement stm = connection.prepareStatement(sql)
        ) {
            stm.setInt(1, cookID);
            stm.setInt(2, cookID);
            stm.setString(3, status.getDatabaseValue());

            try (ResultSet rs = stm.executeQuery()) {
                while (rs.next()) {
                    orders.add(mapOrder(rs));
                }
            }
            return orders;
        } catch (SQLException e) {
            throw new UncategorizedSQLException("Error finding orders by cook status", sql, e);
        }
    }

    @Override
    public Optional<Order> findById(long orderID) {

        String sql = """
                SELECT o.*,
                       COALESCE(
                           (
                               SELECT SUM(oi.quantity)
                               FROM OrderItems oi
                               WHERE oi.orderID = o.id
                           ),
                           0
                       ) AS totalQuantity
                FROM Orders o
                WHERE o.id = ?;
                """;

        try (
                Connection connection = source.getConnection();
                PreparedStatement stm = connection.prepareStatement(sql)
        ) {
            stm.setLong(1, orderID);

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapOrder(rs));
                }
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new UncategorizedSQLException("Error finding order by ID", sql, e);
        }
    }

    @Override
    public List<OrderItem> findItemsByOrderID(long orderID) {

        String sql = """
                SELECT *
                FROM OrderItems
                WHERE orderID = ?
                ORDER BY id ASC;
                """;

        List<OrderItem> items = new ArrayList<>();
        try (
                Connection connection = source.getConnection();
                PreparedStatement stm = connection.prepareStatement(sql)
        ) {
            stm.setLong(1, orderID);

            try (ResultSet rs = stm.executeQuery()) {
                while (rs.next()) {
                    items.add(mapOrderItem(rs));
                }
            }
            return items;
        } catch (SQLException e) {
            throw new UncategorizedSQLException("Error finding order items", sql, e);
        }
    }

    @Override
    public long countActiveOrders(int cookID) {

        String sql = """
            SELECT COUNT(*)
            FROM Orders o
            WHERE EXISTS (
                SELECT 1
                FROM OrderItems oi
                JOIN Listings l ON l.id = oi.listingID
                WHERE oi.orderID = o.id
                  AND l.cookID = ?
            )
              AND o.cookStatus NOT IN ('pickedUp', 'cancelled');
            """;

        try (
                Connection connection = source.getConnection();
                PreparedStatement stm = connection.prepareStatement(sql)
        ) {
            stm.setInt(1, cookID);

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
            return 0;
        } catch (SQLException e) {
            throw new UncategorizedSQLException("Error counting active orders", sql, e);
        }
    }

    @Override
    public long countByCookStatus(int cookID, CookStatus status) {

        String sql = """
            SELECT COUNT(*)
            FROM Orders o
            WHERE EXISTS (
                SELECT 1
                FROM OrderItems oi
                JOIN Listings l ON l.id = oi.listingID
                WHERE oi.orderID = o.id
                  AND l.cookID = ?
            )
              AND o.cookStatus = ?;
            """;

        try (
                Connection connection = source.getConnection();
                PreparedStatement stm = connection.prepareStatement(sql)
        ) {
            stm.setInt(1, cookID);
            stm.setString(2, status.getDatabaseValue());

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
            return 0;
        } catch (SQLException e) {
            throw new UncategorizedSQLException("Error counting orders by cook status", sql, e);
        }
    }

    @Override
    public int updateCookStatus(long orderID, int cookID, CookStatus status) {

        String sql = """
            UPDATE Orders
            SET cookStatus = ?
            WHERE id = ?
              AND EXISTS (
                  SELECT 1
                  FROM OrderItems oi
                  JOIN Listings l ON l.id = oi.listingID
                  WHERE oi.orderID = Orders.id
                    AND l.cookID = ?
              );
            """;

        try (
                Connection connection = source.getConnection();
                PreparedStatement stm = connection.prepareStatement(sql)
        ) {
            stm.setString(1, status.getDatabaseValue());
            stm.setLong(2, orderID);
            stm.setInt(3, cookID);

            return stm.executeUpdate();
        } catch (SQLException e) {
            throw new UncategorizedSQLException("Error updating cook status", sql, e);
        }
    }

    @Override
    public int markAsPickedUp(long orderID, int cookID, LocalDateTime completedAt) {

        String sql = """
        UPDATE Orders
        SET cookStatus = 'pickedUp',
            completedAt = ?
        WHERE id = ?
          AND EXISTS (
              SELECT 1
              FROM OrderItems oi
              JOIN Listings l
                  ON l.id = oi.listingID
              WHERE oi.orderID = Orders.id
                AND l.cookID = ?
          );
        """;

        try (
                Connection connection = source.getConnection();
                PreparedStatement stm = connection.prepareStatement(sql)
        ) {
            stm.setTimestamp(1, Timestamp.valueOf(completedAt));
            stm.setLong(2, orderID);
            stm.setInt(3, cookID);

            return stm.executeUpdate();
        } catch (SQLException e) {
            throw new UncategorizedSQLException("Error marking order as picked up", sql, e);
        }
    }

    @Override
    public int updateItemPrepared(long orderItemID, long orderID, boolean prepared) {

        String sql = """
                UPDATE OrderItems
                SET prepared = ?
                WHERE id = ?
                  AND orderID = ?;
                """;

        try (
                Connection connection = source.getConnection();
                PreparedStatement stm = connection.prepareStatement(sql)
        ) {
            stm.setBoolean(1, prepared);
            stm.setLong(2, orderItemID);
            stm.setLong(3, orderID);

            return stm.executeUpdate();
        } catch (SQLException e) {
            throw new UncategorizedSQLException("Error updating item prepared status", sql, e);
        }
    }

    @Override
    public long countCompletedBetween(int cookID, LocalDateTime start, LocalDateTime end) {

        String sql = """
            SELECT COUNT(*)
            FROM Orders o
            WHERE EXISTS (
                SELECT 1
                FROM OrderItems oi
                JOIN Listings l
                    ON l.id = oi.listingID
                WHERE oi.orderID = o.id
                  AND l.cookID = ?
            )
              AND o.cookStatus = 'pickedUp'
              AND o.completedAt >= ?
              AND o.completedAt < ?;
            """;


        try (
                Connection connection = source.getConnection();
                PreparedStatement stm = connection.prepareStatement(sql)
        ) {
            stm.setInt(1, cookID);
            stm.setTimestamp(2, Timestamp.valueOf(start));
            stm.setTimestamp(3, Timestamp.valueOf(end));

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
            return 0;
        } catch (SQLException e) {
            throw new UncategorizedSQLException("Error counting completed orders", sql, e);
        }
    }

    @Override
    public BigDecimal getEarningsBetween(int cookID, LocalDateTime start, LocalDateTime end) {

        String sql = """
        SELECT COALESCE(SUM(o.total), 0)
        FROM Orders o
        WHERE EXISTS (
            SELECT 1
            FROM OrderItems oi
            JOIN Listings l
                ON l.id = oi.listingID
            WHERE oi.orderID = o.id
              AND l.cookID = ?
        )
          AND o.cookStatus = 'pickedUp'
          AND o.completedAt >= ?
          AND o.completedAt < ?;
        """;

        try (
                Connection connection = source.getConnection();
                PreparedStatement stm = connection.prepareStatement(sql)
        ) {
            stm.setInt(1, cookID);
            stm.setTimestamp(2, Timestamp.valueOf(start));
            stm.setTimestamp(3, Timestamp.valueOf(end));

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    BigDecimal earnings = rs.getBigDecimal(1);
                    return earnings != null ? earnings : BigDecimal.ZERO;
                }
            }
            return BigDecimal.ZERO;
        } catch (SQLException e) {
            throw new UncategorizedSQLException("Error calculating earnings", sql, e);
        }
    }

    @Override
    public List<Order> findLastTenHistoryOrders(int cookID) {

        String sql = """
            SELECT o.*,
                   COALESCE(
                       (
                           SELECT SUM(oi2.quantity)
                           FROM OrderItems oi2
                           JOIN Listings l2
                               ON l2.id = oi2.listingID
                           WHERE oi2.orderID = o.id
                             AND l2.cookID = ?
                       ),
                       0
                   ) AS totalQuantity
            FROM Orders o
            WHERE EXISTS (
                SELECT 1
                FROM OrderItems oi
                JOIN Listings l
                    ON l.id = oi.listingID
                WHERE oi.orderID = o.id
                  AND l.cookID = ?
            )
              AND o.cookStatus IN ('pickedUp', 'cancelled')
            ORDER BY COALESCE(o.completedAt, o.timePlaced) DESC
            LIMIT 10;
            """;

        List<Order> orders = new ArrayList<>();
        try (
                Connection connection = source.getConnection();
                PreparedStatement stm = connection.prepareStatement(sql)
        ) {
            stm.setInt(1, cookID);
            stm.setInt(2, cookID);

            try (ResultSet rs = stm.executeQuery()) {
                while (rs.next()) {
                    orders.add(mapOrder(rs));
                }
            }
            return orders;
        } catch (SQLException e) {
            throw new UncategorizedSQLException("Error finding order history", sql, e);
        }
    }

    // helper functions!!

    // repetitive so helper function is used to keep implementation clean
    private Order mapOrder(ResultSet rs) throws SQLException {
        return new Order(
                rs.getLong("id"),
                rs.getString("orderStatus"),
                rs.getString("cookStatus"),

                // quantity now comes from all OrderItems
                rs.getInt("totalQuantity"),

                rs.getDate("pickupDate"),
                rs.getTime("pickupTime"),
                rs.getTime("timePlaced"),
                rs.getDouble("total"),

                // order can now contain multiple listings,
                // so there is no single mealID anymore.
                rs.getInt("mealID"),
                rs.getInt("buyerID"),
                rs.getTime("completedAt")
        );
    }

    // order item mapper
    private OrderItem mapOrderItem(ResultSet rs) throws SQLException {
        return new OrderItem(
                rs.getLong("id"),
                rs.getLong("orderID"),

                // integer rather than primitive int so NULL can be preserved
                rs.getObject("listingID", Integer.class),

                rs.getString("itemName"),
                rs.getInt("quantity"),
                rs.getBigDecimal("unitPrice"),
                rs.getBoolean("prepared")
        );
    }
}