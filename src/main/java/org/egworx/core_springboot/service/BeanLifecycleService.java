package org.egworx.core_springboot.service;

import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Service
public class BeanLifecycleService {
	public BeanLifecycleService() {
        System.out.println("[BeanLifecycleService] 1. Constructor: Bean is being instantiated.");
    }

    @PostConstruct
    public void init() {
        System.out.println("[BeanLifecycleService] 2. @PostConstruct: Dependencies injected, initialization logic runs here.");
    }
    
    public void customInit() {
        System.out.println("[BeanLifecycleService] 3. CUSTOMINIT: customInit() called initMethod.");
    }

    public void performServiceTask() {
        System.out.println("[BeanLifecycleService] 4. Executing business logic method.");
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("[BeanLifecycleService] 5. @PreDestroy: Bean is about to be destroyed (context closing).");
    }
    
    public void customDestroy() {
        System.out.println("[BeanLifecycleService] 6. CUSTOMDESTROY: customDestroy() called (destroyMethod)");
    }
}
