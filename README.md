<div align="center">

# core_springboot in Eclipse 2026-12 (4.42.0)

**A skeleton Spring Boot project used as a testbed that showcases various Core Spring Boot concepts as well as common caveats, pitfalls, and their solutions. It is always in progress.**

</div>

### 📖 TABLE OF CONTENTS

- [About the Project](#-about-the-project)
    - [Key Features](#-key-features)
    - [Built With](#-built-with)
- [Key Concepts Demonstrated](#-key-concepts-demonstrated)
    - [Spring Boot Exception Handling](#-spring-boot-exception-handling)
    - [Spring Boot Properties](#-spring-boot-properties)
    - [Spring Boot Validation](#-spring-boot-validation)
    - [Spring Security](#-spring-security)
    - [Web Configuration](#-web-configuration)
    - [Spring Boot Asynchronous Execution](#-spring-boot-asynchronous-execution)
    - [Spring Boot Custom Bean](#-spring-boot-custom-bean)
    - [The Scoped Bean Injection Problem](#-the-scoped-bean-injection-problem)
    - [The Bean Lifecycle](#-the-bean-lifecycle)
    - [Using RestClient To Consume Secured And Unsecured Endpoints](#-using-restclient-to-consume-secured-and-unsecured-endpoints)
    - [Spring Data JPA](#-spring-data-jpa)
    - [Integrating Kafka](#-integrating-kafka)
- [API Reference](#-api-reference)
- [License](#-license)

### 💡 ABOUT THE PROJECT
A skeleton Spring Boot project used as a testbed that showcases various Core Spring Boot concepts as well as common caveats, pitfalls, and their solutions. It is always in progress.

#### ✨ Key Features
- **01:** jdk-26.0.1
- **02:** Spring Boot 4.1.0
- **03:** Swagger UI 3.2.1
- **04:** JUnit Jupiter 6.0.3
- **05:** Spring Data JPA 7.4.1
- **06:** Git 2.30.1
- **07:** PostgreSQL 18.6
- **08:** MySQL 5.7.26
- **09:** Kafka 4.2.1
- **10:** Spring Security 7.1.0

#### 🛠 Built With
* [jdk-26.0.1](https://www.oracle.com/java/technologies/javase/jdk26-archive-downloads.html)
* [Maven](https://maven.apache.org/download.cgi)

---

### 🚀 KEY CONCEPTS DEMONSTRATED

#### 🛠 Spring Boot Exception Handling
It is demonstrated with the following files:
* **/core_springboot/src/main/java/org/egworx/core_springboot/exception/GlobalExceptionHandler.java:**  
    This is the global exception handler class for this project (annotated with @RestControllerAdvice). It also extends 
    ResponseEntityExceptionHandler - which is optional - which provides the capability to intercept standard web exceptions 
    in addition to your own custom exceptions. If you just create a standard @RestControllerAdvice class without extending 
    ResponseEntityExceptionHandler, your custom handlers will only catch the  specific exceptions you explicitly declare 
    (e.g., @ExceptionHandler(CoreItemNotFoundException.class)).

* **/core_springboot/src/main/java/org/egworx/core_springboot/exception/CoreItemNotFoundException.java:**  
    An example custom exception used in this project and handled in the global exception handler.

* **/core_springboot/src/main/java/org/egworx/core_springboot/exception/FileReadException.java:**  
    An example custom exception used in this project and handled in the global exception handler.

* **/core_springboot/src/main/java/org/egworx/core_springboot/exception/InsufficientFundsException.java:**  
    An example custom exception used in this project and handled in the global exception handler.

* **/core_springboot/src/main/java/org/egworx/core_springboot/exception/dto/ErrorResponse.java:**  
    The DTO used by the global excption handler to display the error information.
    
One Crucial Trap to Avoid:  
When overriding the methods in ResponseEntityExceptionHandler, do not add the @ExceptionHandler annotation to your overridden 
method. The base class ResponseEntityExceptionHandler already declares the annotation on its internal wrapper methods. Adding 
it again to your overridden method will cause a startup collision error in your Spring context. That's why this annotation is 
commented out in GlobalExceptionHandler: the application wouldn't start up.


#### 🛠 Spring Boot Properties
It is demonstrated with the following files:
* **/core_springboot/src/main/java/org/egworx/core_springboot/config/ConfigurationPropertiesRecordConfig.java:**  
    Demonstrates using a record to store a group of properties located in the application.yml properties file 
    (the @ConfigurationProperties approach).

* **/core_springboot/src/main/java/org/egworx/core_springboot/config/PropertiesByValueConfig.java:** 
    Demonstrates injecting individual properties into variables (the @Value approach).

* **/core_springboot/src/main/java/org/egworx/core_springboot/controller/SpringFeatureController.java:**  
    This where you can test the @ConfigurationProperties approach with the /config endpoint and the @Value approach with the 
    /properties endpoint.

* **/core_springboot/src/main/java/org/egworx/core_springboot/CoreSpringbootApplication.java:**  
    This is where the @ConfigurationPropertiesScan annotation is activated for the @ConfigurationProperties approach.


#### 🛠 Spring Boot Validation
It is demonstrated with the following files:
* **/core_springboot/pom.xml:**  
    This is where the spring-boot-starter-validation starter dependency is included.

* **/core_springboot/src/main/java/org/egworx/core_springboot/validation/OnCreate.java:**  
    This is the marker interface for the validation group during creation operations.

* **/core_springboot/src/main/java/org/egworx/core_springboot/validation/OnUpdate.java:**  
    This is the marker interface for the validation group during updating operations.

* **/core_springboot/src/main/java/org/egworx/core_springboot/controller/CoreController.java:**  
    Demonstrates the use of @Validated and the OnCreate and OnUpdate validation groups.

* **/core_springboot/src/main/java/org/egworx/core_springboot/controller/FeatureController.java:**  
    Demonstrates the use of @Validated.

* **/core_springboot/src/main/java/org/egworx/core_springboot/controller/SpringFeatureController.java:**  
    Demonstrates the use of @Validated.

* **/core_springboot/src/main/java/org/egworx/core_springboot/dto/request/CoreRequestDto.java:**  
    Demonstrates the use of @Valid and @Validated and the OnCreate and OnUpdate validation groups, including nested validation 
    of objects, collections, and maps.

* **/core_springboot/src/main/java/org/egworx/core_springboot/dto/CoreDto.java:**  
    Demonstrates the use of @Valid and @Validated and the OnCreate and OnUpdate validation groups, including nested validation 
    of objects, collections, and maps.


#### 🛠 Spring Security
It is demonstrated with the following files:
* **/core_springboot/pom.xml:**  
    This is where the spring-boot-starter-security, spring-boot-starter-security-test, and 
    spring-boot-starter-oauth2-resource-server starter dependencies are included.

* **/core_springboot/src/main/java/org/egworx/core_springboot/security/config/SecurityConfig.java:**  
    This is the main @Configuration class where:
    - Specific authorization rules is granted to specific endpoints in the securityFilterChain bean.
    - Users and roles are created in the userDetailsService bean.
    - The authentication method is defined in the securityFilterChain bean, which is either:
      - HTTP Basic authentication (which is currently deactivated) or 
      - built-in JWT validation (which is activated by using the oauth2ResourceServer).
    - Various other beans are defined (such as jwtEncoder, jwtDecoder, authenticationManager, passwordEncoder, and 
      jwtAuthenticationConverter).

* **/core_springboot/src/main/java/org/egworx/core_springboot/controller/AuthController.java:**  
    This is where login and token creation take place.


#### 🛠 Web Configuration
It is demonstrated with the following files:
* **/core_springboot/src/main/java/org/egworx/core_springboot/config/WebConfig.java:**  
    This is where various web configuration settings take place to customize Spring Boot's default Spring MVC setup. 
    Because it uses Java default methods, you only need to override the specific configurations your application requires. 
    In our project, I only set the path pattern matching (i.e. endpoint paths) to be case insensitive.


#### 🛠 Spring Boot Asynchronous Execution
It is demonstrated with the following files:
* **/core_springboot/src/main/java/org/egworx/core_springboot/config/AsyncConfig.java:**  
    This is where Spring's asynchronous capabilities are activated by adding the @EnableAsync annotation and a custom 
    ThreadPoolTaskExecutor is set up to prevent application resource exhaustion. It is best to configure a dedicated executor 
    because by default, Spring uses a basic SimpleAsyncTaskExecutor which doesn't reuse threads efficiently.

* **/core_springboot/src/main/java/org/egworx/core_springboot/controller/CoreController.java:**  
    The endpoint /operation/file tests this by reading a large 1.6MB and displaying it in the browser and the endpoint /public/operation/notification/{type} tests this by sending dummy notifications.


#### 🛠 Spring Boot Custom Bean
It is demonstrated with the following files:
* **/core_springboot/src/main/java/org/egworx/core_springboot/config/CustomBeanConfig.java:**  
    This is where the beans are defined.

* **/core_springboot/src/main/java/org/egworx/core_springboot/component/NotificationManager.java:**  
    This is a @Component that simulates the time it takes to send a notification.

* **/core_springboot/src/main/java/org/egworx/core_springboot/controller/SpringFeatureController.java:**  
    This is where the custom bean is tested through the /message endpoint.


#### 🛠 The Scoped Bean Injection Problem
The scoped bean injection problem (most commonly known as the Prototype-into-Singleton problem) occurs when a bean with a 
shorter lifecycle (like a prototype, request, or session scope) is directly injected into a bean with a longer lifecycle 
(like a singleton). Because the singleton bean is only initialized once during application startup, Spring resolves and 
injects its dependencies exactly once. Consequently, the singleton holds onto that single instance forever, completely 
defeating the purpose of the prototype scope. There are 2 solutions to this problem:
* **Use Scoped Proxies (Recommended & Cleanest):**  
    By adding proxyMode = ScopedProxyMode.TARGET_CLASS to the @Scope definition in the prototype, Spring injects a lazy 
    CGLIB proxy instead of the actual bean instance. When the singleton calls a method on this proxy, the proxy intercepts 
    the call and fetches a brand-new instance from the application context dynamically. The 
    ScopedBeanInjectionProblemSingletonService class doesn't need to change at all—standard @Autowired will now yield a 
    new timestamp on every execution.

* **Use ObjectProvider<T> (Explicit & Clear):**  
    ObjectProvider is a Spring-specific interface designed exactly for this scenario. Instead of injecting the bean 
    directly, you inject the provider wrapper. Calling .getObject() lazily fetches a brand-new instance from the application 
    context every single time.


It is demonstrated with the following files:
* **/core_springboot/src/main/java/org/egworx/core_springboot/component/ScopedBeanInjectionProblemPrototype.java:**  
    This is where the prototype is created.

* **/core_springboot/src/main/java/org/egworx/core_springboot/service/ScopedBeanInjectionProblemSingletonService.java:**  
    This is the singleton where the prototype is injected.

* **/core_springboot/src/main/java/org/egworx/core_springboot/controller/SpringFeatureController.java:**  
    The /test/sbip endpoint tests this.

In our example, the endpoint /test/sbip will return a timestamp where without any of the aforementioned solutions, it will 
always be the same. After applying one of the solutions, the returned timestamp is always different.


#### 🛠 The Bean Lifecycle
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
* **/core_springboot/src/main/java/org/egworx/core_springboot/bean/LifecycleBean.java:**  
    This bean implements the standard Spring lifecycle interfaces and annotations to log each stage as it executes.
    (Note: Use jakarta.annotation.* for Spring Boot 3+).
    
* **/core_springboot/src/main/java/org/egworx/core_springboot/component/LifecycleBeanPostProcessor.java:**  
    BeanPostProcessor intercepts every bean in the container before and after its initialization callbacks (Stages 
    4 and 7.5).
    
* **/core_springboot/src/main/java/org/egworx/core_springboot/CoreSpringbootApplication.java:**  
    Explicitly get the ConfigurableApplicationContext and close it after all operations are complete (context.close()).

#### 🛠 Using RestClient To Consume Secured And Unsecured Endpoints
It is demonstrated with the following files:
* **/core_springboot/src/main/java/org/egworx/core_springboot/client/ApiClient.java:**
    This demonstrates how to programmatically consume both secured and unsecured REST endpoints.

#### 🛠 Spring Data JPA
It shows how to create our own repository interfaces that extend the JpaRepository and our own custom repositories. It also demonstrates all the different ways to create queries. MySQL 5.7.26 is used.

It is demonstrated with the following files:
* **/core_springboot/src/main/java/org/egworx/core_springboot/repository/CoreRepository.java:**
    It demonstrates how to compose queries using positional parameters (?1), using named parameters (:status) with @Param, and using a native query.

* **/core_springboot/src/main/java/org/egworx/core_springboot/repository/CustomCoreRepository.java:**
    With its implementation class (CustomCoreRepositoryImpl.java) it uses Dynamic Criteria with EntityManager to construct queries.

* **/core_springboot/src/main/java/org/egworx/core_springboot/repository/CoreCorexRepository.java:**
    It demonstrates how to create queries that join different tables.

* **/core_springboot/src/main/java/org/egworx/core_springboot/repository/CoreCorexResponse.java:**
    This is where the information from joined tables is held, such as the join query in CoreCorexRepository.java.

* **/core_springboot/src/main/java/org/egworx/core_springboot/model/Core.java:**
    This is one of the main entities used for the queries.

* **/core_springboot/src/main/java/org/egworx/core_springboot/model/Corex.java:**
    This is one of the main entities used for the queries.

#### 🛠 Integrating Kafka
Kafka 4.2.1 has already been installed on this machine, so KRaft must be already running. It demonstrates basic consumer, producer, and configuration implementations.

It is demonstrated with the following files:
* **/core_springboot/src/main/java/org/egworx/core_springboot/kafka/config/KafkaProducerConfig.java:**
    This is where basic producer configuration is implemented.

* **/core_springboot/src/main/java/org/egworx/core_springboot/kafka/config/KafkaConsumerConfig.java:**
    This is where basic consumer configuration is implemented.

* **/core_springboot/src/main/java/org/egworx/core_springboot/kafka/service/KafkaProducerService.java:**
    A basic implementation of a producer service.

* **/core_springboot/src/main/java/org/egworx/core_springboot/kafka/service/KafkaConsumerService.java:**
    A basic implementation of a @KafkaListener consumer service.

* **/core_springboot/src/main/java/org/egworx/core_springboot/kafka/controller/KafkaController.java:**
    This controller demonstrates publish and consume messages.

---

### 📡 API REFERENCE

This list includes both secured and unsecured REST endpoints. Unsecured endpoints can be distinguished with 'public' included in the URL path. In order to use the secured endpoints, the /auth/login endpoint must be run first in order to retrieve the token, since Spring Security is used with JWT validation ((which is activated by using the oauth2ResourceServer). To test the secure endpoints with Postman:
- Run POST http://localhost:8080/core/v1/auth/login
- Under Body, select JSON and paste:
    
   ```json
   {
       "username": "user",
       "password": "password123"
   }
   ```
- Run it.
- In the response's Body tab below, copy the token without the quotes.
- In the secured endpoint window, select the Authorization tab, select Bearer Token for Type, paste the token in the right-hand side, add any other parameters that may be required for that endpoint, and run it.

##### Login and retrieve token

```http
POST /core/v1/auth/login
```

| Parameter | Type | Description |
| :--- | :--- | :--- |
| `username` | `string` | **Required**. Login username. |
| `password` | `string` | **Required**. Login password. |

##### Demonstrate get all custom objects with ResponseEntity

```http
GET /core/v1//public/operation/search
```

##### Demonstrate returning custom status, header, and body with ResponseEntity

````http
GET /core/v1/public/operation/custom-response
````

##### Demonstrate @Transactional for 2 DB operations that transfer an amount from one account to another

````http
POST /core/v1/operation/transfer
````

| Parameter | Type | Description |
| :--- | :--- | :--- |
| `TransferFormRequest -> fromCoreId` | `integer` | **Required**. The source account. |
| `TransferFormRequest -> toCoreId` | `integer` | **Required**. The destination account. |
| `TransferFormRequest -> amount` | `double` | **Required**. The amount to transfer. |

Example request body:

```json
{
    "fromCoreId": 4,
    "toCoreId": 12,
    "amount": 1000
}
```

##### Demonstrate an asynchronous operation for reading a large file and displaying it

````http
GET /core/v1/operation/file
````

##### Demonstrate an asynchronous operation for sending dummy notifications

````http
GET /core/v1/public/operation/notification/{type}
````

| Parameter | Type | Description |
| :--- | :--- | :--- |
| `type` | `string` | **Required**. The type of notification to send (email | rest | soap | kafka). |

##### Basic CRUD operation to add an item

````http
POST /core/v1/operation/add
````

| Parameter | Type | Description |
| :--- | :--- | :--- |
| `@RequestBody -> CoreRequestDto` | `various` | **All Fields Required**. |

##### Basic CRUD operation to get all items

````http
GET /core/v1/operation/get
````

##### Basic CRUD operation to get one item

````http
GET /core/v1/operation/{coreId}/get
````

| Parameter | Type | Description |
| :--- | :--- | :--- |
| `coreId` | `long` | **Required**. |

##### Basic CRUD operation to update an item

````http
PUT /core/v1/operation/{coreId}/update
````

| Parameter | Type | Description |
| :--- | :--- | :--- |
| `coreId` | `long` | **Required**. |

##### Basic CRUD operation to delete an item

````http
DELETE /code/v1/operation/{coreId}/delete
````

| Parameter | Type | Description |
| :--- | :--- | :--- |
| `coreId` | `long` | **Required**. |

##### Demonstrate running a @Component that uses Jackson to deep print objects for debugging

````http
GET /feature/v1/print-json/{format}
````

| Parameter | Type | Description |
| :--- | :--- | :--- |
| `format` | `string` | **Required**. The format to print (simple | pretty). |

##### Demonstrate getting and displaying properties from application yml files (by @Value)

````http
GET /spring-feature/v1/properties
````

##### Demonstrate getting and displaying properties from application yml files (by @ConfigurationProperties)

````http
GET /spring-feature/v1/config
````

##### Demonstrate creating and using a custom bean with qualifiers

````http
GET /spring-feature/v1/message
````

##### Demonstrate the scoped bean injection problem

````http
GET /spring-feature/v1/test/sbip
````

---

## 📄 LICENSE

Distributed under the **MIT License**. See [`LICENSE`](LICENSE) for more information.
