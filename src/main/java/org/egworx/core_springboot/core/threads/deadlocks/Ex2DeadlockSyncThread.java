package org.egworx.core_springboot.core.threads.deadlocks;

public class Ex2DeadlockSyncThread implements Runnable {
	private final Object obj1;
    private final Object obj2;

    public Ex2DeadlockSyncThread(Object o1, Object o2) {
        this.obj1 = o1;
        this.obj2 = o2;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        System.out.println(name + " acquiring lock on " + obj1);
        
        synchronized (obj1) {       // mutual exclusion; hold-and-wait begins here
            System.out.println(name + " acquired lock on " + obj1);
            work();
            System.out.println(name + " acquiring lock on " + obj2);
            synchronized (obj2) {   // circular wait: each thread's obj2 is held by the next thread
                System.out.println(name + " acquired lock on " + obj2);
                work();
            }
            System.out.println(name + " released lock on " + obj2);
        }
        System.out.println(name + " released lock on " + obj1);
        System.out.println(name + " finished execution.");
    }

    private void work() {
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}