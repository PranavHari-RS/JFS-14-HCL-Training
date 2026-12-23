
package com.pgcrp.publicgrievancecomplaintredressalportal.service;

import com.pgcrp.publicgrievancecomplaintredressalportal.model.FieldWorker;

import java.util.List;
import java.util.Optional;
//import java.util.stream.Collectors;
import java.util.concurrent.CompletableFuture;
import org.springframework.stereotype.Component;

@Component
public class WorkerAvailabilityService {

    public List<FieldWorker> findAvailableWorkers(
            List<FieldWorker> workers) {

        // Create an asynchronous task for each worker
        List<CompletableFuture<Optional<FieldWorker>>> futures =
                workers.stream()
                        .map(worker ->
                                CompletableFuture.supplyAsync(() -> {

                                    if (worker == null) {
                                        throw new IllegalArgumentException(
                                                "Invalid field worker"
                                        );
                                    }

                                    return worker.isAvailable()
                                            && worker.getActiveComplaintCount() < 5
                                            ? Optional.of(worker)
                                            : Optional.<FieldWorker>empty();

                                }).exceptionally(ex -> {

                                    System.out.println(
                                            "Availability check failed: "
                                                    + ex.getMessage()
                                    );

                                    return Optional.<FieldWorker>empty();

                                })
                        )
                        .toList();

        // Wait until all availability checks are completed
        CompletableFuture<Void> allChecks =
                CompletableFuture.allOf(
                        futures.toArray(new CompletableFuture[0])
                );

        // Collect the available workers
        return allChecks.thenApply(result ->
                futures.stream()
                        .map(CompletableFuture::join)
                        .flatMap(Optional::stream)
                        .toList()
        ).join();
    }
}
