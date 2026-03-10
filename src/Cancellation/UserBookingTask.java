package Cancellation;

import java.util.Random;

class UserBookingTask implements Runnable {

    private static final Random RANDOM = new Random();

    private final TicketService service;
    private final String user;

    public UserBookingTask(TicketService service, String user) {
        this.service = service;
        this.user = user;
    }

    @Override
    public void run() {

        while (!Thread.currentThread().isInterrupted()) {

            int operation = RANDOM.nextInt(2);

            if (operation == 0) {

                int tickets = RANDOM.nextInt(3) + 1;
                service.bookTickets(user, tickets);

            } else {

                String randomUser = service.getRandomUser();

                if (randomUser != null) {
                    service.cancelTickets(randomUser);
                }
            }

            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}