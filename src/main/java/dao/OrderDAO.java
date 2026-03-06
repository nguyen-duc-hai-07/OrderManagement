package dao;

import model.Order;

import java.util.*;
import java.sql.Connection;

public interface OrderDAO {

    void insert(Connection conn , Order order) throws Exception;

    Order findById(Connection conn , int id) throws Exception;

    List<Order> findAll(Connection conn) throws Exception;

    List<Order> findByCustomerId(Connection conn , int customerId) throws Exception;

    void delete(Connection conn , int id) throws Exception;
}
