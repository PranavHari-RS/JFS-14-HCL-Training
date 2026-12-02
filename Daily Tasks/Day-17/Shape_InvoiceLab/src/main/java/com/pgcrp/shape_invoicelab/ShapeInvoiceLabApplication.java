
package com.pgcrp.shape_invoicelab;

import java.util.List;
import java.util.Scanner;

public class ShapeInvoiceLabApplication {

    // Pattern matching switch for calculating area
    public static double calculateArea(Shape shape) {

        return switch (shape) {
            case Circle c ->
                    Math.PI * c.radius() * c.radius();

            case Rectangle r ->
                    r.length() * r.width();

            case Triangle t ->
                    0.5 * t.base() * t.height();
        };
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // 1. Pattern Matching Switch and Records
        System.out.println("===== SHAPE AREA CALCULATOR =====");

        List<Shape> shapes = List.of(
                new Circle(5),
                new Rectangle(10, 5),
                new Triangle(8, 6)
        );

        for (Shape shape : shapes) {
            System.out.println(
                    shape + " Area = " + calculateArea(shape)
            );
        }

        // 2. Text Block - Invoice Email Template
        System.out.println("\n===== INVOICE EMAIL =====");

        String customerName = "Pranav";
        String invoiceNumber = "INV-101";
        double amount = 2500.00;

        String invoiceEmail = """
                Dear %s,

                Thank you for your purchase!

                Invoice Number: %s
                Total Amount: Rs. %.2f

                Please complete your payment.

                Regards,
                PGCRP Billing Team
                """.formatted(customerName, invoiceNumber, amount);

        System.out.println(invoiceEmail);

        // 3. List.of() UnsupportedOperationException
        System.out.println("===== IMMUTABLE LIST DEMO =====");

        List<String> departments =
                List.of("Road", "Water", "Electricity");

        System.out.println("Departments: " + departments);

        try {
            departments.add("Sanitation");
        } catch (UnsupportedOperationException e) {
            System.out.println(
                    "Error: Cannot modify an immutable List.of() list."
            );
        }

        // 4. strip() and isBlank()
        System.out.println("\n===== USER INPUT CLEANING =====");

        System.out.print("Enter your name: ");

        String name = scanner.nextLine().strip();

        if (name.isBlank()) {
            System.out.println("Name cannot be empty or blank.");
        } else {
            System.out.println("Welcome, " + name + "!");
        }

        scanner.close();
    }
}
