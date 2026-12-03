package org.egworx.core_springboot.core.threads.deadlocks;

public class Ex4DeadlockSpectatorThread extends Thread {
	private Ex4DeadlockTicketCounter ticketCounter;

    public Ex4DeadlockSpectatorThread(Ex4DeadlockTicketCounter ticketCounter) {
        this.ticketCounter = ticketCounter;
    }

    /*@Override
    public void run() {
        synchronized (ticketCounter) {
            ticketCounter.bookTicket();
            ticketCounter.makePayment();
        }
    }*/
    
    /*FIRST CHANGE TO RESOLVE POTENTIAL DEADLOCK*/
    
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
