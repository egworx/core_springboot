package org.egworx.core_springboot.core.threads;

/*
In this code, SynchronizedTicketCounter class and SynchronizedSpectatorThread class are introduced. 
The buyTicket() method of SynchronizedTicketCounter class is now synchronized to ensure that only one 
spectator can buy a ticket at a time. Additionally, in SynchronizedSpectatorThread class, the run() 
method is synchronized on the ticketCounter object to ensure thread safety while buying tickets.

This synchronization ensures that spectators can’t buy the same ticket simultaneously, solving the 
problem of overbooking or incorrect ticket sales.
*/

public class Ex7SynchronizedTicketSale {
	public static void main(String[] args) {
        Ex7SynchronizedTicketCounter ticketCounter = new Ex7SynchronizedTicketCounter(10); // Total tickets available

        // Create multiple synchronized spectator threads
        Ex7SynchronizedSpectatorThread spectator1 = new Ex7SynchronizedSpectatorThread(ticketCounter, "Spectator 1");
        Ex7SynchronizedSpectatorThread spectator2 = new Ex7SynchronizedSpectatorThread(ticketCounter, "Spectator 2");
        Ex7SynchronizedSpectatorThread spectator3 = new Ex7SynchronizedSpectatorThread(ticketCounter, "Spectator 3");

        // Start the synchronized spectator threads
        spectator1.start();
        spectator2.start();
        spectator3.start();
    }
}
