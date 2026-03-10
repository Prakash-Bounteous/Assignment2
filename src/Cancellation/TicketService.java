package Cancellation;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

class TicketService {

    private final int initialTickets;

    private final AtomicInteger availableTickets;
    private final AtomicInteger soldTickets = new AtomicInteger(0);

    private final Map<String, Integer> userBookings =
            new ConcurrentHashMap<>();

    public TicketService(int totalTickets) {
        this.initialTickets = totalTickets;
        this.availableTickets = new AtomicInteger(totalTickets);
    }

    public void bookTickets(String user, int requested) {

        if (requested < 1 || requested > 3) {
            return;
        }

        while (true) {

            int current = availableTickets.get();

            if (current == 0) {
                return;
            }

            if (requested > current) {
                return;
            }

            int remaining = current - requested;

            if (availableTickets.compareAndSet(current, remaining)) {

                soldTickets.addAndGet(requested);

                userBookings.merge(user, requested, Integer::sum);

                System.out.println(user +
                        " BOOKED " + requested +
                        " → Remaining: " + remaining);

                return;
            }
        }
    }

    public void cancelTickets(String user) {

        Integer booked = userBookings.remove(user);

        if (booked == null) {
            return;
        }

        availableTickets.addAndGet(booked);
        soldTickets.addAndGet(-booked);

        System.out.println(user +
                " CANCELLED " + booked +
                " → Returned to pool");
    }

    public String getRandomUser() {

        if (userBookings.isEmpty()) {
            return null;
        }

        Object[] users = userBookings.keySet().toArray();
        int index = new Random().nextInt(users.length);

        return (String) users[index];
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