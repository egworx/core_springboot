A classic real-life example of using CompletableFuture is building an E-Commerce Order Processing Pipeline. 
When a user places an order, your system needs to perform multiple tasks. Doing these tasks sequentially slows 
down the user experience. By using CompletableFuture, you can run tasks like fetching user details and checking 
payment status in parallel, chain subsequent tasks like updating inventory, and cleanly handle any failures.

The Scenario:
1. Fetch Customer & Order Data (Async Task 1)
2. Process Payment via External API (Async Task 2)
3. Combine results: If payment succeeds, Update Inventory & Send Email (Chained Tasks)
4. Error Handling: If payment or fetching fails, trigger a fallback action.

Key Methods Breakdown
---------------------

Method                          | What it does in this example
==============================================================
supplyAsync(Supplier, Executor) | Starts an asynchronous task that returns a value (fetching data or processing 
								| payment) using a custom thread pool.
thenCombineAsync(...)           | Waits for both independent tasks (order fetch and payment) to finish, then merges 
								| their results together.
thenApplyAsync(...)             | Takes the result of the previous step, transforms it, and passes it forward (e.g., 
								| converting order data into an inventory update request).
thenAcceptAsync(...)            | Consumes the final result to perform a side effect without returning anything (e.g., 
								| sending the final email).
exceptionally(...)              | Acts like a catch block. If payment fails or a network timeout occurs at any point 
								| in the chain, it cleanly intercepts the error.

Why use this over traditional threads?
--------------------------------------
Without CompletableFuture, you would have to manually manage join() states, write messy callback interfaces, or block 
the main thread waiting for paymentTask.get(). CompletableFuture allows you to write readable, declarative code that 
flows from one asynchronous stage to the next.