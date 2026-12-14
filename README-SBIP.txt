The Scoped Bean Injection Problem

It is demonstrated with the following files:
01. /core_springboot/src/main/java/org/egworx/core_springboot/component/ScopedBeanInjectionProblemPrototype.java:
    This is where the prototype is created.

02. /core_springboot/src/main/java/org/egworx/core_springboot/service/ScopedBeanInjectionProblemSingletonService.java:
    This is the singleton where the prototype is injected.

03. /core_springboot/src/main/java/org/egworx/core_springboot/controller/SpringFeatureController.java:
    The getSbip() endpoint tests this.

The are 2 solutions to this problem:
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