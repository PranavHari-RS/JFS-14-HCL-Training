
package com.pgcrp.priceaggregator;

import com.pgcrp.priceaggregator.supplier.PriceSupplier;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorPriceFetcher {

    public static void main(String[] args) throws Exception {

        long startTime = System.currentTimeMillis();

        System.out.println("===== EXECUTOR SERVICE PRICE FETCHING =====");

        // Create a thread pool with 3 threads
        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        // Create Callable tasks
        Callable<String> taskA = () ->
                PriceSupplier.fetchPrice("Supplier A", 1500);

        Callable<String> taskB = () ->
                PriceSupplier.fetchPrice("Supplier B", 2000);

        Callable<String> taskC = () ->
                PriceSupplier.fetchPrice("Supplier C", 1000);

        // Submit tasks simultaneously
        Future<String> futureA = executor.submit(taskA);
        Future<String> futureB = executor.submit(taskB);
        Future<String> futureC = executor.submit(taskC);

        // Retrieve results
        String priceA = futureA.get();
        String priceB = futureB.get();
        String priceC = futureC.get();

        System.out.println("\n===== FINAL PRICES =====");

        System.out.println(priceA);
        System.out.println(priceB);
        System.out.println(priceC);

        // Shutdown executor
        executor.shutdown();

        long endTime = System.currentTimeMillis();

        System.out.println(
                "\nTotal Time: " +
                        (endTime - startTime) / 1000.0 +
                        " seconds"
        );
    }
}
