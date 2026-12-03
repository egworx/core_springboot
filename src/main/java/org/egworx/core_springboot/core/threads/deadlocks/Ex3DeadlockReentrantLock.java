package org.egworx.core_springboot.core.threads.deadlocks;

import java.util.concurrent.locks.ReentrantLock;

public class Ex3DeadlockReentrantLock {
	private static final ReentrantLock lockA = new ReentrantLock();
    private static final ReentrantLock lockB = new ReentrantLock();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            lockA.lock();
            try {
                System.out.println(Thread.currentThread().getName() + " acquired lockA");
                sleep(100);
                lockB.lock();       // blocks here indefinitely: Thread-2 holds lockB
                try {
                    System.out.println(Thread.currentThread().getName() + " acquired lockB");
                } finally {
                    lockB.unlock();
                }
            } finally {
                lockA.unlock();
            }
        }, "Thread-1");

        Thread t2 = new Thread(() -> {
            lockB.lock();
            try {
                System.out.println(Thread.currentThread().getName() + " acquired lockB");
                sleep(100);
                lockA.lock();       // blocks here indefinitely: Thread-1 holds lockA
                try {
                    System.out.println(Thread.currentThread().getName() + " acquired lockA");
                } finally {
                    lockA.unlock();
                }
            } finally {
                lockB.unlock();
            }
        }, "Thread-2");

        t1.start();
        t2.start();
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}