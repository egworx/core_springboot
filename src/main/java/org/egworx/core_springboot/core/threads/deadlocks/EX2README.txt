The most direct deadlock in Java example with synchronized uses nested locks and a circular acquisition 
order. Three threads each acquire one object monitor and then attempt to acquire a second, forming the 
circular wait condition. After all three threads acquire their first lock, each attempts to acquire the 
second. Because each second lock is held by another thread, all three block indefinitely. The program 
never prints “finished execution.”