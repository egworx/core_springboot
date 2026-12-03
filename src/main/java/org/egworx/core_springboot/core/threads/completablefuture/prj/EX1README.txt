By default, Java's CompletableFuture runs asynchronous tasks inside the global 
ForkJoinPool.commonPool(). However, for production applications, it is a best practice 
to pass a custom ExecutorService into CompletableFuture to prevent resource starvation 
and gain better control over thread management.

Key Variations:
thenApply vs thenApplyAsync.
When using a custom executor, pay attention to the chaining methods you select:
1. thenApply(fn): Executes the transformation function using whatever thread finished 
   the previous stage (or the calling main thread if the stage was already complete).
2. thenApplyAsync(fn, executor): Guarantees that the transformation function is forced 
   out of the current thread context and explicitly scheduled as a new task back inside 
   your custom pool.

Advantages over traditional Future:
Using ExecutorService directly with executor.submit() returns a standard Future. Combining 
it with CompletableFuture yields major improvements:
1. Non-blocking Execution: Traditional Future.get() blocks the main thread until data 
   returns. CompletableFuture uses thenAccept and functional callbacks to handle values
   reactively without halting performance.
2. Pipeline Chaining: You can easily link multiple dependencies sequentially (thenCompose) 
   or wait for multiple tasks to finish together (CompletableFuture.allOf).