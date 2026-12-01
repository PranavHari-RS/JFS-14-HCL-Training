
package com.pgcrp.salesanalytics;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        // Generate 1000 sample orders
        List<Order> orders = generateOrders();

        System.out.println("Total Orders Generated: " + orders.size());

        // Requirement 1: Revenue by Category
        SalesAnalytics.revenueByCategory(orders);

        // Requirement 2: Top 3 Customers
        SalesAnalytics.topThreeCustomers(orders);

        // Requirement 3: Orders Partitioned by Status
        SalesAnalytics.ordersByStatus(orders);

        // Requirement 4: Average Basket Size
        SalesAnalytics.averageBasketSize(orders);

        // Requirement 5: Comma-Joined Product List
        SalesAnalytics.productList(orders);

        // Requirement 6: Sequential vs Parallel Performance
        SalesAnalytics.comparePerformance(orders);
    }

    // Generate 1000 sample orders
    private static List<Order> generateOrders() {

        List<Order> orders = new ArrayList<>();

        Random random = new Random(42);

        // 30 Customers
        String[] customers = {
                "Pranav", "Sailesh", "Kumar", "Arun", "Vijay",
                "Rahul", "Ajay", "Karthik", "Surya", "Manoj",
                "Deepak", "Ravi", "Hari", "Santhosh", "Gokul",
                "Naveen", "Dinesh", "Vignesh", "Ashwin", "Bala",
                "Varun", "Sanjay", "Ramesh", "Mohan", "Kiran",
                "Akash", "Sathish", "Ganesh", "Lokesh", "Praveen"
        };

        // 20 Products
        String[] products = {
                "Laptop", "Smartphone", "Headphones", "Smartwatch",
                "T-Shirt", "Jeans", "Jacket", "Shoes",
                "Rice", "Wheat Flour", "Cooking Oil", "Sugar",
                "Novel", "Notebook", "Pen Set", "Dictionary",
                "Office Chair", "Study Table", "Bookshelf", "Sofa"
        };

        // 5 Categories
        String[] categories = {
                "Electronics", "Clothing", "Grocery",
                "Books", "Furniture"
        };

        // Base price for each product
        double[] basePrices = {
                50000, 20000, 3000, 5000,
                800, 1500, 2500, 3000,
                100, 60, 180, 50,
                300, 80, 150, 400,
                6000, 10000, 7000, 25000
        };

        // 4 Order Statuses
        String[] statuses = {
                "DELIVERED", "PENDING", "SHIPPED", "CANCELLED"
        };

        // Generate 1000 orders
        for (int i = 1; i <= 1000; i++) {

            int customerIndex = random.nextInt(customers.length);

            int productIndex = random.nextInt(products.length);

            // Each category contains 4 products
            int categoryIndex = productIndex / 4;

            int quantity = random.nextInt(5) + 1;

            double price = basePrices[productIndex]
                    * (0.9 + random.nextDouble() * 0.2);

            price = Math.round(price * 100.0) / 100.0;

            String status = statuses[random.nextInt(statuses.length)];

            Order order = new Order(
                    1000 + i,
                    customers[customerIndex],
                    products[productIndex],
                    categories[categoryIndex],
                    quantity,
                    price,
                    status
            );

            orders.add(order);
        }

        return orders;
    }
}
