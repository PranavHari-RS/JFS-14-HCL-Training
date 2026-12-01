
package com.pgcrp.priceaggregator;

import com.pgcrp.priceaggregator.supplier.PriceSupplier;

import java.util.concurrent.CompletableFuture;

public class CompletableFuturePriceFetcher {

    public static void main(String[] args) {

        long startTime = System.currentTimeMillis();

        System.out.println(
                "===== COMPLETABLE FUTURE PRICE FETCHING ====="
        );

        // Supplier A - Successful execution
        CompletableFuture<String> futureA =
                CompletableFuture.supplyAsync(() ->
                        PriceSupplier.fetchPrice(
                                "Supplier A", 1500
                        )
                );

        // Supplier B - Simulated failure

        CompletableFuture<String> futureB =
                CompletableFuture.<String>supplyAsync(() -> {

                    System.out.println(
                            "Supplier B fetching price..."
                    );

                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException(e);
                    }

                    throw new RuntimeException(
                            "Supplier B is unavailable!"
                    );

                }).exceptionally(ex -> {

                    System.out.println(
                            "Error: " + ex.getMessage()
                    );

                    System.out.println(
                            "Handling Supplier B failure..."
                    );

                    return "Supplier B : Price unavailable";

                });

        // Supplier C - Successful execution
        CompletableFuture<String> futureC =
                CompletableFuture.supplyAsync(() ->
                        PriceSupplier.fetchPrice(
                                "Supplier C", 1000
                        )
                );

        // Wait for all suppliers to complete
        CompletableFuture<Void> allFutures =
                CompletableFuture.allOf(
                        futureA, futureB, futureC
                );

        // Display results after completion
        allFutures.thenRun(() -> {

            System.out.println(
                    "\n===== FINAL PRICES ====="
            );

            System.out.println(futureA.join());
            System.out.println(futureB.join());
            System.out.println(futureC.join());

        }).join();

        long endTime = System.currentTimeMillis();

        System.out.println(
                "\nTotal Time: " +
                        (endTime - startTime) / 1000.0 +
                        " seconds"
        );
    }
}
