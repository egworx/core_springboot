package org.egworx.core_springboot.core.threads.completablefuture;

import java.util.concurrent.CompletableFuture;

public class Ex7Exceptionally {
	public static void main(String[] args) throws Exception {
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            if (true) throw new RuntimeException("Something went wrong!");
            return "OK";
        }).exceptionally(ex -> "Recovered from: " + ex.getMessage());

        System.out.println(future.get()); // Recovered from: Something went wrong!
    }
}