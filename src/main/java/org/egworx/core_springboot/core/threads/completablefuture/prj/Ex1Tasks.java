package org.egworx.core_springboot.core.threads.completablefuture.prj;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Ex1Tasks {
	public static void main(String[] args) {
		// 1. Create a custom ExecutorService (Thread Pool)
        ExecutorService executor = Executors.newFixedThreadPool(3);

        System.out.println("[" + Thread.currentThread().getName() + "] Submitting task...");

        // 2. Supply a task to CompletableFuture using the custom executor
        CompletableFuture<String> futurePipeline = CompletableFuture.supplyAsync(() -> {
            System.out.println("[" + Thread.currentThread().getName() + "] Fetching data...");
            simulateDelay(1500); // Simulate network or DB delay
            return "Raw Data Payload";
        }, executor)
        
        // 3. Chain dependent non-blocking steps using the same executor context
        .thenApplyAsync(rawData -> {
            System.out.println("[" + Thread.currentThread().getName() + "] Transforming data...");
            return rawData + " -> Processed Successfully";
        }, executor)
        
        // 4. Exception handling fallback
        .exceptionally(throwable -> {
            System.out.println("An error occurred: " + throwable.getMessage());
            return "Fallback Data";
        });

        // 5. Consume the final result asynchronously when it completes
        futurePipeline.thenAccept(finalResult -> {
            System.out.println("[" + Thread.currentThread().getName() + "] Result: " + finalResult);
        });

        // Keep main thread alive briefly to let async operations finish, then clean up pool
        simulateDelay(3000);
        
        // 6. Gracefully shut down the executor service to prevent memory leaks
        shutdownExecutor(executor);
	}
	
	private static void simulateDelay(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void shutdownExecutor(ExecutorService executor) {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
        }
    }
}