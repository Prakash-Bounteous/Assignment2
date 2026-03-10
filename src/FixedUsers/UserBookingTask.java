package FixedUsers;

import java.util.Random;

class UserBookingTask implements Runnable {

    private static final Random RANDOM = new Random();

    private final TicketService ticketService;
    private final String user;

    public UserBookingTask(TicketService ticketService, String user) {
        this.ticketService = ticketService;
        this.user = user;
    }

    @Override
    public void run() {

        int ticketsRequested = RANDOM.nextInt(3) + 1; // ensures 1–3 only

        ticketService.bookTickets(user, ticketsRequested);
    }
}