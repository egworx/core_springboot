package org.egworx.core_springboot;

//import org.egworx.core_springboot.component.BeanLifecycleComponent;
//import org.egworx.core_springboot.service.BeanLifecycleService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
//import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
@ConfigurationPropertiesScan
public class CoreSpringbootApplication {
	public static void main(String[] args) {
		SpringApplication.run(CoreSpringbootApplication.class, args);
		
		// TEST BEAN LIFECYCLE
		//ConfigurableApplicationContext context = SpringApplication.run(CoreSpringbootApplication.class, args);
		
		// BeanLifecycleComponent beanLifecycleComponent = context.getBean(BeanLifecycleComponent.class);
		// beanLifecycleComponent.performComponentTask();
		
		// BeanLifecycleService beanLifecycleService = context.getBean(BeanLifecycleService.class);
		// beanLifecycleService.performServiceTask();
		
		// context.close();
	}
}