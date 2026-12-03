package org.egworx.core_springboot.core.threads.executorservice.prj;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class Ex1Tasks {
	public static void main(String[] args) {
		ExecutorService executorService = Executors.newFixedThreadPool(2);
		
		// Submitting a Runnable task
	    Future<?> future1 = executorService.submit(() -> {
	        System.out.println("Runnable task executed by " + Thread.currentThread().getName());
	    });
	    
	    // Submitting a Callable task
	    Future<String> future2 = executorService.submit(() -> {
	        System.out.println("Callable task executed by " + Thread.currentThread().getName());
	        return "Result from Callable task";
	    });
	    
	    try {
	        // Getting the result of the Callable task
	        String result = future2.get();
	        System.out.println(result);
	    } catch (InterruptedException | ExecutionException e) {
	        e.printStackTrace();
	    }
	
	    executorService.shutdown();
	    try {
	        if (!executorService.awaitTermination(60, TimeUnit.SECONDS)) {
	            executorService.shutdownNow();
	        }
	    } catch (InterruptedException e) {
	        executorService.shutdownNow();
	    }
	}
}