A great real-life use case for ExecutorService is an E-commerce Order Processing System.When a customer places
an order, the application needs to perform several independent tasks:

1. Deduct inventory from the database.
2. Process the payment via a third-party gateway (like Stripe).
3. Send a confirmation email to the customer.

Instead of running these tasks sequentially—which would make the customer wait a long time—you can use an 
ExecutorService with Callable and Future to run them concurrently and gather the results.

Why this is powerful
--------------------
If you executed these tasks one after another (sequentially), the customer would have to wait 
1200ms + 2000ms + 800ms = 4000ms (4 seconds). Because ExecutorService executes them in parallel, the total time 
will roughly equal the duration of the longest running single task. When you run this code, you will see it 
completes in just over 2000ms, cutting the execution time in half. 

Core Lifecycle Methods Used
---------------------------
- Executors.newFixedThreadPool(n): Allocates a reusable pool of n worker threads.
- executor.submit(Callable): Hands the task off to the thread pool queue and immediately returns a placeholder Future object.
- future.get(): Halts execution on the main thread until the worker thread provides the return value.
- executor.shutdown(): Initiates an orderly shutdown where existing tasks finish, but no new tasks are accepted.