A complete, production-ready E-Commerce Order Processing Pipeline designed to demonstrate all requested 
CompletableFuture APIs along with a robust solution for dealing with ThreadLocal in asynchronous environments.

The ThreadLocal Asynchronous Gotcha
-----------------------------------
Standard ThreadLocal variables do not propagate across asynchronous execution boundaries because CompletableFuture 
runs tasks on separate pool threads (ForkJoinPool or custom executors). To fix this cleanly without boilerplate, 
we implement a custom ContextAwareExecutor that automatically captures the source thread's data and injects it 
into the worker thread.

Method       | Submits   | Access to     | Returns      | Core Use-Case
             | New Task? | Prior Result? | Data?        |
=======================================================================================================================================
supplyAsync  | Yes       | No            | Yes (T)      | Launching an initial database query or api fetch asynchronously.
runAsync     | Yes       | No            | No (Void)    | Triggering Fire-and-forget background operations like logging.
thenApply    | No        | Yes           | Yes (U)      | Transforming an object (e.g., parsing JSON strings into Models).
thenCompose	 | No        | Yes           | Yes (U)      | Chaining sequential, dependent calls where step B calls another async method.
thenCombine	 | No        | Yes (Both)    | Yes (V)      | Unifying two parallel tasks running independently (e.g., Payment + Inventory).
thenAccept	 | No        | Yes           | No (Void)    | Consuming results to trigger side effects at the end of a chain.
thenRun      | No        | No            | No (Void)    | Triggering a generic final step callback (e.g., resource cleanups).
allOf        | No        | Indirectly    | No (Void)    | Orchestrating multi-batch tasks when all must finish before advancing.
anyOf	     | No        | Indirectly    | Yes (Object) | Routing to mirror servers or backup nodes, acting on the fastest response.
whenComplete | No	Yes	No (Void)	Non-blocking execution cleanup or metric recording handling success/failure.