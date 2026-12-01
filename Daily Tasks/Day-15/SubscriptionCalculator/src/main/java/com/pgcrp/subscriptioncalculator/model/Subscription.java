
package com.pgcrp.subscriptioncalculator.model;

import java.time.LocalDate;

public class Subscription {

    private String subscriptionId;
    private String customerName;
    private String planName;
    private LocalDate startDate;
    private int durationMonths;
    private int gracePeriodDays;

    public Subscription(String subscriptionId, String customerName,
                        String planName, LocalDate startDate,
                        int durationMonths, int gracePeriodDays) {
        this.subscriptionId = subscriptionId;
        this.customerName = customerName;
        this.planName = planName;
        this.startDate = startDate;
        this.durationMonths = durationMonths;
        this.gracePeriodDays = gracePeriodDays;
    }

    public String getSubscriptionId() {
        return subscriptionId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPlanName() {
        return planName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public int getGracePeriodDays() {
        return gracePeriodDays;
    }
}
