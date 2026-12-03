package org.egworx.core_springboot.core.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*The ExecutorService is a higher-level replacement for working with threads directly. It provides a way to manage 
a pool of threads and run tasks asynchronously. In this example, an ExecutorService is used to manage a fixed pool 
of threads. Tasks are submitted to the executor, which handles their execution.*/
public class Ex6ExecutorService {
	public static void main(String[] args) {
		ExecutorService executor = Executors.newFixedThreadPool(2);

        executor.submit(() -> {
            System.out.println("Async task 1 is running in: " + Thread.currentThread().getName());
        });

        executor.submit(() -> {
            System.out.println("Async task 2 is running in: " + Thread.currentThread().getName());
        });

        executor.shutdown();
        System.out.println("Main thread is running in: " + Thread.currentThread().getName());
	}
}