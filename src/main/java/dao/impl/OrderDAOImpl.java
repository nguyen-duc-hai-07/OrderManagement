package dao.impl;

import dao.OrderDAO;
import model.Order;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class OrderDAOImpl implements OrderDAO {

    public void insert(Connection conn , Order order) throws Exception {

        String sql = "INSERT INTO orders (customer_id, product_id, amount , total_price) VALUES (?, ?, ?,?) RETURNING id";

        try(PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, order.getCustomerId());
            ps.setInt(2, order.getProductId());
            ps.setInt(3, order.getAmount());
            ps.setDouble(4, order.getTotalPrice());
            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
               order.setId(rs.getInt(1));
            }
        }
    }

    public Order findById(Connection conn , int id) throws Exception {

        String sql = "SELECT * FROM orders WHERE id = ?";

        try(PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                return new Order(
                        rs.getInt("customer_id"),
                        rs.getInt("product_id"),
                        rs.getInt("amount"),
                        rs.getDouble("total_price")
                );
            }
        }

        return null;
    }

    public List<Order> findAll(Connection conn) throws Exception {
        List<Order> orders = new ArrayList<>();
        String sql = """
                SELECT o.id, c.name AS customer_name, p.name AS product_name,
                o.amount, o.total_price
                FROM orders o
                JOIN customers c ON o.customer_id = c.id
                JOIN products  p ON o.product_id  = p.id
""";

        try(PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                Order order = new Order();
                order.setId(rs.getInt("id"));
                order.setCustomerName(rs.getString("customer_name"));
                order.setProductName(rs.getString("product_name"));
                order.setAmount(rs.getInt("amount"));
                order.setTotalPrice(rs.getDouble("total_price"));
                orders.add(order);
            }
            return orders;
        }
    }

    public List<Order> findByCustomerId(Connection conn , int customerId) throws Exception {
        List<Order> orders = new ArrayList<>();
        String sql = """
                SELECT o.id, c.name AS customer_name, p.name AS product_name,
                o.amount, o.total_price
                FROM orders o
                JOIN customers c ON o.customer_id = c.id
                JOIN products  p ON o.product_id  = p.id
                WHERE o.customer_id = ?
                """;

        try(PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                Order order = new Order();
                order.setId(rs.getInt("id"));
                order.setCustomerName(rs.getString("customer_name"));
                order.setProductName(rs.getString("product_name"));
                order.setAmount(rs.getInt("amount"));
                order.setTotalPrice(rs.getDouble("total_price"));
                orders.add(order);
            }
        }
        return orders;
    }

    public void delete(Connection conn , int id) throws Exception {
        String sql = "DELETE FROM orders WHERE id = ?";
        try(PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
