import java.util.Scanner;

public class AuctionSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Online Auction System ===");

        System.out.print("Enter item name: ");
        String item = sc.nextLine();

        System.out.print("Enter starting price: ");
        double highestBid = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter number of bidders: ");
        int n = sc.nextInt();
        sc.nextLine();

        String highestBidder = "No Bidder";

        for (int i = 1; i <= n; i++) {
            System.out.println("\nBidder " + i);

            System.out.print("Enter bidder name: ");
            String bidderName = sc.nextLine();

            System.out.print("Enter bid amount: ");
            double bid = sc.nextDouble();
            sc.nextLine();

            if (bid > highestBid) {
                highestBid = bid;
                highestBidder = bidderName;
                System.out.println("Bid accepted!");
            } else {
                System.out.println("Bid rejected. Must be higher than current highest bid.");
            }
        }

        System.out.println("\n===== Auction Result =====");
        System.out.println("Item: " + item);
        System.out.println("Winner: " + highestBidder);
        System.out.println("Winning Bid: ₹" + highestBid);

        sc.close();
    }
}