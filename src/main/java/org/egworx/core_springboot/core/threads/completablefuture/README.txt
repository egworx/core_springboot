The java.util.concurrent.CompletableFuture class is a core component of Java's asynchronous programming framework. It 
implements both the Future and CompletionStage interfaces, offering roughly 80 public methods to initiate, chain, 
combine, and handle exceptions in asynchronous tasks.

Real-Life Use Cases for CompletableFuture
-----------------------------------------
CompletableFuture shines when building non-blocking, event-driven pipelines or when you need to call multiple slow external APIs 
concurrently and merge their responses.
1. E-Commerce / Dashboard Data Aggregation (Fan-Out / Fan-In)
   - Scenario: When a user opens an order details page, the backend needs to fetch:
      - User profile data from Service A
      - Order history from Service B
      - Shipping tracking info from Service C
   - Why CompletableFuture: You kick off all three calls asynchronously using supplyAsync(), combine them using .thenCombine() 
     or CompletableFuture.allOf(), and return the unified response to the client. Instead of waiting A + B + C sequentially 
     (e.g., 200ms + 150ms + 300ms = 650ms), it takes roughly \(\max(200, 150, 300) = 300\text{ms}\) total.
2. Chaining Dependent Asynchronous Steps
   - Scenario: Processing a payment requires: 1. Authenticate Token -> 2. Charge Credit Card -> 3. Save Order to DB -> 4. Send Receipt.
   - Why CompletableFuture: You can fluently chain steps without blocking threads:
     authFuture
        .thenCompose(user -> chargeCard(user))
        .thenApply(receipt -> saveOrder(receipt))
        .thenAccept(order -> sendEmail(order));
3. Resilient Fallbacks and Exception Recovery
   - Scenario: Fetching product pricing from a primary microservice that occasionally times out.
   - Why CompletableFuture: You can attach .exceptionally() or .handle() to fall back to a cached price or a default static 
     value gracefully without crashing the downstream pipeline.

ExecutorService vs. CompletableFuture: Core Difference
------------------------------------------------------
- ExecutorService is a low-level or mid-level thread pool and task execution framework. You hand it Runnable 
  or Callable tasks, and it manages worker threads, queues, and thread reuse.
- CompletableFuture is a higher-level asynchronous programming model built on top of Future (and often backed 
  by an ExecutorService). It allows non-blocking task chaining, combining multiple results, and functional error 
  handling without blocking your main thread on .get().

Methods
-------
Most processing methods offer three variants:
1. Synchronous (e.g., thenApply): Runs on the thread that completed the previous stage (or the calling thread).
2. Asynchronous using common pool (e.g., thenApplyAsync): Runs on the global ForkJoinPool.commonPool().
3. Asynchronous using custom executor (e.g., thenApplyAsync(fn, executor)): Runs on a provided thread pool.

1. Initiating Asynchronous Tasks
These static methods start a new background task.
Method                   | Accepts     | Returns                 | Description
===========================================================================================================================
supplyAsync(Supplier<U>) | Supplier<U> | CompletableFuture<U>    | Runs a task asynchronously that returns a value.
runAsync(Runnable)       | Runnable    | CompletableFuture<Void> | Runs a task asynchronously that does not return a value.
completedFuture(U value) | Value       | CompletableFuture<U>    | Returns a pre-completed future with the given value.

2. Chaining and Transforming Tasks (Pipelines)
Use these methods to attach callbacks that trigger automatically once a future completes.
Method                | Callback Type                   | Input to Callback         | Output Future           | Purpose
=============================================================================================================================================================================
thenApply(Function)   | Function<T, U>                  | Result of previous stage  | CompletableFuture<U>    | Transforms the result value.
thenAccept(Consumer)  | Consumer<T>                     | Result of previous stage  | CompletableFuture<Void> | Consumes the result (side-effects only).
thenRun(Runnable)     | Runnable                        | None                      | CompletableFuture<Void> | Runs a task after completion, completely ignoring the result.
thenCompose(Function) | Function<T, CompletionStage<U>> | Result of previous stage  | CompletableFuture<U>    | Flattens nested futures (similar to flatMap).

3. Combining Multiple Futures
These methods coordinate parallel, independent operations.
Method                            | Triggers When...            | Purpose / Returns
================================================================================================================================================
thenCombine(other, BiFunction)    | Both futures complete       | Combines the results of two independent futures using a merging function.
thenAcceptBoth(other, BiConsumer) | Both futures complete       | Consumes results from both futures without returning a value.
runAfterBoth(other, Runnable)     | Both futures complete       | Runs a runnable once both operations finish.
applyToEither(other, Function)    | Either of the two completes | Transforms the result of whoever finishes first.
acceptEither(other, Consumer)     | Either of the two completes | Consumes the result of whoever finishes first.
runAfterEither(other, Runnable)   | Either of the two completes | Runs a runnable as soon as one operation finishes.
allOf(futures...)                 | All given futures complete  | Returns a CompletableFuture<Void>. Used to wait for an entire batch to finish.
anyOf(futures...)                 | Any given future completes  | Returns a CompletableFuture<Object> containing the result of the fastest task.

