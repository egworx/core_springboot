package org.egworx.core_springboot.core.threads;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Ex7SynchronizedTicketCounter {
	private int totalTickets;
    private List<Integer> tickets;

    public Ex7SynchronizedTicketCounter(int totalTickets) {
        this.totalTickets = totalTickets;
        tickets = new ArrayList<>();
        
        for (int i = 1; i <= totalTickets; i++) {
            tickets.add(i);
        }
    }

    public synchronized int buyTicket() {
        if (tickets.isEmpty()) {
            return -1; // No tickets available
        }
        
        Random random = new Random();
        int index = random.nextInt(tickets.size());
        int ticketNumber = tickets.remove(index);
        return ticketNumber;
    }
}
