package org.egworx.core_springboot.core.threads.completablefuture;

import java.util.concurrent.CompletableFuture;

public class Ex6AllOf {
	public static void main(String[] args) throws Exception {
        CompletableFuture<String> f1 = CompletableFuture.supplyAsync(() -> "Task1");
        CompletableFuture<String> f2 = CompletableFuture.supplyAsync(() -> "Task2");
        CompletableFuture<String> f3 = CompletableFuture.supplyAsync(() -> "Task3");

        CompletableFuture<Void> all = CompletableFuture.allOf(f1, f2, f3);
        all.join();

        System.out.println(f1.get() + ", " + f2.get() + ", " + f3.get());
    }
}