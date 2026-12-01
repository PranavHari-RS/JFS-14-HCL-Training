
package com.pgcrp.salesanalytics;

import java.util.*;
import java.util.stream.Collectors;

public class SalesAnalytics {

    // 1. Calculate revenue by category
    public static void revenueByCategory(List<Order> orders) {

        Map<String, Double> revenue = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getCategory,
                        Collectors.summingDouble(
                                Order::getTotalAmount
                        )
                ));

        System.out.println("\n========== REVENUE BY CATEGORY ==========");

        revenue.forEach((category, amount) ->
                System.out.printf("%-15s : ₹%.2f%n", category, amount)
        );
    }


    // 2. Find Top 3 Customers
    public static void topThreeCustomers(List<Order> orders) {

        Map<String, Double> customerSpending = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getCustomerName,
                        Collectors.summingDouble(
                                Order::getTotalAmount
                        )
                ));

        System.out.println("\n========== TOP 3 CUSTOMERS ==========");

        customerSpending.entrySet().stream()
                .sorted(Map.Entry.<String, Double>
                        comparingByValue().reversed())
                .limit(3)
                .forEach(entry ->
                        System.out.printf("%-15s : ₹%.2f%n",
                                entry.getKey(), entry.getValue())
                );
    }


    // 3. Partition Orders by Status
    public static void ordersByStatus(List<Order> orders) {

        Map<Boolean, List<Order>> partitionedOrders =
                orders.stream()
                        .collect(Collectors.partitioningBy(
                                order -> order.getStatus()
                                        .equals("DELIVERED")
                        ));

        System.out.println("\n========== ORDERS BY STATUS ==========");

        System.out.println("\nDELIVERED ORDERS:");

        partitionedOrders.get(true).forEach(order ->
                System.out.println(
                        "Order ID: " + order.getOrderId()
                                + " | Customer: " + order.getCustomerName()
                                + " | Status: " + order.getStatus()
                )
        );

        System.out.println("\nNON-DELIVERED ORDERS:");

        partitionedOrders.get(false).forEach(order ->
                System.out.println(
                        "Order ID: " + order.getOrderId()
                                + " | Customer: " + order.getCustomerName()
                                + " | Status: " + order.getStatus()
                )
        );
    }


    // 4. Calculate Average Basket Size
    public static void averageBasketSize(List<Order> orders) {

        double average = orders.stream()
                .mapToInt(Order::getQuantity)
                .average()
                .orElse(0.0);

        System.out.println("\n========== AVERAGE BASKET SIZE ==========");

        System.out.printf("Average Basket Size: %.2f items%n", average);
    }


    // 5. Comma-Joined Product List
    public static void productList(List<Order> orders) {

        String products = orders.stream()
                .map(Order::getProductName)
                .collect(Collectors.joining(", "));

        System.out.println("\n========== PRODUCT LIST ==========");

        System.out.println("Products: " + products);
    }


    // 6. Compare Sequential and Parallel Processing
    public static void comparePerformance(List<Order> orders) {

        System.out.println("\n========== SEQUENTIAL VS PARALLEL ==========");

        // Sequential processing
        long sequentialStart = System.nanoTime();

        double sequentialResult = orders.stream()
                .mapToDouble(order -> cpuHeavyCalculation(
                        order.getTotalAmount()))
                .sum();

        long sequentialEnd = System.nanoTime();

        // Parallel processing
        long parallelStart = System.nanoTime();

        double parallelResult = orders.parallelStream()
                .mapToDouble(order -> cpuHeavyCalculation(
                        order.getTotalAmount()))
                .sum();

        long parallelEnd = System.nanoTime();

        // Calculate execution time
        long sequentialTime = sequentialEnd - sequentialStart;
        long parallelTime = parallelEnd - parallelStart;

        System.out.printf("Sequential Result: %.2f%n", sequentialResult);
        System.out.printf("Parallel Result:   %.2f%n", parallelResult);

        System.out.printf("Sequential Time: %d ms%n",
                sequentialTime / 1_000_000);

        System.out.printf("Parallel Time:   %d ms%n",
                parallelTime / 1_000_000);
    }

    // CPU-heavy calculation
    private static double cpuHeavyCalculation(double amount) {

        double result = amount;

        for (int i = 0; i < 10000; i++) {
            result = Math.sqrt(result * result + 1);
        }

        return result;
    }
}
