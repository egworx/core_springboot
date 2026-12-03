package org.egworx.core_springboot.core.threads.deadlocks;

public class Ex2Deadlock {
	public static void main(String[] args) throws InterruptedException {
		Object obj1 = new Object();
        Object obj2 = new Object();
        Object obj3 = new Object();

        // t1 holds obj1, wants obj2
        // t2 holds obj2, wants obj3
        // t3 holds obj3, wants obj1  <-- completes the circular wait condition
        Thread t1 = new Thread(new Ex2DeadlockSyncThread(obj1, obj2), "t1");
        Thread t2 = new Thread(new Ex2DeadlockSyncThread(obj2, obj3), "t2");
        Thread t3 = new Thread(new Ex2DeadlockSyncThread(obj3, obj1), "t3");

        t1.start();
        Thread.sleep(5000);
        t2.start();
        Thread.sleep(5000);
        t3.start();
	}
}