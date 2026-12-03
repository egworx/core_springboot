package org.egworx.core_springboot.core.threads.deadlocks;

public class Ex1Deadlock {
	public static void main(String[] args) {
		// These serve as the two shared resource locks
        final Object lock1 = new Object();
        final Object lock2 = new Object();

        // Thread 1 tries to lock lock1, then lock2
        Thread thread1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread 1: Holding lock 1...");

                try { 
                    // Small delay to allow Thread 2 to lock lock2
                    Thread.sleep(100); 
                } catch (InterruptedException e) {}

                System.out.println("Thread 1: Waiting for lock 2...");
                synchronized (lock2) {
                    System.out.println("Thread 1: Acquired lock 1 and lock 2!");
                }
            }
        }, "Thread-1");

        // Thread 2 tries to lock lock2, then lock1
        Thread thread2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Thread 2: Holding lock 2...");

                try { 
                    // Small delay to allow Thread 1 to lock lock1
                    Thread.sleep(100); 
                } catch (InterruptedException e) {}

                System.out.println("Thread 2: Waiting for lock 1...");
                synchronized (lock1) {
                    System.out.println("Thread 2: Acquired lock 2 and lock 1!");
                }
            }
        }, "Thread-2");

        // Start both threads
        thread1.start();
        thread2.start();
	}
}