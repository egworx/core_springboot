package org.egworx.core_springboot.core.threads.executorservice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Ex1ExecutorService {
	public static void main(String[] args) {
		// Creating a fixed thread pool with 2 threads
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        // Submit tasks to the executor service
        executorService.submit(() -> System.out.println("Task 1 executed by " + Thread.currentThread().getName()));
        executorService.submit(() -> System.out.println("Task 2 executed by " + Thread.currentThread().getName()));
        executorService.submit(() -> System.out.println("Task 3 executed by " + Thread.currentThread().getName()));

        // Shutdown the executor service
        executorService.shutdown();
	}
}