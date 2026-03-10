package FixedUsers;

import java.util.concurrent.atomic.AtomicInteger;

class TicketService {

    private final int initialTickets;
    private final AtomicInteger availableTickets;
    private final AtomicInteger soldTickets = new AtomicInteger(0);

    public TicketService(int totalTickets) {
        this.initialTickets = totalTickets;
        this.availableTickets = new AtomicInteger(totalTickets);
    }

    public void bookTickets(String user, int requestedTickets) {

//        if (requestedTickets < 1 || requestedTickets > 3) {
//            System.out.println(user + " requested invalid ticket count");
//            return;
//        }

        while (true) {

            int currentAvailable = availableTickets.get();

            if (currentAvailable == 0) {
                System.out.println(user + " requested " + requestedTickets +
                        " → Failed (Sold Out)");
                return;
            }

            if (requestedTickets > currentAvailable) {
                System.out.println(user + " requested " + requestedTickets +
                        " → Failed (Not enough tickets)");
                return;
            }

            int remaining = currentAvailable - requestedTickets;

            if (availableTickets.compareAndSet(currentAvailable, remaining)) {

                soldTickets.addAndGet(requestedTickets);

                System.out.println(user + " requested " + requestedTickets +
                        " → Booked → Remaining: " + remaining);

                return;
            }
        }
    }

    public int getInitialTickets() {
        return initialTickets;
    }

    public int getRemainingTickets() {
        return availableTickets.get();
    }

    public int getSoldTickets() {
        return soldTickets.get();
    }
}
