package org.egworx.core_springboot.config;

import org.egworx.core_springboot.service.BeanLifecycleService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanLifecycleConfig {
    @Bean(initMethod = "customInit", destroyMethod = "customDestroy")
    public BeanLifecycleService beanLifecycleService() {
        return new BeanLifecycleService();
    }
}
