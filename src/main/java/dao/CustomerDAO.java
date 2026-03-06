package dao;

import model.Customer;

import java.util.*;
import java.sql.Connection;

public interface CustomerDAO {

    void insert(Connection conn , Customer customer) throws Exception;

    Customer findById(Connection conn , int id) throws Exception;

    List<Customer> findAll(Connection conn) throws Exception;
}
