package org.egworx.core_springboot.core.threads.completablefuture;

import java.util.concurrent.CompletableFuture;

public class Ex1CompletableFuture {
	public static void main(String[] args) {
        CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
            System.out.println("Async task is running in: " + Thread.currentThread().getName());
        });

        future.thenRun(() -> {
            System.out.println("Callback is running in: " + Thread.currentThread().getName());
        });

        System.out.println("Main thread is running in: " + Thread.currentThread().getName());

        // Ensuring the main thread waits for the async task to complete
        future.join();
    }
}