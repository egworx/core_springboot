package org.egworx.core_springboot.core.threads;

/*
In this code, multiple SpectatorThread instances represent spectators trying to buy tickets from a 
TicketCounter. However, without synchronization, multiple spectators might end up buying the same 
ticket, leading to overbooking or selling out of tickets incorrectly.
*/

public class Ex7UnsynchronizedTicketSale {
	public static void main(String[] args) {
        Ex7UnsynchronizedTicketCounter ticketCounter = new Ex7UnsynchronizedTicketCounter(10); // Total tickets available

        // Create multiple spectator threads
        Ex7UnsynchronizedSpectatorThread spectator1 = new Ex7UnsynchronizedSpectatorThread(ticketCounter, "Spectator 1");
        Ex7UnsynchronizedSpectatorThread spectator2 = new Ex7UnsynchronizedSpectatorThread(ticketCounter, "Spectator 2");
        Ex7UnsynchronizedSpectatorThread spectator3 = new Ex7UnsynchronizedSpectatorThread(ticketCounter, "Spectator 3");

        // Start the spectator threads
        spectator1.start();
        spectator2.start();
        spectator3.start();
    }
}
