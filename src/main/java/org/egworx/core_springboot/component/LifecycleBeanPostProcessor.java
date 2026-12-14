package org.egworx.core_springboot.component;

import org.egworx.core_springboot.bean.LifecycleBean;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

@Component
public class LifecycleBeanPostProcessor implements BeanPostProcessor {
    // Stage 4: Pre-Initialization
    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
        if (bean instanceof LifecycleBean) {
            System.out.println("4. [BeanPostProcessor] postProcessBeforeInitialization called");
        }
        return bean;
    }

    // Stage 7.5: Post-Initialization (e.g., where AOP proxies are wrapped)
    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        if (bean instanceof LifecycleBean) {
            System.out.println("7.5. [BeanPostProcessor] postProcessAfterInitialization called");
        }
        return bean;
    }
}