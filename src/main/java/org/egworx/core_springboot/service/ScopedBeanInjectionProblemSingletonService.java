package org.egworx.core_springboot.service;

import org.egworx.core_springboot.component.ScopedBeanInjectionProblemPrototype;
//import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

/**
 * The scoped bean injection problem (most commonly known as the Prototype-into-Singleton problem) 
 * occurs when a bean with a shorter lifecycle (like a prototype, request, or session scope) is 
 * directly injected into a bean with a longer lifecycle (like a singleton). Because the singleton 
 * bean is only initialized once during application startup, Spring resolves and injects its 
 * dependencies exactly once. Consequently, the singleton holds onto that single instance forever, 
 * completely defeating the purpose of the prototype scope.
 */

@Service
public class ScopedBeanInjectionProblemSingletonService {
	/**
	 * SOLUTION 2 - Use ObjectProvider<T> (Explicit & Clear):
	 * ObjectProvider is a Spring-specific interface designed exactly for this scenario. Instead of 
	 * injecting the bean directly, you inject the provider wrapper. Calling .getObject() lazily 
	 * fetches a brand-new instance from the application context every single time.
	 */
	//private final ObjectProvider<ScopedBeanInjectionProblemPrototype> sbippProvider;
	
	//public ScopedBeanInjectionProblemSingletonService(ObjectProvider<ScopedBeanInjectionProblemPrototype> sbipp) {
	//	this.sbippProvider = sbipp;
	//}
	
	// WITHOUT SOLUTION
	private final ScopedBeanInjectionProblemPrototype sbipp;
	
	public ScopedBeanInjectionProblemSingletonService(ScopedBeanInjectionProblemPrototype sbipp) {
		this.sbipp = sbipp;
	}
	
	public String getTimeStamp() {
		// SOLUTION 2
		//ScopedBeanInjectionProblemPrototype freshSbipp = sbippProvider.getObject();
		//return freshSbipp.getTimeStamp();
		
		// WITHOUT SOLUTION
		return sbipp.getTimeStamp();
	}
}
