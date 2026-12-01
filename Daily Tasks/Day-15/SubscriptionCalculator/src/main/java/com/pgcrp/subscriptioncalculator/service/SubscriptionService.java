
package com.pgcrp.subscriptioncalculator.service;

import com.pgcrp.subscriptioncalculator.model.Subscription;
import com.pgcrp.subscriptioncalculator.repository.SubscriptionRepository;
import com.pgcrp.subscriptioncalculator.exception.SubscriptionNotFoundException;

public class SubscriptionService {

    private final SubscriptionRepository repository;

    public SubscriptionService(SubscriptionRepository repository) {
        this.repository = repository;
    }

    public Subscription getSubscriptionById(String subscriptionId) {

        return repository.findById(subscriptionId)
                .orElseThrow(() ->
                        new SubscriptionNotFoundException(
                                "Subscription not found with ID: "
                                        + subscriptionId
                        )
                );
    }
}
