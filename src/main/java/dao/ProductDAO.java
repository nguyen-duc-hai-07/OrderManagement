package dao;

import model.Product;

import java.util.*;
import java.sql.Connection;

public interface ProductDAO {

     void insert(Connection conn , Product product) throws Exception;

    Product findById(Connection conn , int id) throws Exception;

    List<Product> findAll(Connection conn) throws Exception;

    void updateQuantity(Connection conn, int id, int quantity) throws Exception;
}
