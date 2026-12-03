package org.egworx.core_springboot.core.threads.deadlocks;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class Ex3DeadlockReentrantLockCorrected {
	private static final ReentrantLock lockA = new ReentrantLock();
    private static final ReentrantLock lockB = new ReentrantLock();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> acquireLocks("Thread-1", lockA, lockB), "Thread-1");
        Thread t2 = new Thread(() -> acquireLocks("Thread-2", lockB, lockA), "Thread-2");
        
        t1.start();
        t2.start();
    }

    private static void acquireLocks(String name, ReentrantLock first, ReentrantLock second) {
        while (true) {
            boolean gotFirst  = false;
            boolean gotSecond = false;
            
            try {
                gotFirst  = first.tryLock(50, TimeUnit.MILLISECONDS);
                gotSecond = second.tryLock(50, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            if (gotFirst && gotSecond) {
                try {
                    System.out.println(name + " acquired both locks, doing work");
                    Thread.sleep(10);
                    return;
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    second.unlock();
                    first.unlock();
                }
            } else {
                if (gotFirst)  first.unlock();
                if (gotSecond) second.unlock();
                
                System.out.println(name + " could not acquire both locks, retrying");
                sleep(10);
            }
        }
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}