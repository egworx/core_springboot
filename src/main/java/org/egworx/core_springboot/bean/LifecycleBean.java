package org.egworx.core_springboot.bean;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class LifecycleBean implements BeanNameAware, BeanFactoryAware, ApplicationContextAware, InitializingBean, DisposableBean {
	private String dependency;
	
	// Stage 1: Instantiation
	public LifecycleBean() {
		System.out.println("1. [Instantiation] Constructor called");
	}
	
	// Stage 2: Populate Properties / Dependency Injection
	@Autowired
	public void setDependency(String dependency) {
		this.dependency = dependency;
		System.out.println("2. [Dependency Injection] Setter called with: " + dependency);
	}
	
	// Stage 3: Aware Interfaces
	@Override
	public void setBeanName(String name) {
		System.out.println("3a. [Aware] BeanNameAware -> Bean name is: " + name);
	}
	
	@Override
	public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
		System.out.println("3b. [Aware] BeanFactoryAware -> BeanFactory injected");
	}
	
	@Override
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		System.out.println("3c. [Aware] ApplicationContextAware -> ApplicationContext injected");
	}
	
	// Stage 5: @PostConstruct Initialization
	@PostConstruct
	public void postConstructInit() {
		System.out.println("5. [Initialization] @PostConstruct method called");
	}
	
	// Stage 6: InitializingBean Interface
	@Override
	public void afterPropertiesSet() {
		System.out.println("6. [Initialization] InitializingBean.afterPropertiesSet() called");
	}
	
	// Stage 7: Custom init-method (registered via @Bean)
	public void customInit() {
		System.out.println("7. [Initialization] Custom initMethod called");
	}
	
	// Stage 8: Ready for Use
	public void executeBusinessLogic() {
		System.out.println("8. [Ready] Bean is active and executing business logic!");
	}
	
	// Stage 9a: @PreDestroy Destruction
	@PreDestroy
	public void preDestroyCleanup() {
		System.out.println("9a. [Destruction] @PreDestroy method called");
	}
	
	// Stage 9b: DisposableBean Interface
	@Override
	public void destroy() {
		System.out.println("9b. [Destruction] DisposableBean.destroy() called");
	}
	
	// Stage 9c: Custom destroy-method (registered via @Bean)
	public void customDestroy() {
		System.out.println("9c. [Destruction] Custom destroyMethod called");
	}
}
