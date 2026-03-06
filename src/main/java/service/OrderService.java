package service;

import model.Customer;
import model.Order;
import model.Product;

import java.util.*;

public interface OrderService {

    void addCustomer(Customer customer) throws Exception;

    void addProduct(Product product) throws Exception;

    void addOrder(int customerId, int productId, int amount) throws Exception;

    List<Customer> getAllCustomers() throws Exception;

    List<Product> getAllProducts() throws Exception;

    List<Order> getAllOrders() throws Exception;

    List<Order> getOrdersByCustomerId(int customerId) throws Exception;

    void deleteOrder(int orderId) throws Exception;
}
