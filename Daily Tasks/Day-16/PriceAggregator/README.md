## Performance Comparison

The Price Aggregator was implemented using three different Java concurrency approaches to compare their execution times.

| Approach | Execution Time | Description |
|---|---:|---|
| Sequential Execution | 4.52 seconds | Fetches prices one after another |
| ExecutorService + Callable | 2.019 seconds | Fetches prices concurrently using a thread pool |
| CompletableFuture | 2.017 seconds | Fetches prices asynchronously using allOf() |

### Key Observations

- Sequential execution takes longer because each supplier is processed one after another.
- ExecutorService improves performance by executing supplier tasks concurrently.
- CompletableFuture provides asynchronous execution and handles supplier failures using exceptionally().
- Concurrent execution significantly reduces the overall fetching time compared to sequential execution.

### Exception Handling

Supplier B was intentionally configured to fail. The failure was handled using `exceptionally()`, allowing the application to continue and return a fallback message:

`Supplier B : Price unavailable`

### Conclusion

The experiment demonstrates how Java concurrency features improve the performance of applications involving multiple slow external services.