package org.egworx.core_springboot;

import org.egworx.core_springboot.bean.LifecycleBean;
//import org.egworx.core_springboot.component.BeanLifecycleComponent;
//import org.egworx.core_springboot.service.BeanLifecycleService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@ConfigurationPropertiesScan
public class CoreSpringbootApplication {
	@Bean
    public String sampleDependency() {
        return "Injected Service Data";
    }

    @Bean(initMethod = "customInit", destroyMethod = "customDestroy")
    public LifecycleBean lifecycleBean() {
        return new LifecycleBean();
    }
    
	public static void main(String[] args) {
		SpringApplication.run(CoreSpringbootApplication.class, args);
		
		// TEST BEAN LIFECYCLE (README-BEANLIFECYCLE.txt)
		//ConfigurableApplicationContext context = SpringApplication.run(CoreSpringbootApplication.class, args);
		
		//LifecycleBean bean = context.getBean(LifecycleBean.class);
        //bean.executeBusinessLogic();
        
        // Explicitly closing the context triggers Stage 9 destruction callbacks
        //context.close();
	}
}