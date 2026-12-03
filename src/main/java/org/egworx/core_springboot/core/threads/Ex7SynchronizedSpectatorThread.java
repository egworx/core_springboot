package org.egworx.core_springboot.core.threads;

public class Ex7SynchronizedSpectatorThread extends Thread {
	private Ex7SynchronizedTicketCounter ticketCounter;
    private String spectatorName;

    public Ex7SynchronizedSpectatorThread(Ex7SynchronizedTicketCounter ticketCounter, String spectatorName) {
        this.ticketCounter = ticketCounter;
        this.spectatorName = spectatorName;
    }

    @Override
    public void run() {
        synchronized (ticketCounter) {
            int ticketNumber = ticketCounter.buyTicket();
            if (ticketNumber == -1) {
                System.out.println(spectatorName + " couldn't buy a ticket. Tickets sold out.");
            } else {
                System.out.println(spectatorName + " bought ticket number: " + ticketNumber);
            }
        }
    }
}
