
package com.pgcrp.subscriptioncalculator.service;

import com.pgcrp.subscriptioncalculator.model.Subscription;
import com.pgcrp.subscriptioncalculator.repository.SubscriptionRepository;
import com.pgcrp.subscriptioncalculator.exception.SubscriptionNotFoundException;

import java.time.LocalDate;

public class SubscriptionLookupTest {

    public static void main(String[] args) {

        SubscriptionRepository repository =
                new SubscriptionRepository();

        SubscriptionService service =
                new SubscriptionService(repository);

        Subscription subscription = new Subscription(
                "SUB101",
                "Pranav",
                "Premium",
                LocalDate.now(),
                1,
                15
        );

        repository.save(subscription);

        // Test 1: Existing subscription
        try {
            Subscription result =
                    service.getSubscriptionById("SUB101");

            System.out.println("Subscription Found!");
            System.out.println("Customer: "
                    + result.getCustomerName());

        } catch (SubscriptionNotFoundException e) {
            System.out.println(e.getMessage());
        }

        // Test 2: Missing subscription
        try {
            service.getSubscriptionById("SUB999");

        } catch (SubscriptionNotFoundException e) {
            System.out.println("\nException Handled!");
            System.out.println(e.getMessage());
        }
    }
}
