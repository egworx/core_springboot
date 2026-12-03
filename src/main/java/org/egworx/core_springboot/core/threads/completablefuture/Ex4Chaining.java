package org.egworx.core_springboot.core.threads.completablefuture;

import java.util.concurrent.CompletableFuture;

/*Chaining with thenApply, thenAccept, thenRun*/
public class Ex4Chaining {
	public static void main(String[] args) {
        CompletableFuture.supplyAsync(() -> "Data")
                .thenApply(data -> data + " processed")
                .thenAccept(System.out::println)
                .thenRun(() -> System.out.println("Pipeline finished!"));
    }
}