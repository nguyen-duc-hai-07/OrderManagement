package service;

import dao.CustomerDAO;
import dao.OrderDAO;
import dao.ProductDAO;
import dao.impl.CustomerDAOImpl;
import dao.impl.OrderDAOImpl;
import dao.impl.ProductDAOImpl;
import dbutil.DBConnectionPool;
import model.Customer;
import model.Order;
import model.Product;

import java.sql.Connection;
import java.util.List;

public class OrderServiceImpl implements OrderService {

    private final CustomerDAO customerDAO = new CustomerDAOImpl();
    private final ProductDAO productDAO = new ProductDAOImpl();
    private final OrderDAO orderDAO = new OrderDAOImpl();
    private final DBConnectionPool pool = DBConnectionPool.getInstance();

    public void addCustomer(Customer customer) throws Exception {
        Connection conn = null;

        try {
            conn = pool.getConnection();

            customerDAO.insert(conn, customer);

            conn.commit();
        } catch (Exception e) {
            try {
                if(conn != null) {
                    conn.rollback();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } finally {
            conn.close();
        }
    }

    public void addProduct(Product product) throws Exception {
        Connection conn = null;

        try {
            conn = pool.getConnection();

            productDAO.insert(conn, product);

            conn.commit();
        } catch (Exception e) {
            try {
                if(conn != null) {
                    conn.rollback();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } finally {
            conn.close();
        }
    }

    public void addOrder(int customerId, int productId, int amount) throws Exception {
        Connection conn = null;

        try {
            conn = pool.getConnection();

            Product product = productDAO.findById(conn, productId);

            if(product == null) {
                throw new Exception("Product not found");
            }

            if(product.getQuantity() < amount) {
                throw new Exception("Insufficient quantity");
            }

            Customer customer = customerDAO.findById(conn, customerId);

            if(customer == null) {
                throw new Exception("Customer not found");
            }

            double totalPrice = product.getPrice() * amount;

            Order order = new Order(customerId, productId, amount, totalPrice);

            productDAO.updateQuantity(conn, productId, product.getQuantity() - amount);

            orderDAO.insert(conn,order);

            conn.commit();
        } catch (Exception e) {
            try {
                if(conn != null) {
                    conn.rollback();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } finally {
            conn.close();
        }
    }

    public List<Customer> getAllCustomers() throws Exception {
        Connection conn = pool.getConnection();

        try {
            List<Customer> customers = customerDAO.findAll(conn);
            conn.commit();
            return customers;
        } catch (Exception e) {
            conn.rollback();
            throw e;
        } finally {
            conn.close();
        }
    }
    public List<Product> getAllProducts() throws Exception {
        Connection conn = pool.getConnection();
        try {
            List<Product> products = productDAO.findAll(conn);
            conn.commit();
            return products;
        } catch (Exception e) {
            conn.rollback();
            throw e;
        } finally {
            conn.close();
        }
    }
    public List<Order> getAllOrders() throws Exception {
        Connection conn = pool.getConnection();
        try {
            List<Order> orders = orderDAO.findAll(conn);
            conn.commit();
            return orders;
        } catch (Exception e) {
            conn.rollback();
            throw e;
        } finally {
            conn.close();
        }
    }
    public List<Order> getOrdersByCustomerId(int customerId) throws Exception {
        Connection conn = pool.getConnection();
        try {
            List<Order> orders = orderDAO.findByCustomerId(conn, customerId);
            conn.commit();
            return orders;
        } catch (Exception e) {
            conn.rollback();
            throw e;
        } finally {
            conn.close();
        }
    }

    public void deleteOrder(int orderId) throws Exception {
        Connection conn = pool.getConnection();
        try {
            Order order = orderDAO.findById(conn, orderId);

            if(order == null) {
                throw new Exception("Order not found");
            }
            orderDAO.delete(conn, orderId);

            Product product = productDAO.findById(conn, order.getProductId());
            productDAO.updateQuantity(conn,product.getId() , product.getQuantity() + order.getAmount());
            conn.commit();
        } catch (Exception e) {
            conn.rollback();
            throw e;
        } finally {
            conn.close();
        }
    }
}
