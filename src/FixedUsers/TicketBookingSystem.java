package FixedUsers;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class TicketBookingSystem {
    private static final int INITIAL_TICKETS = 50;
    private static final int TOTAL_USERS = 100;
    private static final int THREAD_POOL_SIZE = 3;

    public static void start() throws InterruptedException {

        TicketService ticketService = new TicketService(INITIAL_TICKETS);

        ExecutorService executorService =
                Executors.newFixedThreadPool(THREAD_POOL_SIZE);

        long startTime = System.currentTimeMillis();

        submitUserTasks(executorService, ticketService);

        shutdownAndAwait(executorService);

        long endTime = System.currentTimeMillis();

        printSummary(ticketService, startTime, endTime);
    }

    private static void submitUserTasks(ExecutorService executor,
                                        TicketService ticketService) {

        for (int i = 1; i <= TOTAL_USERS; i++) {
            executor.submit(new UserBookingTask(ticketService, "User-" + i));
        }
    }

    private static void shutdownAndAwait(ExecutorService executor)
            throws InterruptedException {

        executor.shutdown();

        if (!executor.awaitTermination(1, TimeUnit.MINUTES)) {
            executor.shutdownNow();
        }
    }

    private static void printSummary(TicketService service,
                                     long startTime,
                                     long endTime) {

        System.out.println("\n----------------------------------");
        System.out.println("Summary");
        System.out.println("----------------------------------");

        System.out.println("Initial Tickets: " + service.getInitialTickets());
        System.out.println("Total Tickets Sold: " + service.getSoldTickets());
        System.out.println("Remaining Tickets: " + service.getRemainingTickets());
        System.out.println("\nExecution Time: " + (endTime - startTime) + " ms");
    }
}
