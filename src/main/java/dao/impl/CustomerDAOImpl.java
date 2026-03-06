package dao.impl;

import dao.CustomerDAO;
import model.Customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

public class CustomerDAOImpl implements CustomerDAO {

    public void insert(Connection conn , Customer customer) throws Exception {
        String sql = "INSERT INTO customers (name, email) VALUES (?, ?) RETURNING id";

        try(PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, customer.getName());
            ps.setString(2, customer.getEmail());

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                customer.setId(rs.getInt(1));
            }
        }
    }

    public Customer findById(Connection conn , int id) throws Exception {
        String sql = "SELECT * FROM customers WHERE id = ?";

        try(PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                return new Customer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email")
                );
            }
        }
        return null;
    }

    public List<Customer> findAll(Connection conn) throws Exception {
        String sql = "SELECT * FROM customers";
        List<Customer> customers = new ArrayList<>();

        try(PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                customers.add(new Customer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email")
                ));
            }
        }
        return customers;
    }
}
