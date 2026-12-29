*************************************************************************
*              core_springboot in Eclipse 2026-12 (4.42.0)              *
*                            JDK: jdk-26.0.1                            *
*************************************************************************
A skeleton Spring Boot project used as a testbed that showcases various Core Spring Boot concepts as well as common 
caveats, pitfalls, and their solutions. It is always in progress.

=========
STRUCTURE
=========
- jdk-26.0.1
- Spring Boot 4.1.0
- Swagger UI 3.2.1
- JUnit Jupiter 6.0.3
- Hibernate/JPA 7.4.1
- Git 2.30.1
- PostgreSQL 18.6
- MySQL 5.7.26
- Kafka 4.2.1
- Spring Security 7.1.0


=========================
KEY CONCEPTS DEMONSTRATED
=========================

SPRING BOOT EXCEPTION HANDLING:
-------------------------------
It is demonstrated with the following files:
01. /core_springboot/src/main/java/org/egworx/core_springboot/exception/GlobalExceptionHandler.java:
    This is the global exception handler class for this project (annotated with @RestControllerAdvice). It also extends 
    ResponseEntityExceptionHandler - which is optional - which provides the capability to intercept standard web exceptions 
    in addition to your own custom exceptions. If you just create a standard @RestControllerAdvice class without extending 
    ResponseEntityExceptionHandler, your custom handlers will only catch the  specific exceptions you explicitly declare 
    (e.g., @ExceptionHandler(CoreItemNotFoundException.class)).

02. /core_springboot/src/main/java/org/egworx/core_springboot/exception/CoreItemNotFoundException.java:
    An example custom exception used in this project and handled in the global exception handler.

03. /core_springboot/src/main/java/org/egworx/core_springboot/exception/FileReadException.java:
    An example custom exception used in this project and handled in the global exception handler.

04. /core_springboot/src/main/java/org/egworx/core_springboot/exception/InsufficientFundsException.java:
    An example custom exception used in this project and handled in the global exception handler.

05. /core_springboot/src/main/java/org/egworx/core_springboot/exception/dto/ErrorResponse.java:
    The DTO used by the global excption handler to display the error information.
    
One Crucial Trap to Avoid:
When overriding the methods in ResponseEntityExceptionHandler, do not add the @ExceptionHandler annotation to your overridden 
method. The base class ResponseEntityExceptionHandler already declares the annotation on its internal wrapper methods. Adding 
it again to your overridden method will cause a startup collision error in your Spring context. That's why this annotation is 
commented out in GlobalExceptionHandler: the application wouldn't start up.


SPRING BOOT PROPERTIES:
-----------------------
It is demonstrated with the following files:
01. /core_springboot/src/main/java/org/egworx/core_springboot/config/ConfigurationPropertiesRecordConfig.java:
    Demonstrates using a record to store a group of properties located in the application.yml properties file 
    (the @ConfigurationProperties approach).

02. /core_springboot/src/main/java/org/egworx/core_springboot/config/PropertiesByValueConfig.java:
    Demonstrates injecting individual properties into variables (the @Value approach).

03. /core_springboot/src/main/java/org/egworx/core_springboot/controller/SpringFeatureController.java:
    This where you can test the @ConfigurationProperties approach with the /config endpoint and the @Value approach with the 
    /properties endpoint.

04. /core_springboot/src/main/java/org/egworx/core_springboot/CoreSpringbootApplication.java:
    This is where the @ConfigurationPropertiesScan annotation is activated for the @ConfigurationProperties approach.


SPRING BOOT VALIDATION:
-----------------------
It is demonstrated with the following files:
01. /core_springboot/pom.xml:
    This is where the spring-boot-starter-validation starter dependency is included.

02. /core_springboot/src/main/java/org/egworx/core_springboot/validation/OnCreate.java:
    This is the marker interface for the validation group during creation operations.

03. /core_springboot/src/main/java/org/egworx/core_springboot/validation/OnUpdate.java:
    This is the marker interface for the validation group during updating operations.

04. /core_springboot/src/main/java/org/egworx/core_springboot/controller/CoreController.java:
    Demonstrates the use of @Validated and the OnCreate and OnUpdate validation groups.

05. /core_springboot/src/main/java/org/egworx/core_springboot/controller/FeatureController.java:
    Demonstrates the use of @Validated.

06. /core_springboot/src/main/java/org/egworx/core_springboot/controller/SpringFeatureController.java:
    Demonstrates the use of @Validated.

07. /core_springboot/src/main/java/org/egworx/core_springboot/dto/request/CoreRequestDto.java:
    Demonstrates the use of @Valid and @Validated and the OnCreate and OnUpdate validation groups, including nested validation 
    of objects, collections, and maps.

08. /core_springboot/src/main/java/org/egworx/core_springboot/dto/CoreDto.java:
    Demonstrates the use of @Valid and @Validated and the OnCreate and OnUpdate validation groups, including nested validation 
    of objects, collections, and maps.


SPRING SECURITY:
----------------
It is demonstrated with the following files:
01. /core_springboot/pom.xml:
    This is where the spring-boot-starter-security, spring-boot-starter-security-test, and 
    spring-boot-starter-oauth2-resource-server starter dependencies are included.

