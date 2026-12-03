Real-Life Use Cases for ExecutorService
---------------------------------------
ExecutorService is ideal when you have a batch of independent tasks or background jobs that need to be run
concurrently using a controlled number of threads.
1. Bulk Email / Notification Dispatching
   - Scenario: An app needs to send monthly promotional emails or push notifications to 50,000 users.
   - Why ExecutorService: Instead of spawning 50,000 raw threads (which crashes the JVM) or sending them one 
     by one sequentially (taking hours), you submit tasks to a newFixedThreadPool(16) so 16 workers churn 
     through the queue in parallel.
2. Background Log Processing or Cleanup Jobs
   - Scenario: An application periodically sweeps the database for expired sessions, archives old audit logs, 
     or resizes uploaded profile pictures.
   - Why ExecutorService: Using a ScheduledExecutorService (a subtype of ExecutorService) or a fixed thread 
     pool lets you run these maintenance routines off the main request-response web threads.
3. Isolating CPU-Intensive Workloads
   - Scenario: A web server receives HTTP requests, and a few endpoints trigger heavy mathematical modeling, 
     PDF generation, or image rendering.
   - Why ExecutorService: You route these heavy Callable jobs to a dedicated ExecutorService pool so they 
     don't starve your incoming web-layer request threads of CPU time.

ExecutorService vs. CompletableFuture: Core Difference
------------------------------------------------------
- ExecutorService is a low-level or mid-level thread pool and task execution framework. You hand it Runnable 
  or Callable tasks, and it manages worker threads, queues, and thread reuse.
- CompletableFuture is a higher-level asynchronous programming model built on top of Future (and often backed 
  by an ExecutorService). It allows non-blocking task chaining, combining multiple results, and functional error 
  handling without blocking your main thread on .get().
     