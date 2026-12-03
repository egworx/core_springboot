package org.egworx.core_springboot.core.threads.executorservice;

import java.util.concurrent.Callable;

public class Ex4CallableTask implements Callable<String> {
	private final String name;

    public Ex4CallableTask(String name) {
        this.name = name;
    }

    @Override
    public String call() throws Exception {
        System.out.println("Task " + name + " is being executed by " + Thread.currentThread().getName());
        Thread.sleep(2000); // Simulate long-running task
        
        return "Result of " + name;
    }
}
