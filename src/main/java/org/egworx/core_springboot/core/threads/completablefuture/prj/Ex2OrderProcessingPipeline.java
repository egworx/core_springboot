package org.egworx.core_springboot.core.threads.completablefuture.prj;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Ex2OrderProcessingPipeline {
	// Thread pools explicitly managed for predictable I/O execution
    private static final ExecutorService rawPool = Executors.newFixedThreadPool(10);
    private static final Executor asyncExecutor = new Ex2ContextAwareExecutor(rawPool);
    
	public static void main(String[] args) {
		// Setup initial thread local state
        Ex2UserRequestContext.set("REQ-CTX-" + UUID.randomUUID());
        System.out.println("[" + Thread.currentThread().getName() + "] Initial Context: " + Ex2UserRequestContext.get());

        Ex2Order myOrder = new Ex2Order("ORD-9921", "USR-442", 250.50);

        // Run the async workflow engine
        CompletableFuture<Void> pipeline = runWorkflowPipeline(myOrder);
        
        // Block main thread until pipeline finishes to show console logs
        pipeline.join(); 
        rawPool.shutdown();
	}
	
	public static CompletableFuture<Void> runWorkflowPipeline(Ex2Order order) {
        // === [supplyAsync] ===
        // Initiates a pipeline that yields a result asynchronously
        CompletableFuture<Ex2Order> orderFetchStage = CompletableFuture.supplyAsync(() -> {
            logWithContext("Fetching order configuration from DB...");
            return order;
        }, asyncExecutor);

        // === [runAsync] ===
        // Runs a side-effect background task that returns no value
        CompletableFuture<Void> analyticsStage = CompletableFuture.runAsync(() -> {
            logWithContext("Emitting raw request event to analytics engine...");
        }, asyncExecutor);

        // === [thenApply] ===
        // Synchronously transforms data from previous stage when it finishes
        CompletableFuture<Ex2Order> discountedOrderStage = orderFetchStage.thenApply(ord -> {
            logWithContext("Applying promotional loyalty discounts...");
            return new Ex2Order(ord.orderId(), ord.userId(), ord.amount() * 0.90);
        });

        // === [thenCompose] ===
        // Dynamically chains a dependent task that returns *another* CompletableFuture (flatMap)
        CompletableFuture<Ex2PaymentStatus> paymentStage = discountedOrderStage.thenCompose(ord -> {
            logWithContext("Executing async third-party payment gateway transaction...");
            return triggerAsyncPayment(ord);
        });
        
        // === [thenCombine] ===
        // Merges two completely independent execution stages together using a BiFunction
        CompletableFuture<Ex2InventoryStatus> inventoryCheckStage = CompletableFuture.supplyAsync(() -> {
            logWithContext("Checking inventory allocations in parallel...");
            return new Ex2InventoryStatus(order.orderId(), true);
        }, asyncExecutor);

        CompletableFuture<String> operationalClearanceStage = paymentStage.thenCombine(inventoryCheckStage, (pay, inv) -> {
            logWithContext("Combining payment and inventory verification states...");
            if (pay.success() && inv.itemsReserved()) {
                return "READY_FOR_SHIPPING";
            }
            throw new IllegalStateException("Payment failed or out of stock items.");
        });

        // === [thenAccept] ===
        // Consumes the result of the previous stage; yields no output data (Void)
        CompletableFuture<Void> notificationStage = operationalClearanceStage.thenAccept(status -> {
            logWithContext("Sending confirmation email/SMS. Order clear status: " + status);
        });

        // === [thenRun] ===
        // Executes a pure callback Runnable completely oblivious to previous outcomes or values
        CompletableFuture<Void> pipelineCleanupStage = notificationStage.thenRun(() -> {
            logWithContext("Clearing local hardware resources allocated to order orchestration.");
        });

        // === [allOf] ===
        // Spawns multiple parallel processes and waits for ALL of them to complete
        CompletableFuture<String> trackingA = CompletableFuture.supplyAsync(() -> fetchTrackingProvider("FedEx"), asyncExecutor);
        CompletableFuture<String> trackingB = CompletableFuture.supplyAsync(() -> fetchTrackingProvider("UPS"), asyncExecutor);
        CompletableFuture<String> trackingC = CompletableFuture.supplyAsync(() -> fetchTrackingProvider("DHL"), asyncExecutor);

        CompletableFuture<Void> allTrackingGathered = CompletableFuture.allOf(trackingA, trackingB, trackingC)
                .thenAccept(unused -> {
                    logWithContext("All shipping tracking metrics collected successfully: " + 
                            List.of(trackingA.join(), trackingB.join(), trackingC.join()));
                });

        // === [anyOf] ===
        // Completes as soon as the FASTEST task finishes (useful for redundant microservices)
        CompletableFuture<?> fastestResponseStage = CompletableFuture.anyOf(trackingA, trackingB, trackingC)
                .thenAccept(fastest -> logWithContext("Fastest carrier response arrived: " + fastest));

        // === [whenComplete] ===
        // A 'finally' block callback that observes both the value and any exception without altering results
        return CompletableFuture.allOf(pipelineCleanupStage, allTrackingGathered, fastestResponseStage)
                .whenComplete((result, exception) -> {
                    if (exception != null) {
                        logWithContext("Pipeline finished with FAILURE: " + exception.getMessage());
                    } else {
                        logWithContext("All pipeline execution blocks finished clean successfully!");
                    }
                });
    }

    // --- Helper Simulation Hooks ---

    private static CompletableFuture<Ex2PaymentStatus> triggerAsyncPayment(Ex2Order ord) {
        return CompletableFuture.supplyAsync(() -> {
            logWithContext("Processing payment for amount: $" + ord.amount());
            return new Ex2PaymentStatus(ord.orderId(), true, "TXN-" + UUID.randomUUID().toString().substring(0,8));
        }, asyncExecutor);
    }

    private static String fetchTrackingProvider(String providerName) {
        try { 
            // Mock varied response delays
            Thread.sleep((long) (Math.random() * 1000)); 
        } catch (InterruptedException ignored) {}
        logWithContext("Retrieved route data from provider: " + providerName);
        return providerName + "-Active";
    }

    private static void logWithContext(String message) {
        System.out.printf("[%s] [Ctx: %s] %s%n", 
                Thread.currentThread().getName(), 
                Ex2UserRequestContext.get(), 
                message);
    }
}