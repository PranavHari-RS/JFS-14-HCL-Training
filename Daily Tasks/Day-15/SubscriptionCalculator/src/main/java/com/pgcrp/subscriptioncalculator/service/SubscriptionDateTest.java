
package com.pgcrp.subscriptioncalculator.service;

import com.pgcrp.subscriptioncalculator.model.Subscription;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.ZoneId;

public class SubscriptionDateTest {

    public static void main(String[] args) {

        SubscriptionDateService service =
                new SubscriptionDateService();

        Subscription subscription = new Subscription(
                "SUB101",
                "Pranav",
                "Premium",
                LocalDate.now(),
                1,
                15
        );

        System.out.println("===== SUBSCRIPTION DETAILS =====");

        System.out.println("Customer: "
                + subscription.getCustomerName());

        System.out.println("Plan: "
                + subscription.getPlanName());

        System.out.println("Start Date: "
                + subscription.getStartDate());

        System.out.println("Expiry Date: "
                + service.calculateExpiryDate(subscription));

        System.out.println("Days Remaining: "
                + service.calculateDaysRemaining(subscription));

        System.out.println("Grace Period Ends: "
                + service.calculateGracePeriodEndDate(subscription));

        System.out.println("Within Grace Period: "
                + service.isWithinGracePeriod(subscription));

        System.out.println("\n===== TIME ZONE CONVERSION =====");

        ZonedDateTime istTime = ZonedDateTime.of(
                2026, 12, 1,
                10, 0, 0, 0,
                ZoneId.of("Asia/Kolkata")
        );

        ZonedDateTime utcTime =
                service.convertISTtoUTC(istTime);

        System.out.println("IST: " + istTime);
        System.out.println("UTC: " + utcTime);

        System.out.println("Back to IST: "
                + service.convertUTCtoIST(utcTime));
    }
}
