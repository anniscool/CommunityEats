package au.edu.rmit.sept.webapp.orderPickup.repositories;

import au.edu.rmit.sept.webapp.orderPickup.models.CookStatus;
import au.edu.rmit.sept.webapp.orderPickup.models.Order;
import au.edu.rmit.sept.webapp.orderPickup.models.OrderItem;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class CookDashboardRepositoryImpl implements CookDashboardRepository {
    private final JdbcTemplate jdbcTemplate;

    public CookDashboardRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Order> findActiveOrdersByCookID(int cookID) {

        String sql = """
                SELECT o.*,
                TRIM(CONCAT(
                    COALESCE(u.firstName, ''),
                    ' ',
                    COALESCE(u.lastName, '')
                )) AS customerName,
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
            LEFT JOIN Users u ON u.id = o.buyerID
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


        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> {
                    Order order = mapOrder(rs);
                    order.setCustomerName(rs.getString("customerName"));
                    return order;
                },
                cookID,
                cookID
        );

    }

    @Override
    public List<Order> findByCookIDAndStatus(int cookID, CookStatus status) {

        String sql = """
            SELECT o.*,
                TRIM(CONCAT(
                    COALESCE(u.firstName, ''),
                    ' ',
                    COALESCE(u.lastName, '')
                )) AS customerName,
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
            LEFT JOIN Users u ON u.id = o.buyerID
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


        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> {
                    Order order = mapOrder(rs);
                    order.setCustomerName(rs.getString("customerName"));
                    return order;
                },
                cookID,
                cookID,
                status.getDatabaseValue()
        );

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

        List<Order> orders = jdbcTemplate.query(sql, (rs, rowNum) -> mapOrder(rs), orderID);
        return orders.stream().findFirst();
    }

    @Override
    public List<OrderItem> findItemsByOrderID(long orderID, int cookID) {

        String sql = """
        SELECT oi.*
        FROM OrderItems oi
        JOIN Listings l ON oi.listingID = l.id
        WHERE oi.orderID = ?
          AND l.cookID = ?
        ORDER BY oi.id ASC;
        """;

        return jdbcTemplate.query(sql,
                (rs, rowNum) -> mapOrderItem(rs), orderID, cookID);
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

        return jdbcTemplate.queryForObject(sql, Long.class, cookID);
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

        return jdbcTemplate.queryForObject(sql, Long.class, cookID, status.getDatabaseValue());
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

        return jdbcTemplate.update(sql, status.getDatabaseValue(), orderID, cookID);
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

        return jdbcTemplate.update(sql, Timestamp.valueOf(completedAt), orderID, cookID);
    }

    @Override
    public int updateItemPrepared(long orderItemID, long orderID, int cookID, boolean prepared) {

        String sql = """
        UPDATE OrderItems
        SET prepared = ?
        WHERE id = ?
          AND orderID = ?
          AND listingID IN (
              SELECT id
              FROM Listings
              WHERE cookID = ?
          );
        """;

        return jdbcTemplate.update(sql, prepared, orderItemID, orderID, cookID);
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

        Long count = jdbcTemplate.queryForObject(sql, Long.class, cookID, Timestamp.valueOf(start), Timestamp.valueOf(end));
        return count != null ? count : 0;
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

        BigDecimal earnings = jdbcTemplate.queryForObject(sql, BigDecimal.class, cookID, Timestamp.valueOf(start), Timestamp.valueOf(end));
        return earnings != null ? earnings : BigDecimal.ZERO;
    }

    @Override
    public List<Order> findLastTenHistoryOrders(int cookID) {

        String sql = """
            SELECT o.*,
                TRIM(CONCAT(
                    COALESCE(u.firstName, ''),
                    ' ',
                    COALESCE(u.lastName, '')
                )) AS customerName,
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
            LEFT JOIN Users u ON u.id = o.buyerID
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

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> {
                    Order order = mapOrder(rs);
                    order.setCustomerName(rs.getString("customerName"));
                    return order;
                },
                cookID,
                cookID
        );

    }

    @Override
    public List<Order> fetchPickedUpOrdersByOrderID(long cookID) {
        String sql = """
                SELECT o.*,
                TRIM(CONCAT(
                    COALESCE(u.firstName, ''),
                    ' ',
                    COALESCE(u.lastName, '')
                )) AS customerName,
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
                LEFT JOIN Users u ON u.id = o.buyerID
            WHERE EXISTS (
                SELECT 1
                FROM OrderItems oi
                JOIN Listings l
                    ON l.id = oi.listingID
                WHERE oi.orderID = o.id
                  AND l.cookID = ?
            )
              AND o.cookStatus IN ('pickedUp', 'cancelled')
            ORDER BY COALESCE(o.completedAt, o.timePlaced) DESC;
            """;

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> {
                    Order order = mapOrder(rs);
                    order.setCustomerName(rs.getString("customerName"));
                    return order;
                },
                cookID,
                cookID
        );
    }

    // helper functions!!

    // repetitive so helper function is used to keep implementation clean
    private Order mapOrder(ResultSet rs) throws SQLException {
        return new Order(
                rs.getLong("id"),
                rs.getString("orderStatus"),
                rs.getString("cookStatus"),

                rs.getInt("quantity"),

                rs.getDate("pickupDate"),
                rs.getTime("pickupTime"),
                rs.getTime("timePlaced"),
                rs.getDouble("total"),

                // order can now contain multiple listings,
                // so there is no single mealID anymore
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
                rs.getDate("datePickup"),
                rs.getTime("timePickup"),
                rs.getBoolean("prepared"),

                rs.getInt("buyerID")
        );
    }
}