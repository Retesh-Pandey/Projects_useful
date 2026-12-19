import java.util.Scanner;

public class BollywoodMovies {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] movies = {
            "Pathaan",
            "Jawan",
            "3 Idiots",
            "Dangal",
            "Chhichhore"
        };

        int[] prices = {250, 300, 200, 220, 180};

        System.out.println("===== BOLLYWOOD CINEMA =====");

        System.out.println("\nAvailable Movies:");

        for (int i = 0; i < movies.length; i++) {
            System.out.println((i + 1) + ". " + movies[i]
                    + " - Rs." + prices[i]);
        }

        System.out.print("\nSelect Movie (1-5): ");
        int choice = sc.nextInt();

        if (choice >= 1 && choice <= 5) {

            System.out.print("Enter Number of Tickets: ");
            int tickets = sc.nextInt();

            if (tickets <= 0) {
                System.out.println("Invalid number of tickets!");
            } else {
                int total = prices[choice - 1] * tickets;

                System.out.println("\n===== BOOKING RECEIPT =====");
                System.out.println("Movie: " + movies[choice - 1]);
                System.out.println("Tickets: " + tickets);
                System.out.println("Price per Ticket: Rs."
                        + prices[choice - 1]);
                System.out.println("Total Amount: Rs." + total);
                System.out.println("Booking Successful!");
                System.out.println("===========================");
            }

        } else {
            System.out.println("Invalid Movie Selection!");
        }

        sc.close();
    }
}