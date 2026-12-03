package org.egworx.core_springboot.core.threads.executorservice;

public class Ex5ScheduledTask implements Runnable {
	private final String name;

    public

    Ex5ScheduledTask(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        System.out.println("Task " + name + " is being executed by " + Thread.currentThread().getName());
    }
}