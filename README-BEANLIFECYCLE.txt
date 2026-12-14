The Bean Lifecycle Example

It is demonstrated with the following files:
01. /core_springboot/src/main/java/org/egworx/core_springboot/bean/LifecycleBean.java:
    This bean implements the standard Spring lifecycle interfaces and annotations to log each stage as it executes.
    (Note: Use jakarta.annotation.* for Spring Boot 3+).
    
02. /core_springboot/src/main/java/org/egworx/core_springboot/component/LifecycleBeanPostProcessor.java:
    BeanPostProcessor intercepts every bean in the container before and after its initialization callbacks (Stages 
    4 and 7.5).
    
03. In the main method (/core_springboot/src/main/java/org/egworx/core_springboot/CoreSpringbootApplication.java),
    explicitly get the ConfigurableApplicationContext and close it after all operations are complete (context.close()).