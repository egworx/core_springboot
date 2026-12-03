package org.egworx.core_springboot.core.threads.completablefuture;

import java.util.concurrent.CompletableFuture;

public class Ex8Handle {
	public static void main(String[] args) throws Exception {
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            if (true) throw new RuntimeException("Error occurred!");
            return "Success";
        }).handle((result, ex) -> {
            if (ex != null) return "Fallback value";
            return result;
        });

        System.out.println(future.get()); // Fallback value
    }
}