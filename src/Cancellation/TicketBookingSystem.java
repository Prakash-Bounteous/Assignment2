package Cancellation;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class TicketBookingSystem {

    private static final int INITIAL_TICKETS = 50;
    private static final int THREAD_POOL_SIZE = 8;
    private static final int SIMULATION_TIME_MS = 50000;
    private static final int TOTAL_USERS = 100;

    public static void start() throws InterruptedException {

        TicketService ticketService = new TicketService(INITIAL_TICKETS);

        ExecutorService executor =
                Executors.newFixedThreadPool(THREAD_POOL_SIZE);

        long startTime = System.currentTimeMillis();

        for (int i = 1; i <= TOTAL_USERS; i++) {
            executor.submit(new UserBookingTask(ticketService, "User-" + i));
        }

        Thread.sleep(SIMULATION_TIME_MS);

        executor.shutdownNow();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        long endTime = System.currentTimeMillis();

        printSummary(ticketService, startTime, endTime);
    }

    private static void printSummary(TicketService service,
                                     long start,
                                     long end) {

        System.out.println("\n----------------------------------");
        System.out.println("Summary");
        System.out.println("----------------------------------");

        System.out.println("Initial Tickets: " + service.getInitialTickets());
        System.out.println("Tickets Sold: " + service.getSoldTickets());
        System.out.println("Remaining Tickets: " + service.getRemainingTickets());
        System.out.println("Execution Time: " + (end - start) + " ms");
    }
}