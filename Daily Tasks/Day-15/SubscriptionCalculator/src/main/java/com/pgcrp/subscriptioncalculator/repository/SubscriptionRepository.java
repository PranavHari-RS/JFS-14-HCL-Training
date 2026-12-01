
package com.pgcrp.subscriptioncalculator.repository;

import com.pgcrp.subscriptioncalculator.model.Subscription;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class SubscriptionRepository {

    private final Map<String, Subscription> subscriptions =
            new HashMap<>();

    public void save(Subscription subscription) {

        subscriptions.put(
                subscription.getSubscriptionId(),
                subscription
        );
    }

    public Optional<Subscription> findById(String subscriptionId) {

        return Optional.ofNullable(
                subscriptions.get(subscriptionId)
        );
    }
}
