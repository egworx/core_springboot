package org.egworx.core_springboot.core.threads.virtual;

//import java.util.concurrent.StructuredTaskScope;

public class Ex1OrderProcessingApp {
	// 1. Declare the Scoped Values as static final fields
    //private static final ScopedValue<String> REQUEST_ID = ScopedValue.newInstance();
    //private static final ScopedValue<String> CURRENT_USER = ScopedValue.newInstance();

    public static void main(String[] args) {
        // Simulate an incoming web request
        //String incomingRequestId = "REQ-99482-XYZ";
        //String incomingUser = "alice_wonder";

        // 2. Bind the scoped values to the execution block
        //ScopedValue.where(REQUEST_ID, incomingRequestId)
        //           .where(CURRENT_USER, incomingUser)
        //           .run(() -> handleOrderRequest());
    }

    /*private static void handleOrderRequest() {
        // Access scoped values directly anywhere down the call stack
        log("Starting order processing for user: " + CURRENT_USER.get());

        // Use structured concurrency with virtual threads
        try (var scope = StructuredTaskScope.open()) {
            // Child tasks automatically inherit the ScopedValues safely (zero-copy)
            var userProfileTask = scope.fork(() -> fetchUserProfile());
            var inventoryTask   = scope.fork(() -> checkInventory());

            scope.join(); // Wait for subtasks

            log("Order completed. Results: [" + userProfileTask.get() + ", " + inventoryTask.get() + "]");
        } catch (Exception e) {
            log("Error processing order: " + e.getMessage());
        }
    }*/

    /*private static String fetchUserProfile() {
        // Automatically has access to REQUEST_ID and CURRENT_USER
        log("Fetching profile in virtual thread...");
        return "Profile(alice_wonder)";
    }*/

    /*private static String checkInventory() {
        log("Checking inventory in virtual thread...");
        return "Inventory(OK)";
    }*/

    /*private static void log(String message) {
        // Centralized logging pulling context implicitly
        System.out.printf("[%s] [User: %s] %s%n",
                REQUEST_ID.orElse("NO-REQ"),
                CURRENT_USER.orElse("ANONYMOUS"),
                message);
    }*/
}
