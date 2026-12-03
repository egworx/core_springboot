package org.egworx.core_springboot.core.threads.executorservice.prj;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Ex2OrderProcessingApp {
	public static void main(String[] args) {
        // 1. Create a fixed thread pool with 3 threads (one for each task)
        ExecutorService executor = Executors.newFixedThreadPool(3);

        System.out.println("--- Starting Order Processing ---");
        long startTime = System.currentTimeMillis();

        // 2. Define the parallel tasks using Callable (so they can return results)
        Callable<Boolean> checkInventoryTask = () -> {
            System.out.println("[Thread: " + Thread.currentThread().getName() + "] Checking & updating inventory...");
            Thread.sleep(1200); // Simulating database network latency
            return true; 
        };

        Callable<String> processPaymentTask = () -> {
            System.out.println("[Thread: " + Thread.currentThread().getName() + "] Processing gateway payment...");
            Thread.sleep(2000); // Simulating external payment API call
            return "PAYMENT_SUCCESS_TXN_9921";
        };

        Callable<Boolean> sendEmailTask = () -> {
            System.out.println("[Thread: " + Thread.currentThread().getName() + "] Sending confirmation email...");
            Thread.sleep(800); // Simulating SMTP mail server delay
            return true;
        };

        try {
            // 3. Submit tasks to the executor pool to run asynchronously
            Future<Boolean> inventoryResult = executor.submit(checkInventoryTask);
            Future<String> paymentResult = executor.submit(processPaymentTask);
            Future<Boolean> emailResult = executor.submit(sendEmailTask);

            // 4. Retrieve results using future.get() 
            // Note: .get() blocks until that specific task finishes, but they are all running in parallel!
            boolean inventoryUpdated = inventoryResult.get();
            String paymentTransactionId = paymentResult.get();
            boolean emailSent = emailResult.get();

            // 5. Evaluate the combined results
            if (inventoryUpdated && paymentTransactionId != null) {
                System.out.println("\nOrder placement successful!");
                System.out.println("Transaction ID: " + paymentTransactionId);
                System.out.println("Notification status: " + (emailSent ? "Sent" : "Failed"));
            }

        } catch (InterruptedException | ExecutionException e) {
            System.err.println("Order processing failed: " + e.getMessage());
        } finally {
            // 6. Crucial step: Clean up and shut down the executor service safely
            executor.shutdown();
        }

        long endTime = System.currentTimeMillis();
        System.out.println("\nTotal time taken: " + (endTime - startTime) + " ms");
    }
}
