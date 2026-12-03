Best Practices
When writing concurrent code in modern Java (Java 21+), traditional multi-threading practices like 
manually creating new Thread() or heavily pooling platform threads are outdated. Modern Java transforms 
how we think about scale, especially with the introduction of Virtual Threads (Project Loom).

1. Leverage Virtual Threads for I/O-Bound Tasks
-----------------------------------------------
Historically, threads were expensive OS-level wrappers. In modern Java, Virtual Threads are lightweight, 
user-mode threads managed by the JVM rather than the OS.
- Best Practice: If your application spends time waiting for databases, HTTP APIs, or file systems, use 
  virtual threads. You can run millions of them concurrently without running out of memory.
- Avoid: Do not pool virtual threads. They are cheap to create and throw away.

// Modern Way: A new virtual thread per task
try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
    executor.submit(() -> {
        // Fetch data from a remote API
        return fetchData();
    });
} // Automatically shuts down and awaits termination (AutoCloseable)

2. Use Structured Concurrency
-----------------------------
In older versions of Java, if a background thread threw an exception, the parent thread might never know, 
causing silent leaks or dangling tasks. Structured Concurrency treats groups of related tasks running in 
different threads as a single unit of work.
- Best Practice: Use StructuredTaskScope to cleanly orchestrate split-join patterns. If one subtask fails, 
  the others are automatically canceled.

try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
    Subtask<String> userTask = scope.fork(() -> fetchUser());
    Subtask<Integer> orderTask = scope.fork(() -> fetchOrders());

    scope.join();           // Join both subtasks
    scope.throwIfFailed();  // Propagate errors instantly

    // Safely use the results
    var response = new UserProfile(userTask.get(), orderTask.get());
}

3. Embrace try-with-resources for Thread Management
---------------------------------------------------
ExecutorService implements AutoCloseable. You no longer need messy boilerplate code in a finally block to shut 
down thread pools gracefully.
- Best Practice: Wrap your executors in try-with-resources. The program will block at the closing bracket until 
  all submitted tasks are fully completed.

// Traditional platform thread pool, but modern management
try (ExecutorService executor = Executors.newFixedThreadPool(8)) {
    executor.submit(() -> System.out.println("Processing modern task"));
} // The pool implicitly shuts down here safely

4. Prefer Immutable State and Thread-Safe Collections
-----------------------------------------------------
Data corruption happens when multiple threads try to modify the same variable concurrently. Instead of relying 
on manual synchronized blocks (which can block virtual threads at the OS level), build around thread-safe 
primitives.
- Use Records: Modern Java record types are immutable by design and eliminate race conditions.
- Use Concurrent Collections: Keep your data in classes from java.util.concurrent, such as ConcurrentHashMap or 
  CopyOnWriteArrayList.
- Use Atomically Scoped Types: Use AtomicInteger, AtomicReference, or LongAdder for shared counters instead of 
  standard primitives paired with volatile.

Core Comparison: Legacy vs Modern Threading
-------------------------------------------
Area         | The Old Way (Avoid ❌)                            | The Modern Way (Prefer ✅)
================================================================================================================
Creation     | new Thread(runnable).start()                       | Thread.ofVirtual().start(runnable)
Management   | Manual tracking or custom pooling                  | ExecutorService inside try-with-resources
I/O Scaling  | Fixed ThreadPoolExecutor (risks thread exhaustion) | Executors.newVirtualThreadPerTaskExecutor()
Coordination | Low-level wait() and notify() primitives           | Structured Concurrency (StructuredTaskScope)