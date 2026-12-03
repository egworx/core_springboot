An example of using Java Virtual Threads combined with Scoped Values (ScopedValue) is passing 
a request-level context—such as a RequestId and UserContext—downward through a chain of methods 
and sub-tasks without explicit parameter passing or the memory-leak risks of ThreadLocal.

Real-Life Scenario: Web Request Processing & Tracing
----------------------------------------------------
When handling an incoming user order, your service needs to:
1. Extract a unique requestId and currentUser from the incoming request.
2. Run downstream operations (e.g., fetch user profile, fetch cart items, check inventory) 
   concurrently using Virtual Threads.
3. Automatically propagate this context to child tasks and loggers without cluttering method 
   signatures.

Why This Beats ThreadLocal
--------------------------
- Automatic Cleanup: When the ScopedValue.where(...).run(...) block exits, the values are 
  unbonded automatically. There is no need for remove() calls or risk of memory leaks in 
  long-lived thread pools.
- Virtual Thread Friendly: Unlike ThreadLocal—which duplicates maps or fails to propagate cleanly 
  across structured concurrency/virtual thread boundaries—ScopedValue shares immutable bindings 
  safely without deep-copy overhead.
- Immutability: Callee methods cannot accidentally or maliciously mutate the RequestId or 
  UserContext mid-stream.