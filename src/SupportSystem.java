import java.util.Queue;
import java.util.LinkedList;
import java.util.Scanner;

public class SupportSystem {

    public static void main(String[] args) {
        Queue<Ticket> ticketQueue = new LinkedList<>();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the IT Support Ticketing System!");
        System.out.println(); // Blank line for spacing

        System.out.println("--- Enter Ticket Details ---");
        for (int i = 1; i <= 3; i++) {
            System.out.println("Please enter details for ticket " + i + " of 3.");

            System.out.print("Enter your name: ");
            String name = scanner.nextLine();

            System.out.print("Describe your issue: ");
            String issue = scanner.nextLine();

            Ticket newTicket = new Ticket(name, issue);
            ticketQueue.add(newTicket);

            System.out.println(); // Blank line for spacing
        }

        scanner.close();

        // Report queue status
        System.out.println("-------------------------------------------");
        System.out.println("All tickets have been logged.");
        System.out.println("There are " + ticketQueue.size() + " tickets waiting in the queue.");
        System.out.println("-------------------------------------------");
        System.out.println();

        // Processing First wto tickets
        System.out.println("--- Processing Tickets ---");

        // Process (remove) the first two tickets from the queue
        // Using poll which removes the head of the queue
        for (int i = 0; i < 2; i++) {
            Ticket resolvedTicket = ticketQueue.poll();
            System.out.println("Resolving: " + resolvedTicket);
        }

        // Show remaining tickets
        System.out.println("-------------------------------------------");
        System.out.println();
        System.out.println("All done for now.");
        // Printing the queue object directly will use the Ticket's toString() method
        System.out.println("Remaining tickets in queue: " + ticketQueue);
    }
}