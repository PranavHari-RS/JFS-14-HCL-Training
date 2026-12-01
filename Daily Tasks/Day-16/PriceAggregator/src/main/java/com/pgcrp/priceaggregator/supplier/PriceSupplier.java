
package com.pgcrp.priceaggregator.supplier;

public class PriceSupplier {

    public static String fetchPrice(
            String supplierName,
            long delay
    ) {

        System.out.println(
                supplierName + " fetching price..."
        );

        try {
            Thread.sleep(delay);
        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new RuntimeException(e);
        }

        String price = switch (supplierName) {
            case "Supplier A" -> "₹500";
            case "Supplier B" -> "₹550";
            case "Supplier C" -> "₹480";
            default -> "Price unavailable";
        };

        System.out.println(
                supplierName + " returned " + price
        );

        return supplierName + " : " + price;
    }
}
