package org.egworx.core_springboot.component;

import java.time.LocalDateTime;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
//import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

/**
 * The scoped bean injection problem (most commonly known as the Prototype-into-Singleton problem) 
 * occurs when a bean with a shorter lifecycle (like a prototype, request, or session scope) is 
 * directly injected into a bean with a longer lifecycle (like a singleton). Because the singleton 
 * bean is only initialized once during application startup, Spring resolves and injects its 
 * dependencies exactly once. Consequently, the singleton holds onto that single instance forever, 
 * completely defeating the purpose of the prototype scope.
 */

@Component
/**
 * SOLUTION 1 - Use Scoped Proxies (Recommended & Cleanest):
 * By adding proxyMode = ScopedProxyMode.TARGET_CLASS to the @Scope definition, Spring injects a 
 * lazy CGLIB proxy instead of the actual bean instance. When the singleton calls a method on this 
 * proxy, the proxy intercepts the call and fetches a brand-new instance from the application 
 * context dynamically.
 */
@Scope(value = ConfigurableBeanFactory.SCOPE_PROTOTYPE/*, proxyMode = ScopedProxyMode.TARGET_CLASS*/)
public class ScopedBeanInjectionProblemPrototype {
	private final String timeStamp = this.hashCode() + "=" + LocalDateTime.now().toString();
	
	public String getTimeStamp() {
		return timeStamp;
	}
}