
package com.pgcrp.priceaggregator;

import com.pgcrp.priceaggregator.supplier.PriceSupplier;

public class SequentialPriceFetcher {

    public static void main(String[] args) {

        long startTime = System.currentTimeMillis();

        System.out.println("===== SEQUENTIAL PRICE FETCHING =====");

        String priceA =
                PriceSupplier.fetchPrice("Supplier A", 1500);

        String priceB =
                PriceSupplier.fetchPrice("Supplier B", 2000);

        String priceC =
                PriceSupplier.fetchPrice("Supplier C", 1000);

        System.out.println("\n===== FINAL PRICES =====");

        System.out.println(priceA);
        System.out.println(priceB);
        System.out.println(priceC);

        long endTime = System.currentTimeMillis();

        System.out.println(
                "\nTotal Time: " +
                        (endTime - startTime) / 1000.0 +
                        " seconds"
        );
    }
}
