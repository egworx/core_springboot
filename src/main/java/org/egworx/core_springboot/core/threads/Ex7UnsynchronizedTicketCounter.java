package org.egworx.core_springboot.core.threads;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Ex7UnsynchronizedTicketCounter {
	private int totalTickets;
    private List<Integer> tickets;

    public Ex7UnsynchronizedTicketCounter(int totalTickets) {
        this.totalTickets = totalTickets;
        tickets = new ArrayList<>();
        
        for (int i = 1; i <= totalTickets; i++) {
            tickets.add(i);
        }
    }

    public int buyTicket() {
        if (tickets.isEmpty()) {
            return -1; // No tickets available
        }
        
        Random random = new Random();
        int index = random.nextInt(tickets.size());
        int ticketNumber = tickets.remove(index);
        return ticketNumber;
    }
}
