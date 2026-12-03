package org.egworx.core_springboot.core.threads.deadlocks;

public class Ex4DeadlockMain {
	public static void main(String[] args) {
		Ex4DeadlockTicketCounter ticketCounter = new Ex4DeadlockTicketCounter(1); // Only one ticket available

        // Creating two threads representing spectator and payment processes
		Ex4DeadlockSpectatorThread spectatorThread = new Ex4DeadlockSpectatorThread(ticketCounter);
		Ex4DeadlockPaymentThread paymentThread = new Ex4DeadlockPaymentThread(ticketCounter);

        // Start the threads
        spectatorThread.start();
        paymentThread.start();
    }
}
