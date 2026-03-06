package dao.impl;

import dao.ProductDAO;
import model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProductDAOImpl implements ProductDAO {
    public void insert(Connection conn , Product product) throws Exception {
        String sql = "INSERT INTO products (name, price,quantity) VALUES (?, ?, ?) RETURNING id";

        try(PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, product.getName());
            ps.setDouble(2, product.getPrice());
            ps.setInt(3, product.getQuantity());
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                product.setId(rs.getInt(1));
            }
        }
    }

    public Product findById(Connection conn , int id) throws Exception {
        String sql = "SELECT * FROM products WHERE id = ?";

        try(PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                return new Product(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getDouble(3),
                        rs.getInt(4)
                );
            }
        }
        return null;
    }

    public List<Product> findAll(Connection conn) throws Exception {
        String sql = "SELECT * FROM products";
        List<Product> products = new ArrayList<>();

        try(PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                products.add(new Product(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getDouble(3),
                        rs.getInt(4)
                ));
            }
        }
        return products;
    }

    public void updateQuantity(Connection conn, int id, int quantity) throws Exception {

        String sql = "UPDATE products SET quantity = ? WHERE id = ?";

        try(PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, quantity);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }
}