4. Exception Handling
Methods designed to catch, recover, or intercept pipeline errors.
1. exceptionally(Function<Throwable, T>): Acts like a catch block. Catches an exception and supplies a fallback value of type T.
2. handle(BiFunction<T, Throwable, U>): Acts like a finally block that returns a value. It receives both the success result and the error object; one of them will be null.
3. whenComplete(BiConsumer<T, Throwable>): Used for purely executing a side-effect (e.g., logging) upon completion or failure without changing the final output result.

5. Fetching Results & Manual Completion
Methods used to resolve the values out of a future container.
1. get(): Blocks until the task is done. Throws checked exceptions (InterruptedException, ExecutionException).
2. join(): Blocks until done (like get) but throws unchecked CompletionException. Highly preferred in functional streams.
3. getNow(T valueIfIncomplete): Immediate check. Returns the result if finished, or the provided default value if the future is still running.
4. complete(T value): Manually transitions an incomplete future into a finished state with the provided value.
5. completeWithException(Throwable): Manually forces an incomplete future to fail with a designated exception.
6. cancel(boolean mayInterruptIfRunning): Cancels the execution of the task.

6. Timeouts (Java 9+)
1. orTimeout(long timeout, TimeUnit unit): Exceptionally completes the future with a TimeoutException if it doesn't wrap up within the time window.
2. completeOnTimeout(T value, long timeout, TimeUnit unit): Seamlessly completes the future using a fallback default value if the timeout limit hits.

CompletableFuture With & Without ExecutorService
------------------------------------------------
When you use CompletableFuture in Java, you can choose to pass a custom ExecutorService as an argument or let it run without one.
The primary difference lies in the underlying thread pool responsible for executing your asynchronous tasks.

The Direct Comparison
Feature              | CompletableFuture Without ExecutorService       | CompletableFuture With ExecutorService
================================================================================================================================================================
Default Thread Pool  | Uses the system-wide ForkJoinPool.commonPool(). | Uses your explicitly provided thread pool (e.g., ThreadPoolExecutor).
Pool Size            | Dynamic, but defaults to Runtime.getRuntime()   | Fully configurable (fixed, cached, scheduled, etc.).
                     | .availableProcessors() - 1.                     |
Best For...          | CPU-bound tasks (e.g., data transformation,     | I/O-bound tasks (e.g., API calls, database operations, file transfers).
                     | mathematical computations, sorting).            |
Thread Isolation     | Shared pool. Heavy tasks can starve other       | Isolated pool. Your tasks run in a dedicated sandbox without impacting other processes.
                     | background system processes.                    |
Lifecycle Management | Managed automatically by the JVM.               | You must call executor.shutdown() to release resources.

1. Without an ExecutorService (Default Pool)
When you omit the executor parameter, Java defaults to the common ForkJoinPool.

// Runs on ForkJoinPool.commonPool()
CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
    return "Data processed";
});

How it works: The commonPool is designed for compute-heavy work that finishes quickly without blocking.
The Danger: If you execute a blocking I/O operation (like a slow HTTP request) inside this pool, you block one of its few threads. If all common pool threads get blocked, every other part of your application relying on default CompletableFuture or parallel streams will completely stall.

2. With an ExecutorService (Custom Pool)
When you pass a custom thread pool, CompletableFuture forwards the asynchronous task directly to your managed executor.

// Define a dedicated thread pool for I/O operations
ExecutorService ioExecutor = Executors.newFixedThreadPool(10);

// Explicitly pass the executor to supplyAsync
CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
    return dbClient.fetchData(); 
}, ioExecutor); // <--- Passed here

How it works: You have full control over the queue limits, thread count, and naming conventions.
The Advantage: If your database or API calls slow down, they will only saturate the ioExecutor pool, leaving the rest of the application responsive and healthy.

💡 Key Design Rules to Remember
Don't forget the chaining stages: When chaining tasks using operations like thenApply() or thenAccept(), they generally run on the thread that completed the previous stage. If you use the async variants like thenApplyAsync(fn, executor), you should explicitly pass your custom executor to those stages as well to prevent them from slipping back into the default ForkJoinPool.
Virtual Threads (Java 21+): If you are on Java 21 or newer, you can pass a Virtual Thread executor (Executors.newVirtualThreadPerTaskExecutor()) to your CompletableFuture. This gives you the best of both worlds: non-blocking API syntax with lightweight threads perfectly optimized for blocking I/O operations.
