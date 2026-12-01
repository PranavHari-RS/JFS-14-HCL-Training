
package com.pgcrp.subscriptioncalculator.service;

import com.pgcrp.subscriptioncalculator.model.Subscription;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;

public class SubscriptionDateService {

    // 1. Calculate subscription expiry date
    public LocalDate calculateExpiryDate(Subscription subscription) {

        return subscription.getStartDate()
                .plusMonths(subscription.getDurationMonths());
    }

    // 2. Calculate remaining days
    public long calculateDaysRemaining(Subscription subscription) {

        LocalDate expiryDate = calculateExpiryDate(subscription);

        return ChronoUnit.DAYS.between(
                LocalDate.now(), expiryDate
        );
    }

    // 3. Calculate grace period end date
    public LocalDate calculateGracePeriodEndDate(
            Subscription subscription) {

        return calculateExpiryDate(subscription)
                .plusDays(subscription.getGracePeriodDays());
    }

    // 4. Check whether subscription is within grace period
    public boolean isWithinGracePeriod(Subscription subscription) {

        LocalDate today = LocalDate.now();

        LocalDate expiryDate = calculateExpiryDate(subscription);

        LocalDate graceEndDate =
                calculateGracePeriodEndDate(subscription);

        return today.isAfter(expiryDate)
                && !today.isAfter(graceEndDate);
    }

    // 5. Convert IST to UTC
    public ZonedDateTime convertISTtoUTC(ZonedDateTime istTime) {

        return istTime.withZoneSameInstant(ZoneId.of("UTC"));
    }

    // 6. Convert UTC to IST
    public ZonedDateTime convertUTCtoIST(ZonedDateTime utcTime) {

        return utcTime.withZoneSameInstant(
                ZoneId.of("Asia/Kolkata")
        );
    }
}
