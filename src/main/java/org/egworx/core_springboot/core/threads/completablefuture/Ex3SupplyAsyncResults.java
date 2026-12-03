package org.egworx.core_springboot.core.threads.completablefuture;

import java.util.concurrent.CompletableFuture;

/*Returning Results with supplyAsync*/
public class Ex3SupplyAsyncResults {
	public static void main(String[] args) throws Exception {
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) { }
            return "Hello from " + Thread.currentThread().getName();
        });

        System.out.println(future.get()); // blocks until result is available
    }
}