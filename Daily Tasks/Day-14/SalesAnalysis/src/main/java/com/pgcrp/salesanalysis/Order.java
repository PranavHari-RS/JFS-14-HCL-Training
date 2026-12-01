
package com.pgcrp.salesanalytics;

public class Order {

    private int orderId;
    private String customerName;
    private String productName;
    private String category;
    private int quantity;
    private double price;
    private String status;

    public Order(int orderId, String customerName,
                 String productName, String category,
                 int quantity, double price, String status) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.productName = productName;
        this.category = category;
        this.quantity = quantity;
        this.price = price;
        this.status = status;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public String getStatus() {
        return status;
    }

    public double getTotalAmount() {
        return quantity * price;
    }
}
