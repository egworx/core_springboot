package org.egworx.core_springboot.core.threads.deadlocks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Ex4DeadlockTicketCounter {
	private int totalTickets;
    private Lock lock = new ReentrantLock();

    public Ex4DeadlockTicketCounter(int totalTickets) {
        this.totalTickets = totalTickets;
    }

    public void bookTicket() {
        lock.lock();
        try {
            // Simulating ticket booking process
            System.out.println(Thread.currentThread().getName() + " is booking a ticket.");
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }
    }

    public void makePayment() {
        lock.lock();
        try {
            // Simulating payment process
            System.out.println(Thread.currentThread().getName() + " is making a payment.");
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }
    }
}
