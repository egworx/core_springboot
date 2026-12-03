package org.egworx.core_springboot.config;

import java.util.concurrent.Executor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@Configuration
@EnableAsync
public class AsyncConfig {
	@Bean("taskExecutor")
	public Executor taskExecutor() {
		ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
		
		executor.setCorePoolSize(3);	// Minimum number of threads to keep alive
		executor.setMaxPoolSize(10);	// Maximum threads allowed
		executor.setQueueCapacity(100);	// Queue size before creating new threads
		executor.setThreadNamePrefix("TaskAsync-");
		executor.initialize();
		
		return executor;
	}
}
