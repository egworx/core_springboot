Why This Causes a Deadlock
--------------------------
1. Thread 1 starts and immediately acquires the lock on lock1.
2. Thread 2 starts and immediately acquires the lock on lock2.
3. The Thread.sleep(100) forces both threads to pause slightly while holding their respective locks, giving the 
   other thread time to execute.
4. Thread 1 wakes up and tries to acquire lock2, but it is blocked because Thread 2 holds it.
5. Thread 2 wakes up and tries to acquire lock1, but it is blocked because Thread 1 holds it.
6. Both threads will hang indefinitely, waiting for the other to release the lock.

How to Prevent This Deadlock
----------------------------
The easiest way to fix this specific deadlock is to enforce a strict lock ordering. If both threads acquire 
lock1 before attempting to acquire lock2, the deadlock disappears. Alternatively, you can use the 
java.util.concurrent.locks.ReentrantLock class and its tryLock() method with a timeout. This prevents a thread 
from blocking indefinitely if it cannot acquire the lock immediately.