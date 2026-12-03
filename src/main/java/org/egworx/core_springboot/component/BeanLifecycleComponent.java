package org.egworx.core_springboot.component;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class BeanLifecycleComponent implements InitializingBean, DisposableBean, CommandLineRunner {
	// ==========================================
    // 1. BEAN INITIALIZATION PHASE
    // ==========================================

    public BeanLifecycleComponent() {
        System.out.println("[BeanLifecycleComponent] 1. CONSTRUCTOR: Bean instance created.");
    }

    @PostConstruct
    public void postConstruct() {
        System.out.println("[BeanLifecycleComponent] 2. @POSTCONSTRUCT: Dependencies injected. Safe to run lightweight setup.");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("[BeanLifecycleComponent] 3. INITIALIZINGBEAN: Programmatic init alternative after properties are bound.");
    }
    
    public void customInit() {
        System.out.println("[BeanLifecycleComponent] 4. CUSTOMINIT: customInit() called initMethod.");
    }

    // ==========================================
    // 2. APPLICATION RUNNING PHASE
    // ==========================================

    @Override
    public void run(String... args) throws Exception {
        System.out.println("[BeanLifecycleComponent] 4. COMMANDLINERUNNER: Application context is ready. Executing startup arguments.");
    }

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() {
        System.out.println("[BeanLifecycleComponent] 5. APPLICATIONREADYEVENT: App is fully live, ports bound, ready for HTTP traffic.");
    }
    
    public void performComponentTask() {
    	System.out.println("[BeanLifecycleComponent] 6. PERFORMCOMPONENTTASK: Performing a task.");
    }

    // ==========================================
    // 3. APPLICATION SHUTDOWN PHASE
    // ==========================================

    @PreDestroy
    public void preDestroy() {
        System.out.println("[BeanLifecycleComponent] 6. @PREDESTROY: Application is shutting down. Releasing temporary resources.");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("[BeanLifecycleComponent] 7. DISPOSABLEBEAN: Programmatic destroy alternative invoked by the container.");
    }

    @EventListener(ContextClosedEvent.class)
    public void onContextClosed() {
        System.out.println("[BeanLifecycleComponent] 8. CONTEXTCLOSEDEVENT: ApplicationContext closed. Embedded server stopped.");
    }
    
    public void customDestroy() {
        System.out.println("[BeanLifecycleComponent] 9. CUSTOMDESTROY: customDestroy() called (destroyMethod)");
    }
}