02. /core_springboot/src/main/java/org/egworx/core_springboot/security/config/SecurityConfig.java:
    This is the main @Configuration class where:
    - Specific authorization rules is granted to specific endpoints in the securityFilterChain bean.
    - Users and roles are created in the userDetailsService bean.
    - The authentication method is defined in the securityFilterChain bean, which is either:
      - HTTP Basic authentication (which is currently deactivated) or 
      - built-in JWT validation (which is activated by using the oauth2ResourceServer).
    - Various other beans are defined (such as jwtEncoder, jwtDecoder, authenticationManager, passwordEncoder, and 
      jwtAuthenticationConverter).

03. /core_springboot/src/main/java/org/egworx/core_springboot/controller/AuthController.java:
    This is where login and token creation take place.


WEB CONFIGURATION:
------------------
It is demonstrated with the following files:
01. /core_springboot/src/main/java/org/egworx/core_springboot/config/WebConfig.java:
    This is where various web configuration settings take place to customize Spring Boot's default Spring MVC setup. 
    Because it uses Java default methods, you only need to override the specific configurations your application requires. 
    In our project, I only set the path pattern matching (i.e. endpoint paths) to be case insensitive.


SPRING BOOT ASYNCHRONOUS EXECUTION:
-----------------------------------
It is demonstrated with the following files:
01. /core_springboot/src/main/java/org/egworx/core_springboot/config/AsyncConfig.java:
    This is where Spring's asynchronous capabilities are activated by adding the @EnableAsync annotation and a custom 
    ThreadPoolTaskExecutor is set up to prevent application resource exhaustion. It is best to configure a dedicated executor 
    because by default, Spring uses a basic SimpleAsyncTaskExecutor which doesn't reuse threads efficiently.

02. /core_springboot/src/main/java/org/egworx/core_springboot/controller/CoreController.java:
    The endpoint /operation/file tests this for reading a large 1.6MB and displaying it in the browser.


SPRING BOOT CUSTOM BEAN:
------------------------
It is demonstrated with the following files:
01. /core_springboot/src/main/java/org/egworx/core_springboot/config/CustomBeanConfig.java:
    This is where the beans are defined.

02. /core_springboot/src/main/java/org/egworx/core_springboot/component/NotificationManager.java:
    This is a @Component that simulates the time it takes to send a notification.

03. /core_springboot/src/main/java/org/egworx/core_springboot/controller/SpringFeatureController.java:
    This is where the custom bean is tested through the /message endpoint.


THE SCOPED BEAN INJECTION PROBLEM:
----------------------------------
The scoped bean injection problem (most commonly known as the Prototype-into-Singleton problem) occurs when a bean with a 
shorter lifecycle (like a prototype, request, or session scope) is directly injected into a bean with a longer lifecycle 
(like a singleton). Because the singleton bean is only initialized once during application startup, Spring resolves and 
injects its dependencies exactly once. Consequently, the singleton holds onto that single instance forever, completely 
defeating the purpose of the prototype scope. There are 2 solutions to this problem:
01. Use Scoped Proxies (Recommended & Cleanest):
    By adding proxyMode = ScopedProxyMode.TARGET_CLASS to the @Scope definition in the prototype, Spring injects a lazy 
    CGLIB proxy instead of the actual bean instance. When the singleton calls a method on this proxy, the proxy intercepts 
    the call and fetches a brand-new instance from the application context dynamically. The 
    ScopedBeanInjectionProblemSingletonService class doesn't need to change at all—standard @Autowired will now yield a 
    new timestamp on every execution.

02. Use ObjectProvider<T> (Explicit & Clear):
    ObjectProvider is a Spring-specific interface designed exactly for this scenario. Instead of injecting the bean 
    directly, you inject the provider wrapper. Calling .getObject() lazily fetches a brand-new instance from the application 
    context every single time.


It is demonstrated with the following files:
01. /core_springboot/src/main/java/org/egworx/core_springboot/component/ScopedBeanInjectionProblemPrototype.java:
    This is where the prototype is created.

02. /core_springboot/src/main/java/org/egworx/core_springboot/service/ScopedBeanInjectionProblemSingletonService.java:
    This is the singleton where the prototype is injected.

03. /core_springboot/src/main/java/org/egworx/core_springboot/controller/SpringFeatureController.java:
    The /test/sbip endpoint tests this.

In our example, the endpoint /test/sbip will return a timestamp where without any of the aforementioned solutions, it will 
always be the same. After applying one of the solutions, the returned timestamp is always different.


THE BEAN LIFECYCLE:
-------------------
It demonstrates the 9 phases of a bean lifecycle:

[1. Load Definitions] ──> [2. Instantiate] ──> [3. Populate Dependencies]
                                                        │
┌───────────────────────────────────────────────────────┘
▼
[4. Aware Callbacks] ──> [5. BPP Before Init] ──> [6. Initialization Callbacks]
                                                        │
┌───────────────────────────────────────────────────────┘
▼
[7. BPP After Init]  ──> [8. BEAN READY TO USE] ──> [9. Destruction Callbacks]


It is demonstrated with the following files:
01. /core_springboot/src/main/java/org/egworx/core_springboot/bean/LifecycleBean.java:
    This bean implements the standard Spring lifecycle interfaces and annotations to log each stage as it executes.
    (Note: Use jakarta.annotation.* for Spring Boot 3+).
    
02. /core_springboot/src/main/java/org/egworx/core_springboot/component/LifecycleBeanPostProcessor.java:
    BeanPostProcessor intercepts every bean in the container before and after its initialization callbacks (Stages 
    4 and 7.5).
    
03. In the main method (/core_springboot/src/main/java/org/egworx/core_springboot/CoreSpringbootApplication.java),
    explicitly get the ConfigurableApplicationContext and close it after all operations are complete (context.close()).


