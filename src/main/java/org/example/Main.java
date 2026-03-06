package org.example;

import model.Customer;
import model.Order;
import model.Product;
import service.OrderService;
import service.OrderServiceImpl;

import java.util.*;
import java.util.Scanner;

public class Main {
    private static final OrderService orderService = new OrderServiceImpl();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while(true) {
            System.out.println("1. Thêm khách hàng");
            System.out.println("2. Thêm sản phẩm");
            System.out.println("3. Đặt hàng");
            System.out.println("4. Xem tất cả đơn hàng");
            System.out.println("5. Xem đơn hàng theo khách hàng");
            System.out.println("6. Hủy đơn hàng");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1:
                        AddCustomer();
                        break;
                    case 2:
                        AddProduct();
                        break;
                    case 3:
                        AddOrder();
                        break;
                    case 4:
                        ViewAllOrders();
                        break;
                    case 5:
                        ViewOrderByCustomers();
                        break;
                    case 6:
                        DeleteOrder();
                        break;
                    case 0:
                        return;
                }
            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        }
    }

    static void AddCustomer() throws Exception {
        System.out.print("Nhập tên: ");
        String name = scanner.nextLine();
        System.out.print("Nhập email: ");
        String email = scanner.nextLine();

        orderService.addCustomer(new Customer(name , email));
        System.out.printf("Thêm thành công!");
    }
    static void AddProduct() throws Exception {
        System.out.print("Nhập tên sản phẩm: ");
        String name = scanner.nextLine();
        System.out.print("Nhập giá: ");
        Double price = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Nhập số luợng: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        orderService.addProduct(new Product(name,price,quantity));
    }

    static void AddOrder() throws Exception {
        List<Customer> customers = orderService.getAllCustomers();
        customers.forEach(System.out::println);

        System.out.println("Nhập customer id: ");
        int customerId = scanner.nextInt();
        scanner.nextLine();

        List<Product> products = orderService.getAllProducts();
        products.forEach(System.out::println);

        System.out.print("Nhập product id: ");
        int productId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nhập amount: ");
        int amount = scanner.nextInt();
        scanner.nextLine();

        orderService.addOrder(customerId,productId,amount);
    }

    static void ViewAllOrders() throws Exception {
        List<Order> orders = orderService.getAllOrders();
        orders.forEach(System.out::println);
    }

    static void ViewOrderByCustomers() throws Exception {
        List<Customer> customers = orderService.getAllCustomers();
        customers.forEach(System.out::println);

        System.out.print("Nhập customer id: ");
        int customerId = scanner.nextInt();
        scanner.nextLine();

        List<Order> orders = orderService.getOrdersByCustomerId(customerId);
        orders.forEach(System.out::println);
    }

    static void DeleteOrder() throws Exception {
        ViewAllOrders();

        System.out.print("Nhập order id: ");
        int orderId = scanner.nextInt();
        scanner.nextLine();

        orderService.deleteOrder(orderId);
    }
}