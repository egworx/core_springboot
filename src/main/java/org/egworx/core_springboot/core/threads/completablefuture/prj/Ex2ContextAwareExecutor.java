package org.egworx.core_springboot.core.threads.completablefuture.prj;

import java.util.concurrent.Executor;

public class Ex2ContextAwareExecutor implements Executor {
	private final Executor delegate;

    public Ex2ContextAwareExecutor(Executor delegate) {
        this.delegate = delegate;
    }

    @Override
    public void execute(Runnable command) {
        // Capture context from the initiating thread
        String capturedContext = Ex2UserRequestContext.get(); 
        
        delegate.execute(() -> {
            try {
                // Inject context into the worker thread
                Ex2UserRequestContext.set(capturedContext); 
                command.run();
            } finally {
                // Always clean up ThreadLocal to prevent memory leaks in thread pools
                Ex2UserRequestContext.clear(); 
            }
        });
    }
}
