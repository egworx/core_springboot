package org.egworx.core_springboot.core.threads.executorservice;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Ex5ScheduledExecutorService {
	public static void main(String[] args) {
		ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(2);

        scheduledExecutorService.schedule(new Ex5ScheduledTask("Task 1"), 5, TimeUnit.SECONDS);
        scheduledExecutorService.schedule(new Ex5ScheduledTask("Task 2"), 10, TimeUnit.SECONDS);

        scheduledExecutorService.shutdown();
	}
}