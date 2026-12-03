package org.egworx.core_springboot.core.threads;

import java.util.concurrent.CompletableFuture;

/*CompletableFuture is part of the java.util.concurrent package and provides a powerful way to handle asynchronous 
computations. It allows you to build complex asynchronous pipelines with ease. In this example, CompletableFuture.runAsync 
is used to run an asynchronous task. thenRun adds a callback to be executed once the initial task completes. The join 
method is called to ensure the main thread waits for the asynchronous task to complete before exiting.*/
public class Ex2CompletableFuture {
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