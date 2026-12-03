package org.egworx.core_springboot.core.threads.completablefuture.prj;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Ex3OrderProcessingApp {
	public static void main(String[] args) {
        // 1. Create a custom thread pool for our async operations
        ExecutorService executor = Executors.newFixedThreadPool(4);

        System.out.println("[Main] Starting order processing for Order #9876...");

        // 2. Task 1: Fetch order and customer details asynchronously
        CompletableFuture<String> fetchOrderTask = CompletableFuture.supplyAsync(() -> {
            simulateDelay(1000); // Simulate database read
            System.out.println("[Thread: " + Thread.currentThread().getName() + "] Order data fetched.");
            return "Order_#9876_Items:Laptop,Mouse";
        }, executor);

        // 3. Task 2: Process payment via external gateway asynchronously
        CompletableFuture<Boolean> processPaymentTask = CompletableFuture.supplyAsync(() -> {
            simulateDelay(1500); // Simulate network call to Stripe/PayPal
            System.out.println("[Thread: " + Thread.currentThread().getName() + "] Payment processed successfully.");
            return true; 
        }, executor);

        // 4. Combine both tasks when they are both done
        CompletableFuture<String> orderSummaryTask = fetchOrderTask.thenCombineAsync(processPaymentTask, (orderData, paymentSuccess) -> {
            if (!paymentSuccess) {
                throw new RuntimeException("Payment failed!");
            }
            System.out.println("[Thread: " + Thread.currentThread().getName() + "] Combining order and payment data.");
            return orderData + " | Status: PAID";
        }, executor);

        // 5. Chain dependent actions (Update inventory and notify user)
        CompletableFuture<Void> finalPipeline = orderSummaryTask
            .thenApplyAsync(summary -> {
                System.out.println("[Thread: " + Thread.currentThread().getName() + "] Updating inventory for: " + summary);
                return summary;
            }, executor)
            .thenAcceptAsync(summary -> {
                System.out.println("[Thread: " + Thread.currentThread().getName() + "] Email Confirmation Sent! Summary: " + summary);
            }, executor)
            // 6. Exception handling: Catches errors from any step above
            .exceptionally(ex -> {
                System.err.println("[Thread: " + Thread.currentThread().getName() + "] ERROR: Could not process order. Reason: " + ex.getMessage());
                return null;
            });

        // Block main thread briefly just to allow async tasks to finish printing
        finalPipeline.join(); 
        
        System.out.println("[Main] Order pipeline finished execution.");
        executor.shutdown();
    }

    private static void simulateDelay(int milliseconds) {
        try {
            TimeUnit.MILLISECONDS.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}