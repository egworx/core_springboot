package org.egworx.core_springboot.core.threads.deadlocks;

public class Ex4DeadlockPaymentThread extends Thread {
	private Ex4DeadlockTicketCounter ticketCounter;

    public Ex4DeadlockPaymentThread(Ex4DeadlockTicketCounter ticketCounter) {
        this.ticketCounter = ticketCounter;
    }

    /*@Override
    public void run() {
        synchronized (ticketCounter) {
            ticketCounter.makePayment();
            ticketCounter.bookTicket();
        }
    }*/
    
    /*SECOND CHANGE TO RESOLVE POTENTIAL DEADLOCK.*/
    
    @Override
    public void run() {
        synchronized (ticketCounter) {
            ticketCounter.bookTicket();
        }
        synchronized (ticketCounter) {
            ticketCounter.makePayment();
        }
    }
}
