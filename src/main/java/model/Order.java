package model;

public class Order {
    private int id;
    private int customerId;
    private int productId;
    private  int amount;
    private double totalPrice;

    private String customerName;
    private String productName;

    public Order() {}

    public Order(int customerId, int productId, int amount, double totalPrice) {
        this.customerId = customerId;
        this.productId = productId;
        this.amount = amount;
        this.totalPrice = totalPrice;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getCustomerId() {
        return customerId;
    }
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
    public int getProductId() {
        return productId;
    }
    public void setProductId(int productId) {
        this.productId = productId;
    }
    public int getAmount() {
        return amount;
    }
    public void setAmount(int amount) {
        this.amount = amount;
    }
    public double getTotalPrice() {
        return totalPrice;
    }
    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    public String getProductName() {
        return productName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String toString() {
        return String.format("Order{id=%d, customer=%s, product=%s, amount=%d, total=%.2f}",
                id, customerName, productName, amount, totalPrice);
    }
}
