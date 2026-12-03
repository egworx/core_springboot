ReentrantLock from java.util.concurrent.locks provides the same mutual exclusion guarantee as synchronized but 
requires explicit lock() and unlock() calls. The explicit calls make the lock acquisition order visible in code, 
which helps reviewers spot unsafe ordering, but visibility alone does not prevent a deadlock. If two threads 
acquire the same pair of locks in opposite orders, the deadlock forms regardless. Prefer ReentrantLock over 
synchronized when you need timed lock attempts (tryLock), interruptible acquisition (lockInterruptibly), or 
multiple condition queues (newCondition()). For straightforward mutual exclusion, synchronized is simpler and 
carries less risk of forgetting an unlock() call. Thread-1 and Thread-2 each acquire their first lock, then block 
waiting for the lock the other thread holds. Because ReentrantLock.lock() waits indefinitely, both threads wait 
forever.

tryLock(timeout, unit) attempts to acquire the lock and returns false if it is not available within the timeout, 
rather than blocking indefinitely. This breaks the hold-and-wait condition: a thread that cannot acquire the second 
lock releases the first lock and retries, so neither thread holds a lock while waiting forever. Both threads complete. 
The exact output order varies between runs because the scheduler determines which thread wins each retry cycle.